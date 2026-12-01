package se.planpin.app;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.app.ApplicationExitInfo;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.AudioManager;
import android.media.ExifInterface;
import android.media.MediaRecorder;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.PowerManager;
import android.os.Process;
import android.os.StatFs;
import android.os.SystemClock;
import android.os.Vibrator;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.webkit.WebView;
import com.getcapacitor.BridgeActivity;
import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.ActivityCallback;
import androidx.activity.result.ActivityResult;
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
 * 8. For Självtest (V1.13.3, the user): a film of the screen while the steps where something is to be seen run, so
 *    what the phone really shows can be looked at afterwards. Android asks the user every time (its own question – no
 *    app can skip it); without a yes nothing is filmed. The film has no sound, shows only the self-test's own test
 *    assignments and is saved in the phone's Filmer/PlanPin like the photos in Bilder/PlanPin – never sent anywhere.
 *    While it films, Android shows that it does (a notification and its own mark); it stops when the test is done.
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

        /** V1.13.3: a film of the screen for Självtest (see 8 above). recStart asks Android, and with a yes starts the
         *  film paused; recResume/recPause film the steps worth seeing; recStop ends it and puts it in Filmer/PlanPin. */
        @PluginMethod
        public void recStart(PluginCall call) {
            if (Build.VERSION.SDK_INT < 29) {
                call.reject("Android 10 eller nyare behövs för att filma");
                return;
            }
            if (Rec.busy()) {
                call.reject("filmar redan");
                return;
            }
            MediaProjectionManager pm = (MediaProjectionManager) getContext().getSystemService(Context.MEDIA_PROJECTION_SERVICE);
            if (pm == null) {
                call.reject("telefonen kan inte filma skärmen");
                return;
            }
            startActivityForResult(call, pm.createScreenCaptureIntent(), "recAsked");
        }

        @ActivityCallback
        private void recAsked(PluginCall call, ActivityResult result) {
            if (call == null) return;
            if (result.getResultCode() != Activity.RESULT_OK || result.getData() == null) {
                JSObject r = new JSObject();
                r.put("ok", false);
                r.put("why", "nej");
                call.resolve(r);
                return;
            }
            String name = call.getString("name", "PlanPin självtest");
            Rec.ask(call, result.getResultCode(), result.getData(), name);
            Intent svc = new Intent(getContext(), RecService.class);
            try {
                if (Build.VERSION.SDK_INT >= 26) getContext().startForegroundService(svc);
                else getContext().startService(svc);
            } catch (RuntimeException e) {
                Rec.fail("kunde inte starta filmningen: " + e.getClass().getSimpleName());
            }
        }

        @PluginMethod
        public void recResume(PluginCall call) {
            call.resolve(Rec.state(Rec.resume()));
        }

        @PluginMethod
        public void recPause(PluginCall call) {
            call.resolve(Rec.state(Rec.pause()));
        }

        @PluginMethod
        public void recStop(PluginCall call) {
            call.resolve(Rec.stop(getContext()));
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

    /** The film of the screen (8 above). One at a time; every step under one lock, since the plugin's calls and
     *  Android's own (the service, the projection ending) come on different threads. */
    static final class Rec {
        private static final Object LOCK = new Object();
        private static PluginCall pending;
        private static int code;
        private static Intent data;
        private static String name;
        private static MediaProjection mp;
        private static VirtualDisplay vd;
        private static MediaRecorder mr;
        private static ParcelFileDescriptor pfd;
        private static Uri uri;
        private static boolean on, paused, frames;
        private static long total, since;
        private static String ended; // why it ended before recStop (Android or the user stopped it), or null

        static boolean busy() {
            synchronized (LOCK) {
                return on || pending != null;
            }
        }

        static void ask(PluginCall call, int c, Intent d, String n) {
            synchronized (LOCK) {
                pending = call;
                code = c;
                data = d;
                name = n;
                ended = null;
            }
        }

        static void fail(String why) {
            PluginCall c;
            synchronized (LOCK) {
                c = pending;
                pending = null;
                data = null;
            }
            if (c != null) c.reject(why);
        }

        /** In the service, once it is in the foreground (Android 14 wants it so): the projection and the recorder. */
        static void begin(Service svc) {
            PluginCall c;
            JSObject r = new JSObject();
            synchronized (LOCK) {
                c = pending;
                pending = null;
                if (c == null || data == null) return;
                try {
                    MediaProjectionManager pm = (MediaProjectionManager) svc.getSystemService(Context.MEDIA_PROJECTION_SERVICE);
                    mp = pm.getMediaProjection(code, data);
                    data = null;
                    if (mp == null) throw new IllegalStateException("ingen projektion");
                    mp.registerCallback(new MediaProjection.Callback() {
                        @Override
                        public void onStop() {
                            synchronized (LOCK) {
                                if (on && ended == null) ended = "telefonen eller du avbröt filmningen";
                            }
                        }
                    }, new Handler(Looper.getMainLooper()));
                    DisplayMetrics dm = svc.getResources().getDisplayMetrics();
                    int sw = dm.widthPixels, sh = dm.heightPixels;
                    float k = Math.min(1f, 720f / Math.max(1, Math.min(sw, sh))); // 720p: as little load as possible
                    int w = Math.max(16, Math.round(sw * k / 16f) * 16), h = Math.max(16, Math.round(sh * k / 16f) * 16);
                    ContentValues cv = new ContentValues();
                    cv.put(MediaStore.MediaColumns.DISPLAY_NAME, name + ".mp4");
                    cv.put(MediaStore.MediaColumns.MIME_TYPE, "video/mp4");
                    cv.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_MOVIES + "/PlanPin");
                    cv.put(MediaStore.MediaColumns.IS_PENDING, 1);
                    ContentResolver cr = svc.getContentResolver();
                    uri = cr.insert(MediaStore.Video.Media.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY), cv);
                    if (uri == null) throw new IllegalStateException("ingen plats i Filmer");
                    pfd = cr.openFileDescriptor(uri, "w");
                    mr = Build.VERSION.SDK_INT >= 31 ? new MediaRecorder(svc) : new MediaRecorder();
                    mr.setVideoSource(MediaRecorder.VideoSource.SURFACE);
                    mr.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4);
                    mr.setVideoEncoder(MediaRecorder.VideoEncoder.H264);
                    mr.setVideoSize(w, h);
                    mr.setVideoFrameRate(30);
                    mr.setVideoEncodingBitRate(3_000_000);
                    mr.setOutputFile(pfd.getFileDescriptor());
                    mr.prepare();
                    vd = mp.createVirtualDisplay("PlanPin självtest", w, h, dm.densityDpi, DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR, mr.getSurface(), null, null);
                    mr.start();
                    mr.pause();
                    on = true;
                    paused = true;
                    frames = false;
                    total = 0;
                    r.put("ok", true);
                    r.put("w", w);
                    r.put("h", h);
                } catch (Exception e) {
                    String why = e.getClass().getSimpleName() + (e.getMessage() != null ? ": " + e.getMessage() : "");
                    cleanup(svc, false);
                    c.reject("kunde inte börja filma (" + why + ")");
                    svc.stopSelf();
                    return;
                }
            }
            c.resolve(r);
        }

        static long now() {
            return SystemClock.elapsedRealtime();
        }

        static String resume() {
            synchronized (LOCK) {
                if (!on) return ended != null ? ended : "filmar inte";
                if (ended != null) return ended;
                if (!paused) return null;
                try {
                    mr.resume();
                    paused = false;
                    frames = true;
                    since = now();
                    return null;
                } catch (RuntimeException e) {
                    ended = "filmen kunde inte fortsätta";
                    return ended;
                }
            }
        }

        static String pause() {
            synchronized (LOCK) {
                if (!on) return ended != null ? ended : "filmar inte";
                if (paused) return ended;
                try {
                    mr.pause();
                } catch (RuntimeException e) {
                    if (ended == null) ended = "filmen kunde inte pausas";
                }
                paused = true;
                total += now() - since;
                return ended;
            }
        }

        static JSObject state(String err) {
            JSObject r = new JSObject();
            synchronized (LOCK) {
                r.put("ok", err == null);
                if (err != null) r.put("why", err);
                r.put("ms", total + (on && !paused ? now() - since : 0));
            }
            return r;
        }

        static JSObject stop(Context ctx) {
            JSObject r = new JSObject();
            synchronized (LOCK) {
                if (!on) {
                    r.put("ok", false);
                    r.put("why", ended != null ? ended : "filmar inte");
                    return r;
                }
                if (!paused) total += now() - since;
                paused = true;
                long size = 0;
                try {
                    if (pfd != null) size = pfd.getStatSize();
                } catch (RuntimeException e) {
                    size = 0;
                }
                boolean kept = cleanup(ctx, frames);
                r.put("ok", kept);
                r.put("ms", total);
                r.put("name", name + ".mp4");
                r.put("folder", Environment.DIRECTORY_MOVIES + "/PlanPin");
                r.put("bytes", kept ? size : 0);
                if (ended != null) r.put("why", ended);
                else if (!kept) r.put("why", frames ? "filmen gick inte att spara" : "inget filmades");
            }
            ctx.stopService(new Intent(ctx, RecService.class));
            return r;
        }

        /** Everything let go; the film kept (no longer pending) or taken away again. Under LOCK. */
        private static boolean cleanup(Context ctx, boolean keep) {
            boolean ok = keep;
            if (mr != null) {
                try {
                    mr.stop();
                } catch (RuntimeException e) {
                    ok = false; // stopped without a single frame: Android gives no film
                }
                try {
                    mr.release();
                } catch (RuntimeException e) {
                    // already let go
                }
            }
            if (vd != null) vd.release();
            if (mp != null) {
                try {
                    mp.stop();
                } catch (RuntimeException e) {
                    // already stopped
                }
            }
            try {
                if (pfd != null) pfd.close();
            } catch (IOException e) {
                ok = false;
            }
            if (uri != null) {
                ContentResolver cr = ctx.getContentResolver();
                try {
                    if (ok) {
                        ContentValues cv = new ContentValues();
                        cv.put(MediaStore.MediaColumns.IS_PENDING, 0);
                        cr.update(uri, cv, null, null);
                    } else cr.delete(uri, null, null);
                } catch (RuntimeException e) {
                    ok = false;
                }
            }
            mr = null;
            vd = null;
            mp = null;
            pfd = null;
            uri = null;
            on = false;
            return ok;
        }
    }

    /** Android 14 lets a film of the screen be made only from a service in the foreground, with a notification. */
    public static class RecService extends Service {
        @Override
        public int onStartCommand(Intent intent, int flags, int startId) {
            NotificationManager nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
            Notification.Builder b;
            if (Build.VERSION.SDK_INT >= 26) {
                if (nm != null) nm.createNotificationChannel(new NotificationChannel("film", "Självtestets film", NotificationManager.IMPORTANCE_LOW));
                b = new Notification.Builder(this, "film");
            } else b = new Notification.Builder(this);
            Notification n = b.setContentTitle("PlanPin filmar självtestet")
                .setContentText("Filmen sparas i Filmer/PlanPin när testet är klart")
                .setSmallIcon(getApplicationInfo().icon)
                .setOngoing(true)
                .build();
            try {
                if (Build.VERSION.SDK_INT >= 29) startForeground(7, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PROJECTION);
                else startForeground(7, n);
            } catch (RuntimeException e) {
                Rec.fail("kunde inte starta filmningen: " + e.getClass().getSimpleName());
                stopSelf();
                return START_NOT_STICKY;
            }
            Rec.begin(this);
            return START_NOT_STICKY;
        }

        @Override
        public void onDestroy() {
            super.onDestroy();
        }

        @Override
        public IBinder onBind(Intent intent) {
            return null;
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
