package se.planpin.app;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.AudioManager;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Parcelable;
import android.os.PowerManager;
import android.os.Process;
import android.os.StatFs;
import android.os.SystemClock;
import android.os.Vibrator;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.webkit.WebView;
import com.getcapacitor.BridgeActivity;
import com.getcapacitor.BridgeWebViewClient;
import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/**
 * PlanPin's only own Android code (patch-android.mjs puts it in place of Capacitor's empty MainActivity).
 * It does three small things the web part cannot do itself:
 *
 * 1. A file sent with "Dela → PlanPin" arrives in another shape (SEND, the file as an extra) than a file opened in
 *    the file manager (VIEW, the file as the address). It is handed on as opened, so the web part gets both the same
 *    way (the event appUrlOpen, see src/js/46-oppnat-utifran.js). Nothing is read here; only the address is passed,
 *    and an intent that carries something else than one address is left as it came.
 *
 * 2. When Android brings the app back after having closed it in the background, it hands over the file or link the
 *    app was once started with one more time. That is dropped, so nothing is read in twice.
 *
 * 3. It says how much room is left on the phone (the plugin Phone below), for the storage meter under Säkerhet och
 *    lagring. Two numbers are read from the phone and handed to the web part; nothing is written and nothing sent.
 *
 * 4. For Diagnosverktyg (V1.7.21): the phone's memory (free, total, whether Android finds it low) and the app's own
 *    use, and why the app ended the last times (Android 11 and newer: by the user, a crash, for lack of memory…).
 *    Only numbers and Android's own words for the reason; read on request, kept nowhere, sent nowhere.
 *
 * 5. For Självtest (V1.7.39): the battery's temperature (apps cannot read the processor's own; the battery follows it),
 *    Android's heat level and how close it is to slowing the phone down, and the processor time this app's own
 *    process has used. Numbers only, read on request every few seconds during the test, kept nowhere, sent nowhere.
 *
 * 6. For photos (V1.8.2): a photo made smaller here, with Android's own JPEG reader – it can read a photo at a half, a
 *    quarter or an eighth of its size straight away. The photo comes from the web part and goes back to it as text,
 *    inside the phone and in memory only: no file is opened or written, nothing is kept and nothing is sent anywhere.
 *    Used by Självtest to compare it with the web part's own way; the photos use it only once it has proved faster.
 *
 * 7. For Diagnosverktyg (V1.8.44): the phone as Android describes it – its model and Android version, the app as it is
 *    installed (version, when, which permissions it has, whether it is built for fault-finding or for Android's cloud
 *    backup), the WebView that draws the app, the settings that change how the app looks and runs (text size, display
 *    size, dark mode, battery saver, background limits), what vibrating takes (a vibrator, the sound mode), and how
 *    long the app's process has run. And of each time the app ended: which of its processes, and how. Android's own
 *    words and numbers only – no accounts, no ids of the phone or the user, no files; read on request, kept nowhere,
 *    sent nowhere.
 *
 * 8. For Självtest (V1.17.5): the phone's camera opened and closed again, without a photo being taken (cameraProbe) –
 *    how long it took and whether the app was left for it. Nothing is written, kept or sent.
 *
 * 9. The screen kept on while a long job runs (V1.18.1, keepScreen): a flag on the app's own window, set when Självtest
 *    or an export starts and cleared when it ends. No permission, nothing kept or sent.
 *
 * 10. For Självtest's level Extrem (V1.18.2): the app ended on purpose and started again (endSelf), and the storage
 *    filled with one file in the app's own cache and given back (fillSpace). Nothing is read or sent.
 *
 * 11. The web part taken away by Android, or crashed (V1.18.3, watchWebPart): noted – the time and which of the two,
 *    the ten latest, in the app's own preferences – and the app starts again by itself. Nothing is read or sent.
 */
public class MainActivity extends BridgeActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Intent intent = getIntent();
        boolean again =
            savedInstanceState != null ||
            (intent != null && (intent.getFlags() & Intent.FLAG_ACTIVITY_LAUNCHED_FROM_HISTORY) != 0);
        if (again) setIntent(new Intent(Intent.ACTION_MAIN));
        registerPlugin(Phone.class); // before Capacitor starts, as its documentation says
        super.onCreate(savedInstanceState);
        watchWebPart();
    }

    /**
     * V1.18.3 (found by Självtest's level Extrem on the user's phone: "kraschade (inbyggd kod)" in the middle of an
     * export). The web part of the app runs in a process of its own, which Android takes away when memory runs short
     * (or which can crash). An app that has not said how it handles that is closed by Android on the spot – to the
     * user, a crash. Now the app handles it: what happened is noted (when, and whether it was a crash or Android
     * taking it), and the app starts again by itself; everything saved is still there. Twice within 20 seconds it
     * is left to Android as before, so the app can never go round in a loop of restarts.
     */
    static final String GONE = "planpin-webpart";

    private void watchWebPart() {
        try {
            if (Build.VERSION.SDK_INT < 26 || getBridge() == null || getBridge().getWebView() == null) return;
            getBridge().getWebView().setWebViewClient(new BridgeWebViewClient(getBridge()) {
                @Override
                @android.annotation.TargetApi(26)
                public boolean onRenderProcessGone(WebView view, android.webkit.RenderProcessGoneDetail detail) {
                    try {
                        android.content.SharedPreferences sp = getSharedPreferences(GONE, Context.MODE_PRIVATE);
                        long now = System.currentTimeMillis(), last = sp.getLong("t", 0);
                        String list = sp.getString("list", "");
                        String[] old = list.length() == 0 ? new String[0] : list.split(";");
                        StringBuilder sb = new StringBuilder(now + (detail.didCrash() ? ",1" : ",0"));
                        for (int i = 0; i < old.length && i < 9; i++) sb.append(';').append(old[i]);
                        sp.edit().putLong("t", now).putString("list", sb.toString()).commit();
                        if (now - last < 20000) return false; // twice in a row: as before, Android closes the app
                        Intent in = getPackageManager().getLaunchIntentForPackage(getPackageName());
                        if (in == null || in.getComponent() == null) return false;
                        Intent re = Intent.makeRestartActivityTask(in.getComponent());
                        re.setPackage(getPackageName());
                        startActivity(re);
                        Runtime.getRuntime().exit(0);
                        return true;
                    } catch (RuntimeException e) {
                        return false;
                    }
                }
            });
        } catch (RuntimeException e) {
            // the app then behaves as before this version
        }
    }

    /** The free and the total room, in bytes, of the storage the app's own data is kept in. */
    @CapacitorPlugin(name = "Phone")
    public static class Phone extends Plugin {

        @PluginMethod
        public void room(PluginCall call) {
            try {
                StatFs s = new StatFs(getContext().getFilesDir().getAbsolutePath());
                JSObject r = new JSObject();
                r.put("free", s.getAvailableBytes());
                r.put("total", s.getTotalBytes());
                call.resolve(r);
            } catch (RuntimeException e) {
                call.reject("unavailable"); // the web part then shows the meter without the phone's room
            }
        }

        /**
         * V1.10.29: whether Android's list of recent apps may show a picture of the app (hide: no). With a code on,
         * the picture would show what was on the screen when the app was left – also after the app has locked
         * itself. Android 13 and newer; older versions answer ok: false and show the picture as before.
         */
        @PluginMethod
        public void recents(PluginCall call) {
            final boolean hide = Boolean.TRUE.equals(call.getBoolean("hide", false));
            JSObject r = new JSObject();
            if (Build.VERSION.SDK_INT >= 33) {
                getActivity().runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            getActivity().setRecentsScreenshotEnabled(!hide);
                        } catch (RuntimeException e) {
                            // the picture is then shown as before
                        }
                    }
                });
                r.put("ok", true);
            } else {
                r.put("ok", false);
            }
            call.resolve(r);
        }

        /**
         * V1.17.5 (the user), for Självtest: the phone's camera is opened as when a photo is taken, left open for a
         * moment and closed again – many times in a row. Opening the camera is when the phone has most often closed
         * the app, and the test could not reach it. No photo is taken (nobody presses the button), nothing is
         * written, kept or sent; the answer is how long it took and whether the app really was left for the camera.
         */
        static final int CAM_PROBE = 7411;
        static PluginCall probeCall;
        static long probeAt;
        static boolean probeLeft;

        @PluginMethod
        public void cameraProbe(final PluginCall call) {
            final int ms = Math.max(300, Math.min(5000, call.getInt("ms", 1200)));
            // V1.18.1 (the user's run): a probe that never got its camera (the app was not in front) was left
            // standing, and the next step was answered "busy". One left for longer than it could take is let go.
            if (probeCall != null && SystemClock.elapsedRealtime() - probeAt > 20000) {
                PluginCall old = probeCall;
                probeCall = null;
                old.reject("no answer");
            }
            if (probeCall != null) {
                call.reject("busy");
                return;
            }
            final Intent in = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
            try {
                if (in.resolveActivity(getContext().getPackageManager()) == null) {
                    call.reject("no camera");
                    return;
                }
            } catch (RuntimeException e) {
                call.reject("no camera");
                return;
            }
            probeCall = call;
            probeLeft = false;
            probeAt = SystemClock.elapsedRealtime();
            getActivity().runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    try {
                        getActivity().startActivityForResult(in, CAM_PROBE);
                    } catch (RuntimeException e) {
                        // not allowed, or no camera app that answers
                        PluginCall c = probeCall;
                        probeCall = null;
                        if (c != null) c.reject("unavailable");
                        return;
                    }
                    new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            try {
                                getActivity().finishActivity(CAM_PROBE);
                            } catch (RuntimeException e) {
                                // the camera is then closed by hand
                            }
                        }
                    }, ms);
                    // (V1.18.1) no camera and no way back within the time: the call is answered and let go
                    new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (probeCall != call) return;
                            probeCall = null;
                            try {
                                getActivity().finishActivity(CAM_PROBE);
                            } catch (RuntimeException e) {
                                // nothing was open
                            }
                            call.reject("no answer");
                        }
                    }, ms + 15000);
                }
            });
        }

        /**
         * V1.18.2 (the user, Självtest's level Extrem): the app is ended on purpose, a moment after it was asked to –
         * in the middle of a save of the test assignment – as when the phone itself closes an app. It is started again
         * first, so the test goes on by itself; where the phone does not allow that, the user opens the app. Nothing
         * is written, kept or sent.
         */
        @PluginMethod
        public void endSelf(final PluginCall call) {
            final int after = Math.max(0, Math.min(2000, call.getInt("after", 0)));
            final boolean restart = !Boolean.FALSE.equals(call.getBoolean("restart", true));
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new Runnable() {
                @Override
                public void run() {
                    try {
                        if (restart) {
                            Context c = getContext();
                            Intent in = c.getPackageManager().getLaunchIntentForPackage(c.getPackageName());
                            if (in != null && in.getComponent() != null) {
                                Intent re = Intent.makeRestartActivityTask(in.getComponent());
                                re.setPackage(c.getPackageName());
                                c.startActivity(re);
                            }
                        }
                    } catch (RuntimeException e) {
                        // not allowed here: the user opens the app, and the test goes on from there
                    }
                    Runtime.getRuntime().exit(0);
                }
            }, after);
        }

        /**
         * V1.18.2 (Självtest's level Extrem): the phone's storage filled until only a little is left, with one file in
         * the app's own cache – the space is taken at once without being written, so nothing wears on the storage –
         * and given back again (free). The file is also removed every time the app starts. Nothing is read or sent.
         */
        static final String FILL = "planpin-sjalvtest-fyll.bin";

        @Override
        public void load() {
            super.load();
            try {
                new java.io.File(getContext().getCacheDir(), FILL).delete();
            } catch (RuntimeException e) {
                // nothing to remove
            }
        }

        @PluginMethod
        public void fillSpace(PluginCall call) {
            java.io.File f = new java.io.File(getContext().getCacheDir(), FILL);
            boolean free = Boolean.TRUE.equals(call.getBoolean("free", false));
            JSObject r = new JSObject();
            try {
                if (f.exists()) f.delete();
                if (!free) {
                    long leave = Math.max(5, Math.min(2000, call.getInt("leaveMb", 25))) * 1024L * 1024L;
                    long len = new StatFs(getContext().getCacheDir().getPath()).getAvailableBytes() - leave;
                    long got = 0;
                    boolean can = true;
                    if (len > 0) {
                        java.io.RandomAccessFile raf = new java.io.RandomAccessFile(f, "rw");
                        try {
                            for (int i = 0; i < 64 && len > 1024L * 1024L; i++) {
                                try {
                                    android.system.Os.posix_fallocate(raf.getFD(), 0, len);
                                    got = len;
                                    break;
                                } catch (android.system.ErrnoException e) {
                                    if (e.errno != android.system.OsConstants.ENOSPC) {
                                        can = false; // this storage cannot be filled this way
                                        break;
                                    }
                                    len -= 16L * 1024L * 1024L; // (a little is kept back by the phone itself)
                                }
                            }
                            // V1.18.4 (the user's run: 1 kB was left, not the 25 MB asked for – a file this large takes
                            // room of its own beside what it holds). What is left is measured, and the file made
                            // shorter until that much really is free.
                            for (int i = 0; i < 12 && got > 0; i++) {
                                long now = new StatFs(getContext().getCacheDir().getPath()).getAvailableBytes();
                                if (now >= leave) break;
                                got = Math.max(0, got - (leave - now) - (long) i * 4L * 1024L * 1024L);
                                raf.setLength(got);
                                raf.getFD().sync();
                            }
                        } finally {
                            raf.close();
                        }
                    }
                    if (got == 0) f.delete();
                    r.put("filled", got);
                    r.put("can", can);
                }
                r.put("free", new StatFs(getContext().getCacheDir().getPath()).getAvailableBytes());
                call.resolve(r);
            } catch (IOException | RuntimeException e) {
                try {
                    f.delete();
                } catch (RuntimeException x) {
                    // left for the next start
                }
                call.reject("unavailable");
            }
        }

        /**
         * V1.18.1 (the user: the phone is not to fall asleep while Självtest runs): the app's window keeps the screen
         * on while a long job runs (Självtest, an export) and lets go after. A flag on the app's own window – no
         * permission, nothing kept; it holds through battery saving and when the app comes back from the camera.
         */
        @PluginMethod
        public void keepScreen(final PluginCall call) {
            final boolean on = Boolean.TRUE.equals(call.getBoolean("on", false));
            getActivity().runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    try {
                        if (on) getActivity().getWindow().addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                        else getActivity().getWindow().clearFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                        JSObject r = new JSObject();
                        r.put("on", on);
                        call.resolve(r);
                    } catch (RuntimeException e) {
                        call.reject("unavailable");
                    }
                }
            });
        }

        @Override
        protected void handleOnPause() {
            super.handleOnPause();
            if (probeCall != null) probeLeft = true;
        }

        @Override
        protected void handleOnResume() {
            super.handleOnResume();
            PluginCall c = probeCall;
            if (c == null || !probeLeft) return; // (a resume before the camera has taken over is not the way back)
            probeCall = null;
            JSObject r = new JSObject();
            r.put("ms", SystemClock.elapsedRealtime() - probeAt);
            r.put("opened", true);
            c.resolve(r);
        }

        /**
         * V1.21.3 (the user's Lång körning, 2026-12-19: "delat med systemet" and "övrigt" grew, and nothing said what
         * they are): the app's own memory by kind of mapping – this process's /proc/self/smaps, the Pss of every
         * mapping summed under a short label for its kind. Only labels from a fixed list or the system's own names
         * for anonymous memory are returned, never a file's path. Bytes. Not cheap (the system writes a long list),
         * so only Självtest's Lång körning and its step on the phone ask for it.
         */
        @PluginMethod
        public void memoryMaps(PluginCall call) {
            // V1.21.4 (the user's run with V1.21.3: "delat med systemet" grew and no kind did – is it the app's own
            // memory at all?): beside each kind's Pss, what is the app's alone (Private_Clean + Private_Dirty), and
            // the sums for the whole app – its own, all it touches (Rss) and what the phone has moved out (SwapPss).
            java.util.HashMap<String, Long> sum = new java.util.HashMap<>();
            java.util.HashMap<String, Long> own = new java.util.HashMap<>();
            // V1.21.5 (the next run: what grows is what the phone has moved out, and Pss does not count that – so no
            // kind was seen to grow): what is moved out, kind by kind too.
            java.util.HashMap<String, Long> out = new java.util.HashMap<>();
            long total = 0, uss = 0, rss = 0, swap = 0;
            int maps = 0;
            try (java.io.BufferedReader in = new java.io.BufferedReader(new java.io.FileReader("/proc/self/smaps"), 65536)) {
                String label = "anonymt", line;
                while ((line = in.readLine()) != null) {
                    int colon = line.indexOf(':');
                    String key = colon > 0 && colon < 16 ? line.substring(0, colon) : "";
                    boolean pss = key.equals("Pss"), priv = key.equals("Private_Clean") || key.equals("Private_Dirty");
                    if (pss || priv || key.equals("Rss") || key.equals("SwapPss")) {
                        String v = line.substring(colon + 1).trim();
                        int sp = v.indexOf(' ');
                        long b = Long.parseLong(sp > 0 ? v.substring(0, sp) : v) * 1024L;
                        if (b <= 0) continue;
                        if (pss) {
                            Long old = sum.get(label);
                            sum.put(label, (old == null ? 0L : old) + b);
                            total += b;
                        } else if (priv) {
                            Long old = own.get(label);
                            own.put(label, (old == null ? 0L : old) + b);
                            uss += b;
                        } else if (key.equals("Rss")) rss += b;
                        else {
                            Long old = out.get(label);
                            out.put(label, (old == null ? 0L : old) + b);
                            swap += b;
                        }
                    } else if (line.length() > 0 && Character.digit(line.charAt(0), 16) >= 0 && line.indexOf('-') > 0 && line.indexOf('-') < 20) {
                        // (a mapping's own line: "start-end perms offset dev inode   name")
                        maps++;
                        String[] f = line.split("\\s+", 6);
                        label = mapKind(f.length >= 6 ? f[5].trim() : "");
                    }
                }
            } catch (Exception e) {
                call.reject("smaps: " + e.getClass().getSimpleName());
                return;
            }
            JSObject kinds = new JSObject();
            for (java.util.Map.Entry<String, Long> e : sum.entrySet()) kinds.put(e.getKey(), e.getValue());
            JSObject owns = new JSObject();
            for (java.util.Map.Entry<String, Long> e : own.entrySet()) owns.put(e.getKey(), e.getValue());
            JSObject outs = new JSObject();
            for (java.util.Map.Entry<String, Long> e : out.entrySet()) outs.put(e.getKey(), e.getValue());
            JSObject r = new JSObject();
            r.put("kinds", kinds);
            r.put("own", owns);
            r.put("out", outs);
            r.put("total", total);
            r.put("uss", uss);
            r.put("rss", rss);
            r.put("swap", swap);
            r.put("maps", maps);
            call.resolve(r);
        }

        /** The kind of a mapping, from its name in smaps – a label from a fixed list, or the system's own name for anonymous memory. */
        private static String mapKind(String name) {
            if (name.isEmpty()) return "anonymt";
            if (name.startsWith("[anon:")) {
                String a = name.substring(6).replace("]", "");
                if (a.startsWith("dalvik")) return "dalvik";
                if (a.startsWith("scudo")) return "scudo";
                if (a.startsWith("partition_alloc")) return "partition_alloc";
                if (a.startsWith("v8")) return "v8";
                if (a.startsWith("stack") || a.startsWith("thread")) return "stackar";
                StringBuilder b = new StringBuilder();
                for (int i = 0; i < a.length() && b.length() < 20; i++) {
                    char c = a.charAt(i);
                    if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || c == '_' || c == '.') b.append(c);
                    else if (b.length() > 0) break;
                }
                return b.length() > 0 ? "anon:" + b : "anon:annat";
            }
            if (name.startsWith("[stack")) return "stackar";
            if (name.equals("[heap]")) return "heap";
            if (name.startsWith("[")) return "kärnans";
            if (name.startsWith("/dev/ashmem") || name.startsWith("/memfd:") || name.startsWith("memfd:")) {
                if (name.contains("jit")) return "delat minne: jit";
                if (name.contains("dalvik")) return "delat minne: dalvik";
                if (name.contains("gralloc") || name.contains("Surface") || name.contains("Bitmap")) return "delat minne: bilder";
                return "delat minne";
            }
            if (name.startsWith("anon_inode:dmabuf") || name.startsWith("/dmabuf")) return "grafikbuffertar";
            if (name.startsWith("/dev/mali") || name.startsWith("/dev/kgsl") || name.startsWith("/dev/dri")) return "grafikkortet";
            if (name.startsWith("/dev/")) return "enheter";
            String n = name.endsWith(" (deleted)") ? name.substring(0, name.length() - 10) : name;
            if (n.endsWith(".so")) return n.contains("webview") || n.contains("WebView") || n.contains("chrome") ? "webbvyns kod" : "bibliotek";
            if (n.endsWith(".apk")) return "apk";
            if (n.endsWith(".dex") || n.endsWith(".vdex") || n.endsWith(".odex") || n.endsWith(".oat") || n.endsWith(".art") || n.endsWith(".jar")) return "appkod";
            if (n.endsWith(".ttf") || n.endsWith(".otf") || n.endsWith(".ttc")) return "typsnitt";
            if (n.endsWith(".pak") || n.endsWith(".dat") || n.endsWith(".bin")) return "webbvyns data";
            if (n.startsWith("/data/")) return "appens filer";
            return "andra filer";
        }

        /** The phone's memory and the app's own use of it, in bytes (pss: what the app holds, shared parts split). */
        @PluginMethod
        public void memory(PluginCall call) {
            try {
                ActivityManager am = (ActivityManager) getContext().getSystemService(Context.ACTIVITY_SERVICE);
                ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
                am.getMemoryInfo(mi);
                Debug.MemoryInfo dm = new Debug.MemoryInfo();
                Debug.getMemoryInfo(dm);
                JSObject r = new JSObject();
                r.put("avail", mi.availMem);
                r.put("total", mi.totalMem);
                r.put("low", mi.lowMemory);
                r.put("threshold", mi.threshold);
                r.put("pss", (long) dm.getTotalPss() * 1024L);
                r.put("classMb", am.getMemoryClass());
                r.put("largeClassMb", am.getLargeMemoryClass());
                r.put("heapMb", (int) (Runtime.getRuntime().maxMemory() / (1024L * 1024L))); // (V1.17.4: the limit that holds for this app now)
                r.put("heapUsedMb", (int) ((Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / (1024L * 1024L))); // (how much of it is in use)
                // V1.21.2 (the user, after three hours of Lång körning where the app's memory grew: which part grows?):
                // the same memory by part, as Android itself counts it – in bytes. Numbers only.
                if (Build.VERSION.SDK_INT >= 23) {
                    JSObject parts = new JSObject();
                    String[][] keys = {
                        {"java", "summary.java-heap"}, {"native", "summary.native-heap"}, {"graphics", "summary.graphics"},
                        {"code", "summary.code"}, {"stack", "summary.stack"}, {"other", "summary.private-other"}, {"system", "summary.system"}
                    };
                    for (String[] k : keys) {
                        try {
                            String v = dm.getMemoryStat(k[1]);
                            if (v != null) parts.put(k[0], Long.parseLong(v.trim()) * 1024L);
                        } catch (NumberFormatException e) {
                            // (a part the phone does not tell is left out)
                        }
                    }
                    r.put("parts", parts);
                }
                call.resolve(r);
            } catch (RuntimeException e) {
                call.reject("unavailable");
            }
        }

        /** Why the app's process ended the last times (newest first), as Android recorded it. Android 11 and newer. */
        @PluginMethod
        public void exits(PluginCall call) {
            JSArray list = new JSArray();
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    ActivityManager am = (ActivityManager) getContext().getSystemService(Context.ACTIVITY_SERVICE);
                    String pkg = getContext().getPackageName();
                    for (ApplicationExitInfo x : am.getHistoricalProcessExitReasons(pkg, 0, 10)) {
                        JSObject o = new JSObject();
                        o.put("t", x.getTimestamp());
                        o.put("reason", x.getReason());
                        o.put("importance", x.getImportance());
                        o.put("pss", x.getPss() * 1024L);
                        // V1.8.44: also what it held in all (rss), how it ended (the exit code or the signal) and which
                        // of the app's processes it was – empty for the app itself, else what follows the app's name
                        o.put("rss", x.getRss() * 1024L);
                        o.put("status", x.getStatus());
                        String pn = x.getProcessName();
                        if (pn == null || pn.equals(pkg)) pn = "";
                        else if (pn.startsWith(pkg)) pn = pn.substring(pkg.length());
                        o.put("proc", pn.length() > 60 ? pn.substring(0, 60) : pn);
                        String d = x.getDescription();
                        o.put("desc", d == null ? "" : d.length() > 120 ? d.substring(0, 120) : d);
                        list.put(o);
                    }
                }
                JSObject r = new JSObject();
                r.put("api", Build.VERSION.SDK_INT);
                r.put("list", list);
                // V1.18.3: the times the web part was taken away and the app started again by itself (newest first)
                JSArray gone = new JSArray();
                String gs = getContext().getSharedPreferences(GONE, Context.MODE_PRIVATE).getString("list", "");
                if (gs.length() > 0)
                    for (String g : gs.split(";")) {
                        String[] a = g.split(",");
                        if (a.length != 2) continue;
                        try {
                            JSObject o = new JSObject();
                            o.put("t", Long.parseLong(a[0]));
                            o.put("crash", "1".equals(a[1]));
                            gone.put(o);
                        } catch (NumberFormatException e) {
                            // skipped
                        }
                    }
                r.put("gone", gone);
                call.resolve(r);
            } catch (RuntimeException e) {
                call.reject("unavailable");
            }
        }

        /** The phone's warmth and the app's processor time, for Självtest. Whole numbers only: tenths of a degree,
         *  thousandths of the heat margin (1000 = Android starts to slow the phone down), milliseconds. */
        @PluginMethod
        public void vitals(PluginCall call) {
            try {
                Context c = getContext();
                JSObject r = new JSObject();
                Intent b = c.registerReceiver(null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED)); // the latest, nothing registered
                if (b != null) {
                    r.put("tempTenths", b.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -10000));
                    r.put("level", b.getIntExtra(BatteryManager.EXTRA_LEVEL, -1));
                    r.put("scale", b.getIntExtra(BatteryManager.EXTRA_SCALE, -1));
                    r.put("plugged", b.getIntExtra(BatteryManager.EXTRA_PLUGGED, 0) != 0);
                }
                // V1.19.14 (the battery watcher, 74c): the charge the battery holds now, in microampere-hours – what
                // Android itself counts; no permission, nothing registered. Phones that do not count it answer 0 or less.
                BatteryManager bm = (BatteryManager) c.getSystemService(Context.BATTERY_SERVICE);
                if (bm != null) {
                    int cc = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CHARGE_COUNTER);
                    if (cc > 0) r.put("chargeUah", cc);
                }
                PowerManager pm = (PowerManager) c.getSystemService(Context.POWER_SERVICE);
                if (pm != null && Build.VERSION.SDK_INT >= 29) r.put("thermal", pm.getCurrentThermalStatus());
                if (pm != null && Build.VERSION.SDK_INT >= 30) {
                    float hr = pm.getThermalHeadroom(10);
                    if (!Float.isNaN(hr)) r.put("headroomMilli", Math.round(hr * 1000));
                }
                r.put("cpuMs", Process.getElapsedCpuTime());
                call.resolve(r);
            } catch (RuntimeException e) {
                call.reject("unavailable");
            }
        }

        /** The phone as Android describes it, for Diagnosverktyg (V1.8.44; see 7 at the top). Whole numbers, yes/no and
         *  Android's own short words: fontMilli is the phone's text size in thousandths (1000 = normal), dpi the
         *  screen's density now and dpiStable as the phone is made (their ratio is the display size setting), perms
         *  the permissions the app has asked for by their last word, with + after the ones it has been given, and
         *  procMs how long the app's process has run. */
        @PluginMethod
        @SuppressWarnings("deprecation") // the older ways to ask about the app's own package, its build number and the vibrator: the same on every Android the app runs on
        public void device(PluginCall call) {
            try {
                Context c = getContext();
                JSObject r = new JSObject();
                r.put("maker", Build.MANUFACTURER);
                r.put("model", Build.MODEL);
                r.put("android", Build.VERSION.RELEASE);
                r.put("api", Build.VERSION.SDK_INT);
                if (Build.VERSION.SDK_INT >= 23) r.put("patch", Build.VERSION.SECURITY_PATCH);
                if (Build.VERSION.SDK_INT >= 31) r.put("soc", Build.SOC_MODEL);
                if (Build.SUPPORTED_ABIS != null && Build.SUPPORTED_ABIS.length > 0) r.put("abi", Build.SUPPORTED_ABIS[0]);
                try {
                    PackageInfo pi = c.getPackageManager().getPackageInfo(c.getPackageName(), PackageManager.GET_PERMISSIONS);
                    r.put("app", pi.versionName);
                    r.put("build", Build.VERSION.SDK_INT >= 28 ? pi.getLongVersionCode() : (long) pi.versionCode);
                    r.put("first", pi.firstInstallTime);
                    r.put("updated", pi.lastUpdateTime);
                    JSArray perms = new JSArray();
                    String[] asked = pi.requestedPermissions;
                    int[] flags = pi.requestedPermissionsFlags;
                    for (int i = 0; asked != null && i < asked.length; i++) {
                        boolean given = flags != null && i < flags.length && (flags[i] & PackageInfo.REQUESTED_PERMISSION_GRANTED) != 0;
                        perms.put(asked[i].substring(asked[i].lastIndexOf('.') + 1) + (given ? "+" : ""));
                    }
                    r.put("perms", perms);
                } catch (PackageManager.NameNotFoundException e) {
                    r.put("app", ""); // the app's own package is always there; the web part shows the rest without it
                }
                ApplicationInfo ai = c.getApplicationInfo();
                r.put("target", ai.targetSdkVersion);
                r.put("debug", (ai.flags & ApplicationInfo.FLAG_DEBUGGABLE) != 0);
                r.put("backup", (ai.flags & ApplicationInfo.FLAG_ALLOW_BACKUP) != 0);
                if (Build.VERSION.SDK_INT >= 26) {
                    PackageInfo wv = WebView.getCurrentWebViewPackage();
                    if (wv != null) {
                        r.put("wv", wv.packageName);
                        r.put("wvVer", wv.versionName);
                    }
                }
                Configuration cf = c.getResources().getConfiguration();
                r.put("fontMilli", Math.round(cf.fontScale * 1000f));
                r.put("night", (cf.uiMode & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES);
                r.put("dpi", c.getResources().getDisplayMetrics().densityDpi);
                if (Build.VERSION.SDK_INT >= 24) r.put("dpiStable", DisplayMetrics.DENSITY_DEVICE_STABLE);
                PowerManager pm = (PowerManager) c.getSystemService(Context.POWER_SERVICE);
                if (pm != null) {
                    r.put("powerSave", pm.isPowerSaveMode());
                    if (Build.VERSION.SDK_INT >= 23) r.put("battOpt", pm.isIgnoringBatteryOptimizations(c.getPackageName()));
                }
                ActivityManager am = (ActivityManager) c.getSystemService(Context.ACTIVITY_SERVICE);
                if (am != null) {
                    r.put("lowRam", am.isLowRamDevice());
                    if (Build.VERSION.SDK_INT >= 28) r.put("bgRestricted", am.isBackgroundRestricted());
                }
                Vibrator vb = (Vibrator) c.getSystemService(Context.VIBRATOR_SERVICE);
                r.put("vibrator", vb != null && vb.hasVibrator());
                AudioManager au = (AudioManager) c.getSystemService(Context.AUDIO_SERVICE);
                if (au != null) r.put("ringer", au.getRingerMode()); // 0 silent, 1 vibrate, 2 with sound
                if (Build.VERSION.SDK_INT >= 24) r.put("procMs", SystemClock.uptimeMillis() - Process.getStartUptimeMillis());
                call.resolve(r);
            } catch (RuntimeException e) {
                call.reject("unavailable");
            }
        }

        /** A JPEG photo made at most max pixels on its long side, turned the way the camera said, packed as a JPEG of
         *  quality q (the same as the web part: 1500 px, 80). In and out as base64 text; ms is the time taken here. */
        @PluginMethod
        public void shrinkPhoto(PluginCall call) {
            String data = call.getString("data");
            int max = call.getInt("max", 1500);
            int q = call.getInt("q", 80);
            if (data == null || max < 16 || q < 10 || q > 100) {
                call.reject("bad input");
                return;
            }
            long t0 = System.nanoTime();
            Bitmap bmp = null;
            Bitmap out = null;
            try {
                byte[] in = Base64.decode(data, Base64.DEFAULT);
                BitmapFactory.Options o = new BitmapFactory.Options();
                o.inJustDecodeBounds = true;
                BitmapFactory.decodeByteArray(in, 0, in.length, o);
                if (o.outWidth <= 0 || o.outHeight <= 0) {
                    call.reject("not a photo");
                    return;
                }
                int ori = ExifInterface.ORIENTATION_NORMAL;
                if (Build.VERSION.SDK_INT >= 24) {
                    try {
                        ori = new ExifInterface(new ByteArrayInputStream(in)).getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL);
                    } catch (IOException e) {
                        ori = ExifInterface.ORIENTATION_NORMAL; // no readable turn: as it is
                    }
                }
                int side = Math.max(o.outWidth, o.outHeight), sample = 1;
                while (side / (sample * 2) >= max) sample *= 2; // read at a half, a quarter… but never smaller than wanted
                BitmapFactory.Options r2 = new BitmapFactory.Options();
                r2.inSampleSize = sample;
                bmp = BitmapFactory.decodeByteArray(in, 0, in.length, r2);
                if (bmp == null) {
                    call.reject("not a photo");
                    return;
                }
                float k = Math.min(1f, (float) max / Math.max(bmp.getWidth(), bmp.getHeight()));
                Matrix m = new Matrix();
                m.setScale(k, k);
                switch (ori) {
                    case ExifInterface.ORIENTATION_FLIP_HORIZONTAL: m.postScale(-1, 1); break;
                    case ExifInterface.ORIENTATION_ROTATE_180: m.postRotate(180); break;
                    case ExifInterface.ORIENTATION_FLIP_VERTICAL: m.postScale(1, -1); break;
                    case ExifInterface.ORIENTATION_TRANSPOSE: m.postRotate(90); m.postScale(-1, 1); break;
                    case ExifInterface.ORIENTATION_ROTATE_90: m.postRotate(90); break;
                    case ExifInterface.ORIENTATION_TRANSVERSE: m.postRotate(-90); m.postScale(-1, 1); break;
                    case ExifInterface.ORIENTATION_ROTATE_270: m.postRotate(-90); break;
                    default: break;
                }
                out = Bitmap.createBitmap(bmp, 0, 0, bmp.getWidth(), bmp.getHeight(), m, true);
                ByteArrayOutputStream jpg = new ByteArrayOutputStream();
                if (!out.compress(Bitmap.CompressFormat.JPEG, q, jpg)) {
                    call.reject("could not pack");
                    return;
                }
                JSObject r = new JSObject();
                r.put("data", Base64.encodeToString(jpg.toByteArray(), Base64.NO_WRAP));
                r.put("w", out.getWidth());
                r.put("h", out.getHeight());
                r.put("ms", (System.nanoTime() - t0) / 1000000L);
                call.resolve(r);
            } catch (RuntimeException | OutOfMemoryError e) {
                call.reject("could not make smaller");
            } finally {
                if (out != null && out != bmp) out.recycle();
                if (bmp != null) bmp.recycle();
            }
        }
    }

    // Capacitor passes every intent through here – also the one the app was started with (BridgeActivity.load)
    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(opened(intent));
    }

    @SuppressWarnings("deprecation")
    private static Intent opened(Intent intent) {
        if (intent == null || !Intent.ACTION_SEND.equals(intent.getAction())) return intent;
        Parcelable file;
        try {
            file = intent.getParcelableExtra(Intent.EXTRA_STREAM);
        } catch (RuntimeException e) {
            return intent; // extras from another app that cannot be read
        }
        if (!(file instanceof Uri)) return intent;
        Intent view = new Intent(intent);
        view.setAction(Intent.ACTION_VIEW);
        view.setDataAndType((Uri) file, intent.getType());
        return view;
    }
}
