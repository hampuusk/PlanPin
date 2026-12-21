# Nyheter och fixar efter uppdatering

Vad som är nytt eller ändrat i varje version som laddats upp till GitHub, nyaste först. Versionsnumret syns längst ner under Inställningar i appen.

---

## Kommande

- **Självtest, Extrem – Minnet del för del, tre delar till (V1.21.9):** skrivningen med en paus efter varje fil, frågan efter en fil som inte finns, och skrivningen utan den frågan – för att slå fast att minnet som samlas under skrivning bara väntar på webbdelens städning och inte är en läcka.
- **Självtest, Extrem – Minnet del för del tål att appen stängs (V1.21.8):** stänger telefonen appens webbdel mitt i provet säger rapporten nu i vilken del det hände och vad delarna före hade mätt, i stället för att allt går förlorat. Delarna som annars körs så fort telefonen kan hålls till samma takt som skrivningen genom bryggan.
- **Självtest, Extrem – Minnet del för del säger mer (V1.21.7):** körningen på telefonen pekade ut skrivningen av filer genom bryggan till Android-delen. Den delen är nu också uppdelad i sina tre led – göra filen till text, skicka texten, och skicka den i mindre delar – så att nästa körning säger vilket led det är. Provet tar ca 30 minuter.
- **Självtest, Extrem – nytt prov: Minnet del för del (V1.21.6):** kör varje del av appen för sig på telefonen (visa en ritning, öppna ett objekt, spara uppdraget, spara och läsa ett foto, skriva en fil genom bryggan, exportera Excel och PDF) i två omgångar och läser minnet före och efter. Rapporten pekar ut vilken del det är som tar minne. Avstängt från början – bocka i det i rutan för Extrem. Bara i Android-appen, ungefär 20 minuter.

- **Minnet som telefonen flyttat ut (V1.21.5):** Självtest (Lång körning och steget Minnets delar) och Diagnosverktyg säger nu hur mycket av appens minne telefonen packat ihop och flyttat ut till sitt växelminne, och vilka slag av minne det är. Appens eget minne räknas med det utflyttade, så det syns när appen tagit mer minne fast arbetsminnet ligger still. Raden "delat med systemet" heter nu "delat med systemet och utflyttat", eftersom Android räknar det utflyttade dit. Kräver den nya Android-appen.

- **Självtest, Lång körning – säkrare svar om minnet (V1.21.4):** trenden räknas över de lugna mätningarna (den lägsta av vart fjärde varv), så en långsam ökning inte drunknar i svängningen efter PDF-exporten. Appens eget minne (det ingen annan app delar) mäts för sig, och de slag av minne som ändrats mest nämns alltid med storlek i början och i slutet. Kräver den nya Android-appen.

- **Självtest, Lång körning – minnet efter slag (V1.21.3):** Android-delens minne läses nu också efter slag av minne (delat minne, bibliotek, grafikbuffertar, appens filer med flera), så rapporten säger vad det är som växer i "delat med systemet" och "övrigt". Skriptets minne får ingen trend längre – webbläsaren säger det bara ungefär och sällan, så talen visas som de lästes. Kräver den nya Android-appen.

- **Självtest, Lång körning – vilket minne som växer (V1.21.2):** varje varv läses appens minne uppdelat (inbyggt minne, grafik, Java-delen, kod, skriptets minne, sidans delar och hur många bilder och filer som hålls öppna), och rapporten säger vilken del som växer säkert och vilka som ligger still. Nytt steg i Självtest i Android-appen: Minnets delar. Kräver den nya Android-appen – i en äldre står det att uppdelningen kommer med nästa uppdatering.
- **Diagnosverktyg (V1.21.2):** ny rad "Appens minne uppdelat" i Android-appen.

- **Under huven (V1.21.1):** varje funktion i appen har nu ett eget nummer i koden, med sina delar under samma nummer (exporten 16 med 16a–16r, självtestet 19 med 19a–19p). Bara filnamn och kommentarer är ändrade – appen fungerar precis som V1.21.

## V1.21 (2026-12-19)

Den här versionen samlar allt som kommit sedan V1.20 – det står under V1.20.11 till V1.20.36 här nedanför – och har gått igenom den stora testomgången. Nytt sedan V1.20.36:

- **Självtestets Lång körning säger tydligare om minnet växer.** Förut jämfördes hela ökningen med hur mycket minnet svänger mellan två varv, så en liten men jämn ökning över många varv kallades "ingen säker ökning". Nu räknas hur säker själva trenden är: efter många varv syns också en liten ökning, och rapporten skriver ut osäkerheten (till exempel "+51 MB i timmen (±48 MB) – en säker ökning"). En kort körning med samma svängningar sägs fortfarande vara osäker.
- **Rättat: nya, tomma ritningar stod överstrukna i flikraden.** Sedan V1.20.25 ströks namnet på varje ritning som inget hade gjorts på än, så ett nytt uppdrags flikar såg bortvalda ut. Nu är bara en ritning som du själv har valt bort ur exporten överstruken.
- **Rättat: Spara på telefon kunde stänga fel ruta.** Om du stängde rutan för den färdiga filen medan filerna sparades och öppnade något annat, stängdes det när sparningen blev klar. Nu stänger den bara sin egen ruta.
- **Kopiera pappersformat** visar ritningarna i två kolumner med små bilder, som Välj ritningar och Kopiera markeringar (förut en kolumn med stora bilder).
- **Under huven:** appens kod är sorterad om i delar med svenska namn efter vilken funktion de hör till. Det ändrar inget i hur appen fungerar.

## V1.20.36 (2026-12-17)

- **Självtestets rapport säger hur många steg som kördes**, till exempel "Kördes: 61 av 61 steg". Kördes något steg inte står det under en egen rubrik med varför. Saknas ett skäl räknas det som ett fel, så rapporten kan inte längre säga "Alla steg gick bra" om något hoppats över. Steg som inte hör till din telefon eller nivå står listade för sig med en förklaring.

- **Självtestet Extrem (Android-appen)** kör nu också stegen som bara finns på telefonen: Välj bild med telefonens bildväljare, Fil och länk som lämnas till appen, Foton till mobilens bilder, Automatisk säkerhetskopia, Radera uppdrag tar filerna med sig och Mappar i telefonen. Förut hoppades de över i Extrem, eftersom proven som stänger appen kom före dem.

## V1.20.34 (2026-12-16)

- **Självtestet (Android-appen)** har ännu ett nytt steg, Mappar i telefonen. Det prövar på telefonens egen lagring att en kopia i den gamla mappen Autokopior flyttas till Autobackup, och att en tom exportmapp tas bort medan en med filer står kvar.

- **Självtestet (Android-appen)** har ett nytt steg, Radera uppdrag tar filerna med sig. Det prövar på telefonens egen lagring att en fil som appen sparat för ett uppdrag tas bort med uppdraget, att en egen fil i mappen ligger kvar och att den tomma mappen tas bort. Provet använder ett påhittat uppdrag och rör inga av dina filer.

- **Photos:** foton som inte går att spara bland telefonens bilder hamnar nu i Documents/PlanPin/Photos i stället för i Foton.
- **Tomma exportmappar tas bort** när appen startar.
- **Radera uppdrag tar bort uppdragets filer:** när du raderar ett uppdrag och tiden för Ångra har gått ut, försvinner också allt appen har sparat för just det uppdraget: exporterna, säkerhetskopiorna av bara det uppdraget, filerna från Samarbeta och den automatiska kopian. Fotona bland telefonens bilder, säkerhetskopior av alla uppdrag, diagnosrapporterna och filer du själv har lagt i mapparna ligger kvar.

- **Mappar för filerna (Android-appen):** i Documents/PlanPin hamnar nu varje sorts fil i en egen mapp. Autobackup har de automatiska kopiorna, Exports har exporterna (i en mapp per uppdrag), Backup har säkerhetskopiorna du gör själv, Diagnostic har diagnosrapporterna och Collaboration har filerna från Samarbeta. Kopiorna i den gamla mappen Autokopior flyttas av sig själva till Autobackup, och den tomma mappen tas bort.

- **Ingen orange ruta runt reglaget** du just tryckt på. Att det är valt syns redan på reglaget och på kortets ram. Ringen visas bara när appen styrs med tangentbord.

- **Inget hoppar eller blinkar** när du trycker i Kopiera markeringar, Kopiera pappersformat och Välj ritningar. Korten står still, småbilderna blinkar inte och sidan flyttar sig inte.
- **Kopiera-knappen** säger nu bara "Kopiera (2)" i stället för "Kopiera till 2 ritningar".

- **Kopiera pappersformat:** under Pappersformat heter knappen nu "Kopiera till andra ritningar…", som för markeringarna. Du väljer själv vilka PDF-ritningar som ska få formatet, och korten visar vilket format varje ritning har nu. Kalibrerade skalor ändras inte, och Ångra tar tillbaka det.
- **Förvald grupp i nya uppdrag:** i Grupper för alla uppdrag finns nu ★. Den grupp som har stjärnan blir förvald i varje nytt uppdrag. Inne i ett uppdrag kan du välja en annan förvald grupp, och uppdrag du redan har ändras inte.

- **Självtestet:** i jämförelsen mot förra körningen räknas Lång körning inte längre. Den går så länge du väljer, så 30 mot 120 minuter stod som +292 %. Totalen räknas utan den, och rapporten säger det.

- **En tom ritning kan tas med i exporten.** En ritning utan objekt och utan något ritat är inte vald från början, precis som förut, men nu kan du bocka i den i Exportera eller i Ritningsinställningar och få med den ändå. Texten om att den inte kommer med är borta. En flik eller ritning som inte kommer med i exporten är överstruken, också en tom.
- **Radera flik:** i Ritningsinställningar för en flik med en enda ritning heter knappen nu Radera flik. Har fliken flera ritningar heter den Radera ritning och tar bara den ritningen.
- **Namn på flik/plan/byggnadsdel** heter rutan för flikens namn nu.
- **Kortare texter:** Språk i export, Säkerhetskopia, Skala, Pappersformat, Ritningsordning, Snabbtexter och Kategorier, grupper och snabbtexter har fått dina formuleringar. Listorna med objekt som saknar foto eller beskrivning säger "Tryck för att se vilka".
- **Exempeltext:** rutorna visar exempel som "t.ex. Kvarteret Hästen" för uppdragsnamn och "t.ex. Anna Andersson" för den som inventerar.

- **Ändra på ett markerat ritningshuvud eller våningsplan** ändrar nu bara den markering som finns: dra i ett hörn eller flytta rutan. Ett drag utanför rutan flyttar ritningen i stället för att börja en ny ruta. Raden längst ner säger det också.

## V1.20.23 (2026-12-15)

- **Liknande beskrivningar ser ändringar inne i ord.** "Kabel saknar tätning" och "Kablar saknar tätning" föreslås nu, liksom nyckel/nycklar och fönster otätt/fönstren otäta. Varje ord ska vara minst 70 % likt ett ord i den andra texten; siffror måste vara exakt lika (rum 101 är inte rum 102) och texterna ha lika många ord.
- **Liknande beskrivningar:** "otät genomföring" och "otäta genomföringar" ses nu som liknande. Samma för de andra o-orden med ändelse – otätade, omärkta, oklassade, oisolerade, oskyddade, olåsta, ostängda.
- **Självtestets rapport:** tabellen "Under testet (var 30:e sekund)" visar nu också batteriet – nivån och hur mycket som gick åt sedan raden innan, eller att laddaren sitter i. Så syns vilken del av testet som drar batteri.
- **Självtestets rapport:** raden om laddaren sa "ja" om laddaren suttit i någon gång. Nu säger den om den satt i hela testet, inte alls, eller en del av tiden – och när den sattes i eller drogs ur.

## V1.20.19 (2026-12-14)

- **Under huven:** objektets ruta är uppdelad i mindre delar i koden. Inget ändras i hur appen fungerar.
- **Diagnos:** raden om vad exporten gjorde för att hålla filen under 20 MB sa samma sak en gång per fil. Nu sägs det en gång.

## V1.20.17 (2026-12-14)

- **Snabbare export när filen blir för stor.** I stället för att göra om alla foton och lägesbilder steg för steg räknar appen ut vilket steg som räcker – eller att inget räcker – och tar det direkt. Diagnos visar vad exporten gjorde för att hålla filen under 20 MB.
- **Självtest med egna foton:** fotona och ritningen läses in direkt när du väljer dem, så telefonen inte hinner stänga åtkomsten innan testet kommer fram till dem. Foton som inte går att läsa sägs direkt.

## V1.20.16 (2026-12-13)

- **Snabbare export av mycket stora uppdrag.** När filen ändå inte kan komma under 20 MB lämnas lägesbilderna i full storlek i stället för att göras mindre i onödan. Exporten går fortare (upp till ett par minuter vid 2000 objekt) och lägesbilderna blir skarpare; filen blir något större. Uppdrag som ryms under 20 MB påverkas inte.

## V1.20.15 (2026-12-13)

- **Symbolerna och linjerna följer ritningens skala.** Skyltar är 7,5 mm på 1:50 och 1:100 och krymper på grövre skalor ner till 4 mm (1:200 och grövre), så de inte täcker halva rummet. Dörrars och fönsters brandklass följer med men texten blir aldrig mindre än 2 mm. Brandcellsgränsen är 1 mm på 1:50 och 1:100 och tunnare på grövre skalor (minst 0,35 mm). Ritade väggar får en tjocklek som motsvarar 10 cm (tunn) och 20 cm (tjock). Gäller i appen och i exporten, också i gamla uppdrag. Ritningar utan skala ser ut som förut.
- **Symbolstorlek är borttagen.** Storleken bestämdes av pappersformatet, vilket gav konstiga resultat – nu bestämmer skalan. Pappersformat visas bara när ritningen har ett papper.
- **Flytta på en platta:** ritningen hoppade ibland ner under Flytta-raden när objektet låg nära ritningens kant. Nu står den still när hela ritningen redan syns.

---

- **Självtest med egna foton:** när ett eget foto inte går att använda säger rapporten nu varför – var det tog stopp, felets egna ord, filens sort och storlek (aldrig filens namn).

## V1.20.13 (2026-12-13)

- **Snabbare export av mycket stora uppdrag – nu också när det är lägesbilderna och ritningarna som gör filen stor.** Förra rättningen gällde bara när fotona ensamma var större än 20 MB. Nu räknar appen efter första skrivningen: vore filen för stor även helt utan lägesbilder, görs de mindre en gång och filen skrivs en gång till, i stället för två gånger var. Filen blir densamma.
- **Självtestets rapport:** likadana exporter i rad (Lång körning gör tre Excel-filer per varv) sägs en gång, med en rad om hur många fler. Testets lista rymmer 320 exporter mot 50, så de första stegens exporter trängs inte ut av en lång körning.


---

## V1.20.12 (2026-12-12)

- **Självtestets rapport kommer med hel.** Rapporten från Extrem kapades i slutet (tider, fel, minne och avslut föll bort). Nu säger varje export sina ritningar på en rad och nämner bara de tre som tog längst, rapporten får vara dubbelt så lång, och blir den ändå för lång tas rader bort ur exporternas detaljer – aldrig slutet.
- **Jämförelsen med förra körningen** säger ”nytt steg” om ett steg som inte fanns eller inte prövades förra gången, i stället för miljontals procent.
- **Snabbare export av mycket stora uppdrag.** När fotona ensamma är större än 20 MB skrivs filen en gång i stället för tre. Filen blir densamma.
- **Välj ritningar** i stora uppdrag: att bocka av eller i en ritning går fortare (uppdraget numrerades om på prov för varje bock, också när numreringen inte var vald).


---

## V1.20.11 (2026-12-12)

- **Snabbare i stora uppdrag.** Att öppna och spara ett objekt gick trögt när uppdraget hade väldigt många objekt (över tusen) – appen räknade om listan över alla objekt om och om igen. Nu görs den en gång. Med 1 500 objekt går det ungefär åtta gånger fortare att öppna ett objekt och fem gånger fortare att spara.
- **Granska-knappen är kort.** När förslag eller möjliga dubbletter väntar i Samarbeta står det ”Granska (3)” – förslag och dubbletter ihop – i stället för en lång text som gick på två rader bredvid Exportera.
- **Skapa uppdrag** och **Lägg till flik** heter bara så, också när flera ritningar är valda (antalet står redan ovanför).
- **Sortera** på startsidan: de fem valen är lika breda också på den smalaste telefonen (texten är ett snäpp mindre).
- **Rubriken följer numret.** När ett ställe görs till eget objekt, eller ett objekt görs till samma brist som ett annat, visar rubriken det nya numret direkt, som brickan.
- Ett besked (”Objekt 3 sparat”) försvinner när objektlistan öppnas, så att det inte ligger över knapparna.
- **Självtestet med egna foton och egen ritning:** testet kunde stanna efter en stund med ”Bilden gick inte att läsa” – telefonen slutar efter ett tag låta appen läsa en vald fil. Nu läses dina filer en gång när testet börjar, och testet arbetar sedan på kopior i minnet. En bild blir inte heller kvar om testet stannar mitt i ett objekt.
- **Platta:** rutorna är bredare (760 px) och Välj ritningar visar tre ritningar per rad. När du flyttar ett objekt från dess ruta hamnar ritningen ovanför raden med Avbryt och Klar.
- Inställningen heter nu **Håll still för att fästa** – den gäller allt du sätter ut på ritningen.
- När du markerar ritningshuvud eller våningsplan säger raden längst ner hur: **Dra en ruta runt planet.**
- Raden **Liknar …**: Samma brist som … står på en egen rad, de två andra knapparna är lika breda.
- **Kategori** utan kategorier säger ”Inga kategorier än.” i stället för en tom rad.
- **Markerade områden:** ritningshuvudet och ett ensamt våningsplan är nu rader med ⋯ (Ändra och Radera bakom), som våningsplanen i listan. Förut gick ”Ändra ritningshuvud” på två rader på telefonen.
- **Radera checkpunkt** finns nu också hos medhjälparen i rutan som en checkpunkt på ritningen öppnar – som i checklistan.
- Våningsplanets namn står inne i rutan medan du markerar, inte över hörnet.
- **Skärmläsare:** i Slå ihop? hör rubrikerna ihop med sina val, och raden ”Liknar …” läses inte upp på nytt för varje bokstav.
- **Checklistan:** om telefonen var full när en godkänd checkpunkt raderades kunde dess foton försvinna fast raderingen inte gick att spara. Nu tas fotona bort först när det är sparat.
- Hela appens kod har mätts (vad som tar tid, vad som står dubbelt) och städats där det gav mest. Inget annat ska märkas i appen.


---

## V1.20 (2026-12-12)

Samlar V1.19.1–V1.19.28 och det som hittades vid paketeringens granskningar.

- **Platta, medhjälpare och ägare:** också Skicka fil (medhjälparen) och Granska (ägaren, när förslag väntar) står uppe på en bred skärm.
- **Platta, lägen på ritningen:** när Skala, Markera ritningshuvud eller våningsplan, eller Placera checkpunkt startas på en bred skärm passas ritningen in ovanför raden med Avbryt och Klar, så att ritningshuvudet inte hamnar under den.
- **Rättat:** förhandsvisningens bilder i Exportera står nu i samma ordning som sidorna i filen (med två grupper på flera ritningar stod de i en annan ordning).
- **Rättat:** en ändrad säkerhetskopia med halva nummer (till exempel 2,5) kunde läsas in som en plats långt ner bland bokstäverna (2ay). Ett sådant nummer blir nu ett eget objekt, som förut.
- **Rättat:** ”Från Hjälparen” i Samarbetas förslag börjar med stor bokstav.
- **Platta:** på en bred skärm (en platta eller en telefon på sidan) står Exportera uppe bredvid Ritning och Uppdrag, så ritningen får hela höjden. Den som hjälper till via Samarbeta får sin Skicka fil uppe på samma sätt. Knappen ”+ Nytt uppdrag” under listan på startsidan är lika bred som ett kort i stället för att gå över hela skärmen. På en vanlig telefon är allt som förut.
- **Spara:** knappen som sparar ett objekt, en checkpunkt eller en skala heter nu bara Spara – numret står redan i rubriken. Den gick förut på två rader på smala telefoner.
- **Tillbaka-länkar:** står alltid på en rad och kortas med … om de inte får plats.
- **⋯ på en rad:** öppnar nu en liten ruta ovanför knappen med Ändra och Radera under varandra. Raden står kvar som den är – förut kunde ett långt namn tryckas ihop till en bokstav. Gäller kategorier, grupper, snabbtexter, checklistan och våningsplanen.
- **Ändra checkpunkt:** i checklistan kan du nu ändra texten på en checkpunkt i efterhand – under ⋯ på raden, tillsammans med Radera (och Flytta för en som ligger på ritningen). Placera står kvar direkt på raden för en checkpunkt som inte är utplacerad.
- **Snyggare och tydligare:** Objektstyp visar den valda som övriga val (orange kant, ingen svart knapp); Säkerhetskopia har tre knappar under varandra – Spara med lösenord, Spara utan lösenord och Avbryt; Diagnosverktygets knappar står på en rad och texten är större; sökfälten är lika höga som andra fält.
- **Lättare att läsa och träffa:** fältens kanter syns tydligare, Ångra i beskedet är lättare att träffa, texten under PDF/Word/Excel och antalet på startsidans kort är tydligare, och Kalibrera skala har Avbryt i stället för Klar.
- **Enhetligare texter:** det står Ändra överallt (inte Redigera), citat står inom ”…”, varje fras börjar med stor bokstav, startsidans kort visar nummer, datum och ritningar på var sin rad, kategorierna i objektlistan står som de är skrivna (inte VERSALER), och tipsrutan om objekt utan plats göms när objektlistan är öppen. Inställningarnas rader för Utseende och layout och Säkerhet och lagring använder samma ord som sidorna.
- **Radera checkpunkt:** en checkpunkt på ritningen har nu Radera checkpunkt i sin ruta, precis som ett objekt har Radera objekt. Den tas bort ur checklistan och från ritningen.
- **Flytta objekt borttagen:** du flyttar ett objekt genom att hålla kvar på det på ritningen. Ett objekt som inte ligger på ritningen har kvar Placera på ritning.
- **Grupp och kategori på en rad:** i objektets ruta är grupperna och kategorierna nu en rad var som du sveper i sidled, i stället för många rader. Den valda står först, raden tonar ut i kanten när det finns fler, och + Ny grupp / + Ny kategori ligger på en egen rad under så att de alltid syns. Samma sak i Byt grupp och Byt kategori när du har valt flera objekt, och för Objektstyp i kontrolluppdrag.
- **Rättat:** objektets nummer högst upp i objektets ruta (till exempel 14b) kunde dela sig på två eller tre rader när ritningens namn bredvid var långt. Nu står numret alltid på en rad och det är ritningens namn som får ge plats; samma sak i objektlistan och sidolistan.
- **Prioritering:** fyra knappar som delar raden – 1, 2, 3 och Ingen. Med Ingen tar du bort en prioritering. Att trycka på den valda siffran igen gör ingenting längre.
- **Valen i en rad delar bredden lika:** alla rader med val (till exempel Sortera, Ljust eller mörkt, Samma brist | Bara samma text) delar nu hela bredden lika – två hälften var, tre en tredjedel var.
- **Rättat:** i Slå ihop liknande kunde ordet "null" stå i rutan när bristerna hade samma text.
- **Batteribevakare:** Diagnosverktyg har en ny del, Batteri, som visar vad som drar: tid, förbrukning och appens eget arbete uppdelat på Ritningen, Objektets ruta, Export, Kameran, I bakgrunden med flera. Självtestets rapport visar batteriet per del och vilka steg som drog mest. Förbrukningen är hela telefonens (skärmen räknas med); processortiden är appens egen. Tid med laddaren i räknas inte. Noggrann mätning (mAh) kräver nästa version av Android-appen.
- **Vilar i bakgrunden:** appens återkommande kontroller (lås, automatisk kopia, påminnelse, session) går inte längre när appen ligger i bakgrunden. Låset faller fortfarande när tiden är ute. När appen är stängd gör den ingenting, som förut.
- **Tangentbordet:** när tangentbordet kommer upp i Android-appen glider rutan jämnare upp ovanför det. Förut kunde rutan synas tom ett ögonblick på vägen.
- **Fler platser av samma brist:** en brist kan nu ha upp till 702 platser i stället för 26. Efter z fortsätter bokstäverna med aa, ab … az, ba … och hela vägen till zz. Söker du på en brist som är full säger appen det i stället för "Ingen brist hittades". Långa nummer, som 123zz, får plats i markeringarna på ritningen och i exporterna.
- **Liknande beskrivningar:** innan du exporterar visar Exportera om flera objekt har beskrivningar som liknar varandra, till exempel "Brandtätning saknas runt rör" och "brandtätningen saknas runt rören". Små skillnader räknas som lika: stora och små bokstäver, böjningar, ett stavfel och ord som "inte" och "ej". Tryck för att se förslagen. Bocka i dem som ska slås ihop och välj om de ska bli samma brist (1a, 1b, 1c) eller bara få samma text, och vilken text som ska gälla. Det du inte bockar i frågas inte om igen. Ångra finns efteråt. Redan när du skriver en beskrivning säger rutan om en annan brist liknar den, med "Samma brist som 3", "Använd texten" och "Inte samma".
- **Rättat:** ett sällsynt fel i felloggen ("Oväntat fel") när man bytte till en flik utan ritning medan en inzoomad PDF-ritning precis skulle bli skarp.
- **Samma brist görs på ett sätt:** "Samma brist som…" finns nu i varje objekts ruta, också i ett objekt du redan sparat. Kommer du på i efterhand att ett objekt är samma brist som ett annat väljer du det där, och ett objekt i en serie kan flyttas till en annan serie. Under sökrutan finns "Gör 3c till eget objekt". Rutan visar vilket nummer objektet får, ändringen görs när du sparar, och beskedet efteråt har Ångra. "+ Samma som objekt", platsernas brickor och ⋯-menyn är borta. Bredvid finns "Dela upp objektserien", som gör alla i serien till egna objekt. Ett objekt med fler än 2 foton kan väljas som samma brist: fotona är kvar, men du kan inte lägga till fler.
- **Full lagring känns igen bättre:** en full telefon svarar ibland inte att den är full, utan att bilden inte gick att skriva. Då ser appen efter hur mycket plats som är kvar, och är det nästan slut säger den "Lagringen är full" i stället för bara "Kunde inte spara" eller att bilden inte gick att läsa.
- **Självtest med egna filer:** tre steg som gick fel av testets egna skäl är rättade – steget med småbilder klagar inte på att din ritning inte är A1, steget som håller fram ett nytt objekt zoomar in när ritningen är full av objekt, och ditt foto läses in en gång i början i stället för igen två timmar senare.
- **Självtest med egen PDF:** din PDF används nu på alla ritningar i PDF-flikarna, sida för sida om och om igen. Testets egna ritningar finns kvar på en liten flik med två sidor, för stegen där testet måste veta rätt svar (pappersformat, skala och skärpa).
- **Självtestets förloppsrad:** räknar bara med de prov du har valt, och lär sig hur lång tid varje steg tog i förra hela testet av samma storlek på din telefon. Förut räknades avstängda prov med, så att raden stod länge på omkring 60 % och sedan sprang till 100 %.
- **Besked försvinner när något öppnas:** ett besked som "Skalan är 1:200" ligger inte längre kvar över nästa ruta, fråga eller lista. Besked med Ångra ligger kvar.
- **Pappersformat och Symbolstorlek är listor**, som Skala. Listorna ligger nu ovanpå det som finns under och är lika breda som sitt fält, också i Välj sidor.
- **Kortare knapp:** "A1 för alla 3 PDF-ritningar" får plats på en rad.
- **Självtest – Extrem:** Min ritning och Mina foton väljs först, och sedan öppnar knappen Välj ritning … eller Välj foton … filväljaren.
- **Tangentbord:** Tab i en öppen lista väljer raden du står på och går vidare.
- **Självtestet håller skärmen tänd hela vägen:** förut släppte den första exporten i testet skärmen, så stegen efter den sista exporten (säkerhetskopia, Samarbeta) kunde avbrytas av att telefonen somnade. Rapporten säger nu "ja, hela testet" eller om skärmen släpptes under testet.
- **Markera våningsplan** (i stället för Markera byggnad, under Ritningsinställningar → Markerade områden): när en ritning visar flera våningsplan markerar du varje plan för sig och ger dem namn. Lägesbilden i Word och PDF visar då bara objektets eget plan, med planets namn överst. I Excel står planets namn i kolumnen Ritning, och bladet Symboler räknar per våningsplan. Ett objekt hör till det plan det står i, eller annars det närmaste. Med bara ett våningsplan fungerar allt som förut, och en byggnad du redan har markerat blir ett våningsplan. Under Kopiera markeringar väljer du vilka våningsplan som ska kopieras.
- **Diagnosverktyget, två falska varningar borta** (från diagnosen efter inventeringen 2026-12-09): *numreringen har luckor eller dubbletter* visades för uppdrag med Samma brist på flera platser (3a, 3b räknades som luckor), och *avslutats medan den var framme* visades när du själv svept bort appen. Båda kontrollerna finns kvar för riktiga fel.
- **Diagnosverktyget, objekt utan plats:** generella objekt räknas inte längre som *objekt utan plats på sin ritning* – de ska inte ha någon plats. Saknar ett vanligt objekt plats står det nu också i vilket uppdrag, räknat uppifrån på startsidan (till exempel *i uppdrag 2 av 3*). Uppdragets namn står aldrig i rapporten.
- **Listan för Skala:** ett tryck utanför listan, till exempel på rutans rubrik, kunde stänga hela rutan om fingret vilade en stund innan det lyftes – listan stängdes när fingret sattes ned, rutan blev lägre och fingret lyftes utanför den. Nu stängs listan när trycket är klart. Platsens meny i objektets ruta fungerar på samma sätt.
- Självtestet: tiden i rutan visas som TT:MM:SS (till exempel 01:07:41) i stället för bara sekunder, och i Extrem börjar den inte om från 0 när appen startas om – den räknar från testets start.

---

## V1.19 (2026-12-09)

Samlar V1.18.1–V1.18.11. Det nya sedan V1.18.9:

- **Orsaken till bildfelen efter Extrem är hittad och rättad.** Efter provet *Nästan full lagring* föll allt som kom efter med *Failed to write blobs (InvalidBlob)* eller *kunde inte läsas*, och nästa test också, tills appen stängdes helt. Provet fyller telefonen, och när telefonen är full medan appen är öppen slutar webbdelen att lägga stora bilder i filer – det gäller sedan tills appen startas om. Extrem startar nu om appen av sig själv efter det provet och fortsätter, som efter *Appen stängs mitt i en sparning*.
- **Om det händer i vardagen** (telefonens lagring blir full medan appen är öppen, och en ny bild sedan inte går att spara): appen förklarar vad som hänt och frågar *Starta om appen?* – en gång. Det som redan är sparat finns kvar. I webbläsaren ber appen dig stänga och öppna den.
- Extrem, *Ont om minne*: när Android stänger appens webbdel medan minnet är fyllt görs provet om med mindre, i stället för att stå som FEL.
- Självtestet: i Tung och Extrem är nu bara de två första sidorna i varje testritning tunga (inskannad bakgrund, 15 000 linjer, 600 texter), resten lätta. Testerna tar ungefär lika lång tid som före V1.18.5. Vill du pröva hela tyngden av riktiga ritningar väljer du din egen ritning under *Ritningar i testet* i Extrem.

---

## V1.18.9 (2026-12-08)

- **Listorna har fått appens eget utseende.** Skala i Ritningsinställningar och Skala per sida i Välj sidor öppnade förut telefonens egen lista. Nu är det ett fält med en pil, och listan fälls ut under fältet i samma vita ruta som menyn vid + Lägg till. Det valda är markerat med färg och bock.
- **Pappersformat: A0 finns med** bland valen (Auto, A0, A1, A2, A3, A4).
- **Samma pappersformat på alla ritningar:** knappen *Använd A1 för alla PDF-ritningar* under valet ger alla PDF-ritningar i fliken samma format (eller i hela uppdraget, när ritningen inte ligger i en flik med flera PDF-ritningar). Appen frågar först. Bilder berörs inte.

---

## V1.18.8 (2026-12-08)

- **Välj pappersformat själv för en PDF-ritning.** Under Ritningsinställningar → Pappersformat och symbolstorlek finns nu Auto (PDF:ens eget), A1, A2, A3 och A4. Det är till för en PDF som sparats på ett annat papper än ritningen gjordes för. Det valda formatet gäller sedan överallt: symbolernas storlek, skalan 1:n, Kopiera markeringar och ritningssidan i exporten, som blir det valda formatet. Valet ligger kvar vid Byt underlag och följer med i säkerhetskopian. Auto ger PDF:ens eget tillbaka. En kalibrerad skala påverkas inte.
- Självtestet har ett nytt steg, *Eget pappersformat*.

---

## V1.18.7 (2026-12-08)

- Rättat i självtestet: med 2000 objekt blir protokollet två filer (testets generella objekt gör 2001), och stegen *Exportera Word* och *Åtgärdad/godkänd checkpunkt* läste bara den första. De läser nu alla Word-filerna. Appens export var rätt hela tiden.

---

## V1.18.6 (2026-12-08)

Efter Extrem-körningen med 2000 objekt (felet *Failed to write blobs (InvalidBlob)* med 2,5 GB ledigt):

- **Nya foton och ritningar ligger inte längre kvar som kopia i minnet.** När bilden är sparad håller appen den sparade filen i stället. Förut låg varje nytt foto kvar i webbdelens minne tills appen startades om.
- **En bild som telefonen vägrar spara försöks en gång till** från en ny kopia. Går det inte då heller står det i klartext: *Bilden kunde inte sparas – telefonen kunde inte läsa den. Försök igen.*
- **Felet räknas inte längre som full lagring** (det gjorde det sedan V1.18.3).
- Självtestet: steget *Objekt med foton* säger vid fel hur långt det kom, och rapporten säger om något foto gick in först vid andra försöket.

---

## V1.18.5 (2026-12-08)

Självtestet:

- **Kameraproven: två foton på samma ritning, sedan byte, och inzoomat** så att den skarpa bilden ur PDF:en finns i minnet när kameran öppnas.
- **Tyngre testritningar på Tung och Extrem:** inskannad bakgrund, 15 000 linjer och 600 texter per sida – ungefär 4 MB per fil och tre gånger så tunga att rita som förut.
- **Egen ritning och egna foton i Extrem:** två nya rader, *Ritningar i testet* och *Foton i testet* – testets egna eller en fil du väljer från telefonen. Din ritning (högst 6 sidor) och dina foton (högst 20) används i hela körningen. Inget sparas, och rapporten nämner aldrig filnamnen.
- **Ny knapp: Prova med egen ritning** (under Prova med egna foton i Diagnos): läser in ritningen som ett tillfälligt uppdrag, visar varje sida, zoomar in, öppnar kameran på den och gör en PDF – sedan tas allt bort. Prova med egna foton finns kvar som förut.
- Rättat i testet: steget *Håll fram* letar nu upp en tom plats där objektet faktiskt får plats att flyttas (föll på ritningar med tom kant upptill).

---

## V1.18.4 (2026-12-08)

Självtestet, efter andra Extrem-körningen på telefonen:

- **Kameraproven görs nu som på ett platsbesök:** från ritningsvyn, på en PDF-ritning med ett objekt öppet. Förut öppnades kameran från den vy testet råkade stå i, och då höll appen ingen ritning i minnet. Gäller alla nivåer.
- **Lång körning i Extrem: välj 30, 60 eller 120 minuter.** Valet visas när Lång körning är påslaget. Rapporten säger nu minnets trend i MB per timme över alla varv, och om ökningen är mindre än svängningarna mellan varven.
- **Rättat: provet Nästan full lagring lämnade 1 kB i stället för 25 MB.** Nu mäts det som är kvar, och filen kortas tills 25 MB verkligen är ledigt.
- **Rättat: de avsiktliga stängningarna stod kvar som ”avbrutet” i Diagnos.**
- **Rättat: minnet som provet Ont om minne fyllde låg kvar en stund efteråt** och gav siffran ”skriptet 1640 MB” vid senare exporter. Minnet fylls nu i en egen tråd som avslutas direkt när provet är klart.

---

## V1.18.3 (2026-12-08)

Fel som nivån Extrem i självtestet hittade på telefonen:

- **Rättat: appens minne växte för varje export, förhandsvisning och inläst PDF.** PDF-läsaren i appen stängde aldrig de PDF:er den hade läst – varje ritning i en export, varje förhandsvisning och varje fil vald i Ny ritning lämnade kvar en egen tråd med en kopia av filen tills appen stängdes. Efter många exporter tog minnet slut och Android stängde appen. Nu stängs varje PDF när den är läst.
- **Appen startar om sig själv i stället för att krascha när Android tar bort dess webbdel.** Det händer när telefonen har ont om minne. Förut stängdes appen direkt. Nu startar den om, säger varför, och det står i Diagnos under Avslut och avbrutna jobb. Det som var sparat finns kvar; det du just skrev i en öppen ruta kan gå förlorat. Händer det två gånger inom 20 sekunder stängs appen som förut.
- **Rättat: full lagring kändes inte igen.** När telefonens lagring var full fick du ett allmänt fel i stället för beskedet att lagringen är full.
- **Självtestet Extrem:** provet Ont om minne vet nu vid hur mycket Android stängde appen, säger det och gör om provet med mindre. Rapporten har med mätningarna från före omstarterna och säger hela tiden från start till slut. De avsiktliga stängningarna står inte längre som avbrutna jobb.

---

## V1.18.2 (2026-12-08)

- **Ny nivå Extrem i självtestet, i stället för Tung+** (Inställningar → Diagnosverktyg): allt som Tung gör, på ett stort testuppdrag, och sedan prov för ovanliga fall. Före start väljer du storlek (500, 1000 eller 2000 objekt med två foton var) och vilka prov som ska med (V1.18.2):
  - **Appen stängs mitt i en sparning** – fem gånger, och öppnas igen av sig själv. Uppdraget ska vara helt varje gång. Kommer appen inte tillbaka öppnar du den själv, så fortsätter testet.
  - **Ont om minne** – minnet fylls tills telefonen har lite kvar, och sedan sparas ett foto, exporteras en PDF och öppnas kameran.
  - **Nästan full lagring** – lagringen fylls tills 25 MB är kvar. En kopia som inte får plats ska nekas utan att lämna en halv fil, och appen ska spara som vanligt när platsen är tillbaka.
  - **Allt på en gång** – kopia, export, kamera och foton samtidigt.
  - **Ut och in ur appen 100 gånger** – uppdraget kontrolleras under tiden.
  - **Lång körning** (25 minuter, av från början) – mäter om appens minne växer.
  - **Trasig data** (av från början) – ett foto som saknas och en post med skräp ska upptäckas.
  - Det som Tung+ gjorde (kameran medan en stor kopia skrivs) ingår.
  - Rapporten börjar med svagaste punkten och proven för sig. Stängs appen under ett prov står det som FEL och nästa prov körs när appen öppnas igen. Är batteriet lågt varnar appen före start, och under 15 % utan laddare avslutas testet i ordning.
  - Bara testuppdraget rörs och det tas bort efteråt. Inget foto hamnar i mobilens bilder och inget lämnar telefonen. Proven som stänger appen, fyller lagringen och går ut och in ur appen finns bara i Android-appen.
- **Rättat: självtestet sa ”rapporten innehöll text ur uppdraget”** efter att ett tidigare självtest hade avbrutits av telefonen. Det var testets eget namn i listan över avbrutna jobb (V1.18.2).

---

## V1.18.1 (2026-12-07)

- **Telefonen somnar inte under självtestet eller en export:** Android-appen håller nu själv skärmen tänd så länge jobbet går, också i batterisparläge och efter att kameran varit öppen. Förut kunde låset släppa så fort appen doldes ett ögonblick. Ingen ny behörighet behövs (V1.18.1).
- **Självtestet väntar på att appen är framme innan kameran öppnas:** ligger appen bakom något annat eller är skärmen släckt väntar kameraproven upp till en minut. Kommer appen inte fram står det ”prövades inte” (EJ) i rapporten i stället för FEL, och sammanfattningen säger hur många steg som inte prövades (V1.18.1).
- **Rättat: ett kameraprov som aldrig fick svar** låg kvar och fick nästa steg att falla med ”busy” (V1.18.1).

---

## V1.18 (2026-12-07)

- **Placera ett ställe till säger det bara en gång:** beskedet ”Tryck för att placera 1b” som låg ovanpå raden längst ned är borta – raden säger det redan. En lång checkpunktstext i raden kortas med … så att raden är högst två rader, och skärmläsaren läser upp meningen när läget börjar.
- **Ritningen är fri när du kalibrerar, markerar, flyttar eller placerar:** den stora rutan överst på ritningen är borta. Vad du ska göra står i en kort mening i nederkanten, där Exportera annars står, med Avbryt och Klar bredvid (V1.17.10).
- **Visa mer och Visa mindre:** hjälptexterna i rutorna har ”Visa mer” i stället för ”Läs mer”, och sist i den visade texten står ”Visa mindre”, som fäller ihop den igen (V1.17.9).
- **Inställningen för täta objekt har fått ett tydligare namn:** ”Tätt placerade objekt krymper i ritningsvy” (Inställningar → Utseende och layout). Den gör samma sak som förut (V1.17.9).
- **Fotonas namn i galleriet följer med till exporten:** ett foto du tar med appens kamera sparas i mobilens bilder med objektets nummer i namnet (”261207_Objekt 3-2_Skolan.jpg”). Får objektet ett annat nummer sedan – när du raderar ett objekt eller numrerar i ritningsordning – går fotot ändå att hitta (V1.17.8):
  - **Excel-listan** har en kolumn ”Namn i galleriet” med varje fotos namn där – också medhjälparens foton i Samarbeta (med vems telefon de ligger i) och foton valda med Välj bild, när telefonen talar om deras namn.
  - **PDF och Word** får en egen fil, ”… fotonyckel.pdf”, bredvid rapporten när något fotos nummer i galleriet inte längre stämmer. Nyckeln står aldrig i själva rapporten.
  - Gäller foton tagna från och med den här versionen – äldre foton har inget sparat namn.

---

## V1.17.7 (2026-12-07)

- **Självtestet prövar skyddet för den automatiska säkerhetskopian:** varje gång kameran öppnas i självtestet (Android-appen) får kopian något att göra och ombeds starta. Den ska vänta tills kameran är stängd, och rapporten säger om den gjorde det alla gångerna.
- **Ny nivå Tung+ i självtestet:** som Tung, och sedan öppnas kameran 20 gånger till medan en kopia lika stor som uppdragets säkerhetskopia (runt 60 MB) skrivs samtidigt – förbi skyddet, med flit. Det var den kombinationen som stängde appen på ett platsbesök i december. Stänger telefonen appen under provet står det i Diagnosverktyget vilken gång det var, och testuppdraget tas bort vid nästa start. Inget foto tas och inget sparas.

---

## V1.17.6 (2026-12-07)

- **Självtestet jämförs med förra körningen igen:** kameraprovet räknades som att appen legat i bakgrunden (1,4 s på 50 gånger), och då hoppades jämförelsen över. Tiden hos kameran räknas inte längre som bakgrund.

---

## V1.17.5 (2026-12-07)

- **Självtestet öppnar och stänger telefonens kamera:** 50 gånger på Tung, 15 på Normal och 3 på Snabb (Android-appen). Det är när kameran öppnas som telefonen oftast har stängt appen, och det kunde testet inte pröva förut. Inget foto tas. Rapporten säger hur lång tid varje gång tog och appens och telefonens minne före, som mest och efter. Stänger telefonen appen under provet står det i Diagnosverktyget vilken gång det var.

---

## V1.17.4 (2026-12-06)

- **Självtestet mäter Android-delens minne:** nytt steg ”Minnesgräns för Android-delen” som säger vilken gräns telefonen gav appen och säger ifrån om den inte fick den större, och en rad överst om hur mycket av gränsen Android-delen använde som mest under testet (V1.17.4).
- **Ett besked över en hög ruta täcker inte längre rubriken:** når rutan (till exempel objektets) upp till uppdragets namn står beskedet ovanför rutans knappar i stället – till exempel ”Objekt 1a sparades automatiskt” när du byter plats med brickorna (V1.17.1).
- **Knappen ⋯ efter platserna (1a, 1b …):** öppnar menyn med Gör till eget objekt och Gör alla till egna objekt för platsen du har öppen. Att hålla på en plats fungerar som förut (V1.17.1).
- **Platsmenyn har knappar** som menyn för en flik, i stället för textrader (V1.17.1).
- **Klar är en knapp** när du väljer objekt i listan (V1.17.1).
- **Android-appen ber telefonen om mer minne:** appen räknas nu som stor app och får telefonens större minnesgräns för sin Android-del (512 MB i stället för 256 på en Samsung S22). Det ger marginal när foton, säkerhetskopior och exporter sparas. Diagnosverktyget visar vilken gräns som gäller (V1.17.4).
- **Samma avstånd i alla rutor:** några rutor (bland annat Checklista, Diagnos, Utseende och Samarbeta) hade lite tätare eller glesare mellan sina delar än de andra – nu är det lika överallt (V1.17.3).
- **Hjälptexter med ”Läs mer” står tätt igen:** länken gjorde sin rad dubbelt så hög, så två rader i samma stycke såg ut som två stycken och en enradig text hamnade långt under rubriken (V1.17.2).
- **Excel-listan har inte längre kolumnerna Läge X och Läge Y** – var på ritningen ett objekt sitter i procent sa inget till den som läser listan (V1.17.1).

## V1.17 (2026-12-06)

- **Välj objekt i hela fliken:** när du väljer flera objekt i listan visas flikens alla ritningar med en rubrik för varje, och Grupp, Kategori, Prioritering och Radera gäller alla valda (V1.16.1).
- **Ett objekt eller en checkpunkt vid skärmens högra kant går att hålla och flytta** (V1.16.1).
- **Ritningen blir skarp även medan vyn flyttas** under ett objekt du håller vid kanten (V1.16.1).
- **Layoutkontrollen i Diagnos säger vad den hittade med namnet på skärmen**, till exempel ”Mät” (#measbtn) (V1.16.1).
- **En PDF-export avbryts inte längre av ett felaktigt tal** i en del av ritningen – den delen lämnas bort och Diagnos säger vilken (V1.16.1).
- **Rättat: Numrering I ritningsordning** i exporten delade upp en brist på flera platser (1a, 1b) i egna nummer. Nu håller bristen ihop och får numret där dess första plats står (V1.16.1).
- **Objektlistan behåller zoomen:** är du inzoomad när du öppnar eller stänger listan zoomas ritningen inte längre ut – den står still och listan glider in från sidan (V1.16.1).
- **Gör en plats till eget objekt:** håll på en plats (1a, 1b …) i objektets ruta och välj Gör till eget objekt, eller Gör alla till egna objekt. Det nya objektet får numret direkt efter bristen, de andra platserna får nya bokstäver och objekten efter flyttas upp ett. Beskrivning, kategori, grupp, prioritering och foton följer med. Ångra finns i beskedet (V1.16.1).
- **Tangentbordet lägger sig inte längre över rutan:** en liten ruta med ett textfält (Ny anteckning, Spara mätning, Ändra snabbtext) visas först när tangentbordet är uppe, direkt ovanför det, i stället för att först hamna bakom tangentbordet och sedan flyttas. Kommer inget tangentbord visas rutan ändå efter en kort stund, och efter det väntar appen inte fler gånger. Rättat också: rutan för en ny anteckning kunde stängas direkt av samma tryck som öppnade den, och lämnade då en tom anteckning (V1.16.1).
- **Rättat: en ny anteckning försvann direkt i webbappen** och rutan sa att den inte fanns längre. Nu sparas anteckningen när du skrivit texten och tryckt Spara (V1.16.1).
- **Diagnos fångar alla fel som appen säger till om:** varje besked av typen ”Kunde inte spara …” skrivs nu också i Diagnos med vad som gick fel – tidigare stod 36 sådana fel bara på skärmen.
- **Bedömningen i Diagnos säger till när den automatiska säkerhetskopian har misslyckats** det senaste dygnet, och hur många gånger (Android-appen).
- **Självtestet provar mer:** att ett fel hamnar i Diagnos, att misslyckade automatiska kopior nämns i Bedömningen, att en ny anteckning inte sparas tom, hur tangentbordet sköts på telefonen, att zoomen behålls när objektlistan öppnas, val av objekt i hela fliken och att en plats kan göras till eget objekt.
- **Diagnos loggar mer:** en ritningsändring som inte kunde sparas, och när lagringen läser in en äldre version av ett uppdrag än den som visas (V1.16.1).
- **Tangentbordet öppnas inte direkt i Kalibrera skala och när du lägger till eller ändrar en kategori eller grupp:** det öppnas när du trycker i fältet. Spara mätning, Anteckning och Ändra snabbtext öppnar det som förut (V1.16.1).
- **Rutan glider upp över tangentbordet** i stället för att hoppa när tangentbordet öppnas, och ner igen när det stängs (V1.16.1).
- **Tangentbordet öppnas inte längre av sig självt när du skapar ett objekt:** trycket på ritningen kunde hamna i sökfältet under Samma brist som… när rutan öppnades under fingret, och då öppnades tangentbordet. Nu öppnas det bara när du själv trycker i ett fält (V1.16.1).
- **Samma brist som… visar högst tre brister och har ett sökfält under:** utan sökning visas de tre senaste bristerna. När du skriver i fältet visas de tre som bäst matchar numret eller beskrivningen, och när fältet töms visas de tre senaste igen (V1.16.1).
- **Appen stängs inte längre av den automatiska säkerhetskopian när kameran öppnas:** när appen gick i bakgrunden för kameran började den spara en kopia av uppdraget samtidigt som kameran behövde telefonens minne, och då stängde telefonen appen. Nu väntar kopian tills kameran, bildväljaren eller ett annat jobb är klart (V1.16.1).
- **Automatisk säkerhetskopia av stora uppdrag fungerar igen:** ett uppdrag med många PDF-ritningar (en kopia på ca 60 MB) gick inte att spara – "Failed to allocate…". Kopian skrivs nu i delar (V1.16.1).
- **Tillbaka till samma ritning:** när du går ut ur ett uppdrag och öppnar det igen kommer du till fliken och ritningen du var på senast. Stängs Android-appen medan du är i ett uppdrag – av dig eller av telefonen – öppnas uppdraget igen på samma ritning nästa gång appen startar (V1.16.1).
- **Diagnosverktyget sparar det senaste dygnet:** händelser, fel, sessioner, frysningar, exporter, inläsningar och automatiska kopior sparas för hela det senaste dygnet (och minst lika många som förut), i stället för bara de senaste 150 händelserna, som kunde vara en halvtimme. Varje händelse och varje fel står på en egen rad med sin tid, även när samma sak händer flera gånger i rad – bara efter 20 gånger i rad inom en minut räknas resten (×n), så att något som går fel i en loop inte tränger undan resten av dygnet (V1.16.1).
- **Exportera diagnosrapport:** ny knapp i Diagnosverktyget som ger hela dygnet som en textfil – spara den på telefonen eller dela den, precis som en export. Kopiera diagnos är kvar och ger som förut de senaste 150 händelserna, lagom att klistra in (V1.16.1).
- **Ingen tom Förhandsvisning** när en säkerhetskopia eller diagnosrapport är klar att spara (V1.16.1).
- **Förslagen när du skriver en beskrivning kommer bara från uppdraget du är i** (och dess snabbtexter) – inte längre från beskrivningar i dina andra uppdrag (V1.16.1).
- **Raden Markerade områden i Ritningsinställningar visar läget:** Inget markerat, Ritningshuvud markerat, Byggnad markerad eller Ritningshuvud och byggnad markerade – förut stod det "Ritningshuvud och byggnad" också när inget var markerat (V1.16.1).
- **Ett besked som "Objekt 1 sparat" försvinner när nästa ruta öppnas** i stället för att ligga kvar över uppdragets namn. Ett besked med Ångra står kvar (V1.16.1).
- **Texterna kring Markerade områden och Kopiera markeringarna i obestämd form:** Markera byggnad, Ändra ritningshuvud, Ritningshuvud kopierat och så vidare (V1.16.1).
- **Kortare texter i obestämd form i hela appen:** knappar, rubriker, besked och lägesrader, till exempel "Lås app", "Uppdrag raderat", "Export på engelska" och "Läser fil…". Felbesked och instruktioner i hela meningar är som förut (V1.16.1).
- **Samma brist på flera platser har tydligare texter:** länken heter "+ Samma som objekt 1 (1b)" och texten under säger vad som är gemensamt för 1a, 1b och så vidare. I Excel heter kolumnen "Samma brist" (V1.16.1).
- **Brickorna 1a, 1b går att trycka på:** de är större och öppnar den platsen. Det du ändrat sparas först (V1.16.1).
- **Avstängda knappar är grå** med mörkgrå text i stället för halvgenomskinliga, så de går att läsa i solljus (V1.16.1).
- **En flik med en ritning har egen rubrik** i Välj ritningar och Kopiera markeringar (V1.16.1).
- **Kopiera markeringarna utan något markerat** förklarar det och har en knapp tillbaka till Markerade områden (V1.16.1).
- **Diagnosverktyget säger när kamerans foto kom tillbaka** efter att telefonen stängt appen, i stället för att alltid säga att fotot gick förlorat (V1.16.1).

## V1.16 (2026-12-03)

- **Kopiera ritningshuvud och byggnad till andra ritningar:** under Ritningsinställningar → Markerade områden finns Kopiera till andra ritningar…. Välj vad (ritningshuvudet, byggnaden eller båda) och vilka ritningar – i samma flik eller i andra flikar – i en lista som exportens Välj ritningar, där småbilderna visar var rutorna hamnar. Rutorna läggs på exakt samma ställe på papperet. En ritning med annat pappersformat, eller som redan har ett eget av det som kopieras, kan inte väljas och behåller sitt eget. Ångra finns direkt efteråt (V1.15.11).
- **Förstoringsglaset skarpt och alltid mer inzoomat:** glaset förstorar nu alltid 2,5 gånger det du ser på skärmen, vid alla zoomnivåer, pappersformat och skalor – förut stannade det vid en fast gräns, så att det inzoomat visade mindre än ritningen. På en PDF-ritning ritas det som syns i glaset ur själva PDF:en, så linjer och text är skarpa i stället för pixliga (V1.15.10).
- **Händelseloggen med tydliga namn:** i Diagnosverktyget står det nu vad du tryckt på och vilka rutor som öppnats med sina namn i appen – "Kopiera diagnos" i Diagnosverktyget, Rita Vägg – i stället för kodens namn (#errcopy, errlog). Fortfarande aldrig något ur uppdragen: en knapp med en ritnings, kategoris eller ett objekts eget namn står som sin sort, till exempel "en ritning" (V1.15.10).
- **Rensa i Diagnosverktyget tar också bort gamla avslut:** Android sparar själv hur appen avslutades och listan går inte att tömma, så efter Rensa visas och bedöms bara avslut som hänt efter rensningen – ett gammalt "stängd för minnesbrist" står inte kvar (V1.15.10).
- **Samma brist på flera ställen:** en brist som finns på flera ställen blir ett objekt med flera ställen – 3a, 3b, 3c – i stället för flera objekt med samma text. Öppna objektet och tryck **+ Samma brist på ett ställe till**, och tryck sedan där nästa ställe är (även på en annan ritning). Eller välj **Samma brist som…** när du skapar ett nytt objekt. Beskrivning, kategori, grupp och prioritering är samma på alla ställen; varje ställe har en egen plats och högst 2 foton. Tas ett ställe bort flyttar bokstäverna efter ner (c blir b). I exporten är bristen en rad, med en lägesbild och fotona för varje ställe och bildtexten 3a, 3b under fotona. I Excel är den en rad med kolumnen Ställen (V1.15.9).
- **Fotona står i en egen tabell i Word:** för objekt med fler än ett foto står fotona i en tabell i fotocellen, så att de håller sig på plats och i rad (V1.15.9).
- **Bakåtknappen avbryter Placera checkpunkt** i stället för att lämna uppdraget (V1.15.9).
- **"Läs in" i stället för "Ladda upp"** på startsidan och i Ny flik – ritningen läses bara in i telefonen, inget skickas någonstans.
- **Välj ritningar i Exportera bockar inte i ritningar som inget gjorts på.** De kommer ändå inte med i exporten; nu syns det på bocken också. Så fort något läggs på ritningen kommer den med.
- **Verktygens tips försvinner när verktyget stängs** eller en ruta öppnas, så de inte ligger kvar över rubriken (t.ex. "Tryck/dra för att placera nästa").
- **"Snabbtexter saknas"** i stället för "0 snabbtexter" i Uppdragsinställningar och Inställningar.
- **Tomma listor säger vad som saknas:** "Kategorier saknas", "Snabbtexter saknas" och "Logga saknas" i stället för "Inga än" och "Ingen logga uppladdad". Sammanfattningen säger "Inga kategorier" i stället för "0 kategorier" (V1.15.2).
- **"Välj logga"** i stället för "Ladda upp logga" – loggan stannar i telefonen (V1.15.2).
- **Bluebeam behåller fet text och textfärg:** rutan med uppdragsinformation och symbolförteckning förblir fet när den flyttas, och en vit siffra visas som vit under Font color. Samma sak för mätningarnas och anteckningarnas text (V1.15.8).
- **Numren går att ändra i Bluebeam:** med Redigerbart i PDF är varje objekts nummer en rund textruta. Dubbelklicka och skriv ett nytt nummer; textstorleken anpassas så att det får plats. Numret går fortfarande att flytta, och linjen till platsen följer med. (Tabellen och Word-filen ändras inte av det.) (V1.15.7)
- **Välj sidor** säger "ingen skala hittad" när ingen skala står på sidan, i stället för den längre texten (V1.15.6).
- **Tomma listor säger "Tom"** uppe till höger i stället för "0 egna" eller "0 snabbtexter", som Checklistan (V1.15.5).
- **Snabbtexter går att ändra:** varje snabbtext har ⋯ med Ändra och Radera, som kategorierna. En snabbtext för alla uppdrag som ändras i ett uppdrag ändras bara där (V1.15.4).
- **Välj ritningar i två kolumner** – listan i Exportera blir ungefär 60 % kortare. En ritning utan underlag visas som en streckad tom ruta i stället för en vit (V1.15.4).
- **Kortare sammanfattning** av kategorier, grupper och snabbtexter: på en rad, "5 kategorier · 2 grupper · 3 snabbtexter" (V1.15.4).
- **Reglage i stället för små kryssrutor** för allt som är på eller av – i Inställningar, Exportera, Ritningsinställningar, Välj ritningar och Välj sidor. Lättare att se och träffa. Checklistans bockar är kvar (V1.15.3).
- **Numren syns bättre:** på ljusa färger, också standardgruppernas orange och grå, är siffran nu svart i stället för vit, i appen och i exporten. På mörka färger är den vit som förut (V1.15.3).
- **Märket "Alla"** under uppdragets Snabbtexter är lika stort som i Kategorier och Grupper (V1.15.3).
- **Ritningsinställningar:** "Ta med i exporten" är grå och inte ibockad för en ritning som inget gjorts på, precis som i Välj ritningar (V1.15.2).

## V1.15 (2026-12-02)

- **Kategorier, grupper och snabbtexter på ett ställe i Uppdragsinställningar**, precis som i Inställningar. Raden leder till en sida med Kategorier, Grupper och Snabbtexter (V1.14.15).
- **Snabbtexter per uppdrag.** De fungerar som kategorierna: snabbtexterna för alla uppdrag finns med och är märkta Alla. Tar du bort en av dem i ett uppdrag försvinner den bara där. Snabbtexter du lägger till i ett uppdrag, eller sparar med ★ i objektets ruta, gäller bara det uppdraget. Snabbtexter för alla uppdrag läggs till under Inställningar → Kategorier, grupper och snabbtexter. De följer med i säkerhetskopian och till en medhjälpare, som ser dem men inte kan ändra dem (V1.14.15).
- **Startsidan visar om uppdraget är exporterat.** Kortet får en grön rad "✓ Exporterad 2 dec 13:40" när en PDF, Word- eller Excelfil har sparats eller delats. Ändrar du något efter det står det i stället "Ändrad efter exporten 2 dec" i orange. En fil som stängs utan att sparas räknas inte som exporterad (V1.14.14).
- **Varje grupp väljer färg på sina nummer** på översiktsritningarna i exporten: Kategorins färg (som förut) eller Gruppens färg. Valet finns när du ändrar eller lägger till en grupp, med ett exempel på hur numren blir. Med Gruppens färg visar ritningens förklaring inga kategorifärger, eftersom de inte skulle stämma (V1.14.14).
- **Välj ritningar i Exportera.** Har uppdraget fler än en ritning visas de i exportrutan som sidorna i Välj sidor: en liten bild av varje, en ruta att bocka i, och Alla och Ingen överst. Flikar med flera ritningar står som rubriker. Det är samma val som Ta med i exporten i Ritningsinställningar, så det du väljer på ena stället syns på det andra. En ritning som inget gjorts på ännu säger att den kommer med så fort något läggs till (V1.14.13).
- **Skala finns i Ritningsinställningar,** inte bara under Mät. Raden visar vilken skala ritningen har, och därifrån kan du välja skala eller kalibrera. Efteråt kommer du tillbaka till Ritningsinställningar (V1.14.13).
- **Det du håller på med försvinner inte när telefonen stänger appen.** Android kan stänga appen när den ligger i bakgrunden, till exempel medan kameran är öppen. Nästa gång du öppnar appen står rutan kvar som du lämnade den:
  - ett nytt objekt, med platsen, beskrivningen, valen och fotona
  - ett befintligt objekt du höll på att ändra, med ändringarna – objektet självt ändras först när du sparar
  - en ny checkpunkt, med texten och platsen

  Det gäller när du skrivit något, lagt till eller tagit bort ett foto, eller öppnat kameran eller bildväljaren. Med PIN-kod sparas det krypterat. I Android-appen kommer också fotot du höll på att ta med, om telefonen lämnar tillbaka det. Självtestet prövar det (V1.14.4, V1.14.5).
- **Snabbtexterna ligger i Inställningar,** under Kategorier, grupper och snabbtexter, eftersom de gäller alla uppdrag. De finns inte längre i Uppdragsinställningar (V1.14.6).
- **Samarbeta: ägarens inställningar gäller alltid.** I medhjälparens telefon syns de men går inte att ändra: kategorier och grupper (färger, namn, förvald grupp), uppdragsinformationen och ritningarnas inställningar som skala och symbolstorlek. Det står i varje sådan ruta att ägaren bestämmer. Medhjälparen väljer som vanligt bland ägarens kategorier och grupper på sina objekt (V1.14.11).
- **Samarbeta: medhjälparen exporterar inte.** I stället för Exportera har medhjälparen knappen Skicka fil, med antalet osända ändringar. Filen går till ägaren, som exporterar (V1.14.12).
- **Nya namn på fotona som sparas i mobilen:** datum, objekt och uppdrag, till exempel "261202_Objekt 1_Skolan". Har objektet flera foton får de sin plats efter objektet: "261202_Objekt 1-1_Skolan", "261202_Objekt 1-2_Skolan". Ett foto som läggs till senare fortsätter numreringen. Generella objekt heter "Generellt objekt" och godkända checkpunkter "Checkpunkt". Foton från en godkänd checkpunkt sparas nu också i mobilen (V1.14.10).
- **Lägesbilderna visar objekten i gruppens färg**, som på ritningen i appen. Förut var det kategorins färg (V1.14.8).
- **Samma ord på ritningarna och i texten:** "Uppdragsnummer:", "Kontrollant:" och "Datum:" båda ställena, och på engelska "Project number:", "Inspector:" och "Date:". Förut stod det "Upprättad av" (Prepared by) på ritningarna och "Platsbesök" (Site visit) framför datumet i texten. Gruppen Noteringar heter Notes på engelska, inte Remarks (V1.14.8, V1.14.9).
- **Fotona i exporten beskärs aldrig.** Har ett objekt flera foton står vart och ett helt i sin del av rutan. I Word är varje foto en egen bild som du kan förstora, flytta eller kopiera. Förut skars fotona till för att fylla sin del, och ibland sattes de ihop till en enda bild (V1.14.7).
- **Objektens nummer har en tunn svart kant** i stället för en vit, både på ritningen i appen och i exporten. Det gäller också punkten numret pekar på (V1.14.6).
- **Bilder med genomskinlig bakgrund blir inte längre svarta** i småbilderna, när foton görs mindre och när ett foto markeras eller vrids. De får vit bakgrund (V1.14.5).
- **"Läser in underlaget…"** står när en bild läses in som ritning. Förut stod det "Laddar upp", fast inget skickas från telefonen (V1.14.5).
- **Självtestet:** rutan längst ned täcker knapparna under den, förra stegets besked försvinner när nästa steg börjar, och CPU visas som andel av hela processorn – aldrig över 100 % (V1.14.5).
- **Det valda syns tydligare och på samma sätt överallt:** orange kant och orange text på en mjuk persika botten, brun i mörkt läge. Det gäller val som Objekt/Checkpunkt, prioriteten, flikarna och sorteringen. Grupperna behåller sin egen färg (V1.14.2).
- **Rutor med besked har färg efter vad de säger:**
  - grönt när något är bra, till exempel "Alla objekt har foto och beskrivning", "Inget saknas längre" och "PIN-kod är på"
  - persika när du behöver göra något
  - grått för vanlig information
  (V1.14.2, V1.14.3)
- **Ord under ikonerna** Ritning och Uppdrag i ritningsvyn (V1.14.2, V1.14.3).
- **Kortare hjälptexter:** Checklista, Grupper, Snabbtexter, Samarbeta och Diagnosverktyg börjar med en rad. Resten visas med Läs mer (V1.14.2).
- **Kategorier och grupper:** Ändra och Radera ligger bakom ⋯ på varje rad, och antalet objekt står i en rak kolumn mot högerkanten. Samma sak i Inställningar → Kategorier och grupper (V1.14.2).
- **De små "lägg till" är orange textlänkar:** + Lägg till bland flikarna, + Ritning, + Ny grupp och + Ny kategori. Tryckytan är lika stor som en knapps (V1.14.2).
- **Fälten har en kant som syns,** också i solljus (V1.14.2).
- **Egna mörka färger syns i mörkt läge:** en mörkblå kategori får en ljusare kant och prick där (V1.14.2).
- **Lite större minsta text:** de minsta texterna är ett steg större (13 och 14 punkter i stället för 12 och 13) (V1.14.2).
- **Nytt uppdrag tar inte längre namnet från PDF-filen.** Skriver du inget namn heter uppdraget "Platsbesök" och dagens datum (en utförandekontroll "Utförandekontroll" och datumet) (V1.14.2).
- **Självtestet filmar inte längre skärmen.** Valet Filma skärmen är borttaget, och Android-appen ber inte längre om lov att spela in skärmen (V1.14.2).
- **Fungerar med telefonens skärmläsare (TalkBack).** Varje bricka på ritningen läses upp med nummer, grupp, kategori, prioritet och om foto saknas, och checkpunkter med sin text. Dubbeltryck på en bricka öppnar den som ett vanligt tryck. När du lyfter ett objekt eller håller fram ett nytt säger telefonen vad som hänt, inte bara vibrerar. Webbversionen säger också att texten är svenska, så den läses upp med svenskt uttal (V1.14.1).
## V1.14 (2026-12-01)

- **Håll fingret på ritningen för att dra fram ett nytt objekt.** Håller du fingret stilla en kort stund på ett tomt ställe kommer ett nytt objekt fram under fingret, med förstoringsglaset ovanför. Dra det dit det ska och släpp, så öppnas rutan för foto och beskrivning med platsen redan rätt. Ett snabbt tryck fungerar som förut. Drar du fingret direkt flyttas ritningen, och med två fingrar zoomar du som vanligt. Samma sak gäller när du placerar en checkpunkt från checklistan. Självtestet har ett nytt steg som prövar detta på telefonen (V1.13.6).
- **Nya checkpunkter syns tydligare på ritningen.** En checkpunkt som ännu inte är åtgärdad var vit med en tunn streckad kant och smälte in i ritningen. Nu är den ljust turkos med mörk streckad kant och mörk bock. Avbockade är fortfarande gröna, så de två går inte att blanda ihop (V1.13.5).
- **Diagnosen larmar inte längre i onödan om numreringen.** Godkända checkpunkter och generella objekt har inget nummer, och fick diagnosen att säga att numreringen hade luckor eller dubbletter. De godkända checkpunkterna räknades också som objekt utan plats (V1.13.4).
- **Telefonen på sidan med tangentbordet uppe:** ritningens knappar, raden med ritningar och raden med Exportera stack ut ur skärmen bakom rutan man skrev i. I ett så lågt fönster läggs de undan tills tangentbordet går ner (V1.13.4).
- **Ett nytt objekt eller en ny checkpunkt sparas alltid där du tryckte**, också om något annat hann hända medan rutan stod öppen. Förut kunde Spara då säga "Kunde inte spara: Cannot read properties of null" (V1.13.3).
- **Skarpa linjer när du zoomar in på en PDF-ritning.** Förut visade appen en bild av PDF-sidan, och inzoomad blev linjer och text suddiga. Nu ritas det du ser om ur själva PDF:en när du släpper fingrarna, lika skarpt som i en PDF-läsare. Medan fingrarna rör sig flyttas ritningen som förut, så zoomen är lika mjuk (V1.13.1).
- **Du kan zooma in mycket längre på PDF-ritningar:** 40 gånger hela ritningen i stället för 14. En bild som underlag (JPEG, PNG) har inte mer i sig än sina bildpunkter och zoomar som förut (V1.13.1).
- **Självtestet kan filma skärmen** i Android-appen: kryssa i Filma skärmen innan du väljer nivå. Android frågar först, och sedan filmas bara stegen där något syns. Filmen hamnar i Filmer/PlanPin, och rapporten säger vid vilken tid i filmen varje steg finns. Tiderna i en filmad körning jämförs inte med andra. Byter du till en annan app medan ett steg filmas pausas filmen, så att den andra appen inte kommer med (V1.13.3, V1.14).
- **Självtestet** har ett nytt steg, Skarp ritning vid inzoomning, som säger hur lång tid telefonen tar på sig och mäter att linjerna verkligen blir skarpare än förut (V1.13.1, V1.13.2).

## V1.13 (2026-11-30)

- **Rubriken står i rutan med uppdragsinformationen igen**, överst, och rutan finns alltid på översiktsritningarna. Inställningen under Exportera heter nu **Symbolförteckning** och styr bara om förteckningen står i rutan – rubriken och uppdragsinformationen står alltid med (V1.12.15).
- **Rutan är aldrig bredare än sitt innehåll.** Symbolförteckningens kolumner ligger intill varandra i stället för att spridas ut, och ritningens eget ritningshuvud syns bredvid rutan när det finns plats. I ett markerat ritningshuvud lägger sig rutan i dess vänstra kant (V1.12.15).
- **Färre nästan tomma sidor.** En tabell fortsätter under den förra när rubriken och första raden ryms. En grupp som har en egen översiktsritning börjar som förut på en ny sida efter ritningen, och en rad delas fortfarande aldrig (V1.12.15).
- **Högst 10 foton per objekt.** Raden "Högst 10 foton per objekt" står alltid under kameraknapparna, alltid likadan. När objektet har tio blir knapparna gråa. Väljer du fler bilder än det finns plats för kommer de första med, och appen säger hur många som inte gjorde det (V1.12.9).
- **Objekt från före gränsen behåller sina foton.** Ett objekt som redan har fler än tio behåller alla, men får inga fler. Exporten tar med de tio första, och färdigrutan säger vilka objekt det gäller (V1.12.9).
- **Alla foton syns i exporten, också vid fem eller fler.** Förut sattes fem eller fler ihop till en bild med de tre första och ett plustal. Nu får raden plats för alla: två foton per rad i fotorutan, lika stora som när objektet har fyra. Tio foton blir ungefär 11 cm hög rad, så två sådana objekt ryms på en sida (V1.12.9).
- **En objektrad delas aldrig mellan två sidor.** Ryms den inte börjar den på nästa sida, i PDF och i Word (V1.12.9).
- **Samarbeta:** skickar en medhjälpare med en äldre app ett objekt med fler än tio foton, kommer de tio första med och sammanfattningen säger det (V1.12.9).
- **Självtestet** har ett nytt steg, Högst 10 foton och höga rader (V1.12.9).
- **Välj bild i Android-appen öppnar telefonens egen bildväljare, som inte låter dig markera fler bilder än det finns plats för** – tio för ett tomt objekt, tre om det redan har sju, och en enda när en plats är kvar. Det gäller Android 13 och nyare, och äldre telefoner som fått Googles nya bildväljare; på andra tar appen de första och säger hur många som inte kom med. Går väljaren inte att använda öppnas filväljaren som förut. I webbappen är Välj bild som förut (V1.12.11).
- **Självtestet** provar Välj bild i Android-appen: att telefonen tillfrågas om rätt antal, och om telefonens Android själv håller gränsen (V1.12.11).
- **Åtgärdad/godkänd checkpunkt.** När du trycker på en checkpunkt finns knappen **Åtgärdad/godkänd**. Tryck på den om det du skulle titta på var bra eller blev åtgärdat. Du kan skriva en beskrivning och ta foton, men kategori, prioritet och grupp behövs inte. Checkpunkten bockas av och står kvar på ritningen som en grön bock, utan nummer. Är den inte godkänd fyller du i den som ett vanligt objekt, precis som förut (V1.12.12).
- **De godkända checkpunkterna kommer med i exporten** i en egen tabell sist, "Åtgärdade/godkända checkpunkter", med kolumnerna Godkänd (en grön bock), Beskrivning och Foto. Checkpunktens text står i kursiv stil och det du skrev under i vanlig stil. I Excel ligger de på ett eget blad. Att bocka av en checkpunkt i Checklista betyder samma sak (V1.12.12, V1.12.14).
- **Ett objekt som kom från en checkpunkt säger det i exporten:** beskrivningen börjar med "Checkpunkt: …" och checkpunktens text i kursiv stil (V1.12.12, V1.12.14).
- **Raderar du ett objekt som kom från en checkpunkt** blir checkpunkten öppen igen (V1.12.12).
- **Självtestets steg Välj sidor och Byt underlag föll på en liten skärm.** Rutan ritar bara småbilderna för de sidor som syns, och testet rullade inte fram den sista. Nu rullas varje sida fram, som du gör. Appen själv var det inget fel på (V1.12.8).
- **Gör ritningsfiler kunde ta 13 sekunder i självtestet.** Testets bild packades på webbläsarens eget sätt, som ibland väntar länge på telefonen. Nu packas den som appens egna bilder, och steget säger vad tiden går till (V1.12.8).
- **Listan Exporterna i testet visar alla testets exporter.** Förut bara de tio senaste, så den första stora PDF-exporten föll bort (V1.12.8).
- **Objektlistans tid i självtestet mäts först när ritningen står färdig**, så att den inte räknas ihop med ritningens egen tid (V1.12.8).
- **Kortare filnamn vid långa uppdragsnamn.** Exporterna, säkerhetskopian, Samarbeta-filen och fotona i mobilens bilder tar med högst 80 tecken av uppdragets namn, så att filen går att spara och skicka också från telefoner och e-postprogram med kort gräns (V1.13).

## V1.12.7 (2026-11-30)

- **Fler steg i självtestet**, det som saknades i V1.12.6:
  - *Välj sidor och Byt underlag* – rutan Välj sidor trycks i som du gör (två filer, alla sidor, namn, skala, Ny flik med ritningar), och sedan byts underlaget på en ritning med ett objekt på: objektet ska ligga kvar.
  - *Logga i exporten* – prövas i steget Utförandekontroll. Har du en egen logga används den och rörs inte, annars görs en provlogga som tas bort igen.
  - *Ångra efter numrering* – steget Numrering i ritningsordning gör nu en riktig export som numrerar om i appen, och kontrollerar att Ångra ger tillbaka numren.
  - *Foton till mobilens bilder* (Android-appen) – ett foto skrivs dit appen lägger dina foton och tas bort igen.
- **Visa varje ritning mäter rätt.** Varje byte mäts för sig och väntar tills ritningen står målad. Förut kom nästa byte ovanpå det föregåendes arbete, och det första bytet ändrade ingenting. Raden säger nu också hur lång tid det tar att bygga vyn, när ritningen är målad klart och hur många ritningar appen håller uppackade.
- **Tydligare rapport:**
  - Tider som självtestet inte går igenom säger "mäts inte av självtestet" i stället för "inga mätningar ännu".
  - Jämförelsen med förra körningen säger till när testuppdraget är uppbyggt på ett annat sätt, i stället för att jämföra steg som inte är samma arbete.
  - Raden om minnet förklarar att gränsen per app gäller Android-delen, inte ritningar, foton och export.
- PIN-låset med låst lagring prövas fortfarande inte av självtestet: det skulle kryptera om dina riktiga uppdrag mitt i ett test. Krypteringen prövas för sig som förut.

## V1.12.6 (2026-11-30)

- **Självtestet prövar appen som du använder den.** Testuppdraget läses nu in ur flera filer på en gång – PDF:er med flera sidor och en bild – och ligger i flikar med flera ritningar, i stället för en PDF där varje sida var sin flik. Allt efteråt går genom flikarna: byte av flik och av ritning i fliken, exporterna (som nämner varje ritning med sin flik), säkerhetskopian och Samarbeta (där flikarna ska finnas kvar efter inläsning).
- **Nya steg i självtestet:**
  - *Objektlistan* – hur fort telefonen visar listan för ritningen och för Alla (300 objekt i Tung), att sökningen hittar rätt och att ett objekt öppnas.
  - *Förhandsvisning i Exportera* – att varje liten bild av översiktsritningarna blir klar.
  - *Utförandekontroll* – ett litet uppdrag med objektstyp och bedömda kontrollpunkter, exporterat som PDF, Word och Excel.
  - Bilden som ritning kalibreras med en känd längd, och testet kontrollerar att både den och PDF-ritningarna mäter rätt.
- Tung har nu 9 ritningar i 3 flikar (förut 8), Normal 5 och Snabb 3, så tiderna går inte att jämföra rakt av med äldre körningar.
- **Snabbare byte mellan ritningar.** På en långsammare telefon tog det dubbelt så lång tid att visa en ritning som i V1.10 – en mindre kopia av ritningen gjordes om vid varje byte och stoppade appen en stund. Nu görs den vid sidan av, medan ritningen redan syns (V1.12.5).
- **Bilder säger hur de får skala.** När du läser in en bild (till exempel en PNG) står det nu under bilden i Välj sidor att den inte har några egna mått och kalibreras efteråt med en känd längd under Mät → Skala (V1.12.4).
- **Tips om kategorier för alla uppdrag.** Har du inga kategorier står det i objektets ruta att kategorier du alltid vill ha läggs till i Inställningar → Kategorier och grupper (V1.12.4).
- **Spara mätning har en diskett.** Knappen för att spara en mätning hade ett bokmärke som symbol. Nu är den en diskett, som spara i Word, Excel och andra program (V1.12.3).
- **Ett nytt objekt ärver ingenting från det förra.** Förut fick nästa objekt samma prioritet och kategori som det du nyss sparade (i Utförandekontroll också samma objektstyp), och det syntes först i protokollet om du glömt ändra. Nu börjar varje nytt objekt utan prioritet, kategori och objektstyp – du väljer dem för varje objekt. Gruppen fungerar som förut: den följer Förvald grupp (V1.12.2).
- Efter en opartisk kodgranskning (V1.12.1):
  - Byter du namn på en kategori eller grupp för alla uppdrag till ett namn som ett uppdrag redan har en egen med, blir de två en i det uppdraget – förut fick uppdraget två med samma namn.
  - När PIN-koden slås på tas också en avbruten, okrypterad automatisk kopia i appens egen dolda mapp bort.
  - Väljer du många stora PDF:er på en gång öppnas de som får plats tillsammans (300 MB); resten lämnas utanför och appen säger vilka.
  - Går en av flera valda filer inte att läsa in står det vilken fil det var.

---

## V1.12 (2026-11-29)

- **Kategorier och grupper för alla uppdrag.** Under Inställningar finns nu Kategorier och grupper. Det du lägger till där finns i alla uppdrag – i nya från början och i dem du redan har. Från början står Brister och Noteringar där, inga kategorier. Byter du namn eller färg följer alla uppdrag med. Tar du bort en försvinner den ur uppdragen där inget objekt har den; där objekt har den blir den kvar som uppdragets egen. Kategorier och grupper du skapar inne i ett uppdrag gäller bara det uppdraget, som förut, och i uppdragets lista är de gemensamma märkta "Alla". Tar du bort en gemensam inne i ett uppdrag försvinner den bara där, och den kommer inte tillbaka. Nya uppdrag tar inte längre över kategorierna från det senaste uppdraget (V1.11.12).
- **Bara ritningar du har gjort något på kommer med i exporten.** Förut kom alla ritningar med, också de du aldrig rört. Nu kommer en ritning med i PDF, Word och Excel bara när den har objekt (också ett generellt) eller något ritat med ett verktyg – vägg, dörr, fönster, symbol, anteckning, brandcellsgräns, område eller sparad mätning. Exportrutan säger vilka ritningar som inte kommer med och varför, och Ritningsinställningar säger det under Ta med i exporten. Så fort något läggs till på en ritning kommer den med. Finns det inget alls att exportera går knapparna inte att trycka på (V1.11.11).
- **"Läs in fil" på startsidan.** Knappen hette Läs in säkerhetskopia, men den läser också in uppdrag och ändringar från Samarbeta. Nu heter den Läs in fil, och e-posten från Säkerhetskopia och Samarbeta, felmeddelandena och inställningarna säger samma namn. Under Inställningar → Säkerhetskopia och när appens lagring har tömts heter knappen fortfarande Läs in säkerhetskopia, eftersom det är det den används till där (V1.11.10).
- Självtestets stapel flyttar sig jämnt genom alla steg – fem steg saknades i dess lista, bland dem Exportera på engelska, och stapeln stod still under dem (V1.11.9).
- **Numrering i ritningsordning, valt i exporten.** Numren går som förut i den ordning objekten skapas. I Exportera finns nu valet Numrering: "Som i appen" eller "I ritningsordning". Med I ritningsordning numreras objekten om när exporten görs – flik för flik och ritning för ritning i ordningen under Underlag, objekten på varje ritning i samma inbördes ordning som innan, ritningar som inte är med i exporten sist och generella objekt orörda. Numren ändras i appen också, så att appen och filen säger samma sak, och Ångra ställer tillbaka. Rutan säger hur många objekt som får nytt nummer. En medhjälpare i Samarbeta får inget val – numreringen sköts av ägaren (V1.11.9).
- **Flera filer på en gång.** När du väljer underlag – till ett nytt uppdrag, en ny flik eller en ny ritning i en flik – kan du nu välja flera filer samtidigt, PDF:er och bilder blandat. Alla sidor visas tillsammans, varje fil under sitt namn och med hur många sidor den har, och första sidan i varje fil är vald från början. Ritningarna läggs in i filernas ordning med sina namn och, för PDF-sidorna, sin skala. En PDF som inte går att öppna sägs och lämnas utanför; högst 30 filer åt gången. Byt underlag tar som förut en fil (V1.11.8).
- **En ensam ritning ser likadan ut.** En PDF med en sida, en bild, och Byt underlag visar nu sidan på samma sätt – med bilden, namnet och (för en PDF) skalan som står på den, förvald och möjlig att ändra (V1.11.8).
- **Skala för varje sida direkt när en PDF läses in.** När du väljer sidor ur en PDF har varje vald sida en rad med Skala, förvald till skalan som står på ritningen (till exempel "SKALA 1:100"), och under den sidans pappersformat, till exempel "A1 · 841 × 594 mm · på ritningen står 1:100". Står ingen skala på sidan är Ingen skala förvalt. Skalan går att ändra, och Till alla ger den till alla valda sidor. Ritningarna får skalan direkt, räknad på sin egen sidas papper – innan behövde varje ritning få sin skala för sig under Ritningsinställningar (V1.11.7).
- **Ännu jämnare zoom och förflyttning.** Medan fingrarna ligger på ritningen målas den inte längre om vid varje steg: den bild som redan är målad flyttas och sträcks som den är, och ritningen målas om skarpt när fingrarna släpper. Inzoomad blir den därför lite suddig tills du släpper. Kommer en del av ritningen in i bild som inte fanns med (när du zoomar ut eller drar förbi kanten), eller zoomar du in mer än 2,5 gånger, målas den om direkt, så att det aldrig blir hål. Självtestet visar hur många gånger ritningen målades om under zoomningen och jämför med det gamla sättet (V1.11.6).
- **Automatiska kopior som telefonen inte lät appen ta bort.** På den sämre testtelefonen svarade Android "An unknown error occurred" både när en kopia skulle tas bort och när den skulle tömmas – filen var inte längre appens egen. Kopian skrevs först som en tillfällig fil i Documents och döptes sedan om, och på den telefonen kunde en stor fil tappa sin ägare just då. Nu döps ingenting om i Documents: kopian skrivs först i appens egen dolda mapp och kopieras sedan på plats i ett svep. Står en sådan fast fil redan på platsen läggs kopian bredvid med " 2" i namnet, och den fasta glöms inte utan provas igen vid nästa kopia (V1.11.5).
- Mappen heter nu som telefonen visar den: Documents/PlanPin (i Mina filer: Intern lagring → Documents → PlanPin) i stället för "Dokument/PlanPin", i inställningarna, i meddelandena när något sparats och i integritetstexten (V1.11.5).

---

## V1.11.4 (2026-11-29)

- **En automatisk kopia som telefonen inte släpper töms i stället.** På den sämre testtelefonen gick Självtestets provkopia (2 MB) ändå inte att ta bort. Nu provas borttagningen i drygt 7 sekunder i stället för 3, och går det ändå inte töms filen, så att inga uppgifter ur uppdraget ligger kvar i den – den står kvar i appens lista och tas bort vid nästa automatiska kopiering. Självtestet säger nu vad telefonen svarade och om filen kunde tömmas, så att orsaken syns (V1.11.4).

---

## V1.11.3 (2026-11-29)

- **Jämnare zoom på långsammare telefoner.** I V1.11 målades hela ritningen om vid varje steg när den zoomades, med skugga och från hela bilden – på den sämre testtelefonen blev det 17 bilder i sekunden med ett tungt uppdrag (118 i V1.10). Nu målas den enklare medan fingrarna rör sig: utan skuggan runt pappret, och från en kopia i halv storlek när ritningen ändå visas mindre än halva sin storlek. När fingrarna släpper målas den som förut. Självtestet visar hur lång tid målningen tar på telefonen, nu och på V1.11:s sätt (V1.11.3).
- **Automatiska kopior som telefonen håller kvar en stund glöms inte.** En nyss skriven fil i Dokument kan hållas av telefonen ett ögonblick, och då gick den inte att ta bort. Förut provade appen en gång och glömde sedan kopian fast den fanns kvar – när koden slogs på kunde det vara en okrypterad kopia. Nu provas borttagningen igen några gånger; en kopia som ändå står kvar tas bort vid nästa automatiska kopiering, och Radera all data säger till om en kopia inte gick att ta bort. Självtestets steg Automatisk säkerhetskopia, som föll på den sämre telefonen, klarar det nu (V1.11.2).
- Android-bygget på GitHub använder en nyare version av steget som lämnar ifrån sig appen, så att varningen om Node.js 20 försvinner. Inget ändras i appen (V1.11.1).
- **Bilder med orimliga mått avvisas på alla vägar in.** En bild som är så lång och smal att nästan ingenting blir kvar när appen förminskar den (till exempel 100 000 × 3 bildpunkter) togs förut emot – som ritning blev den 4000 × 0 bildpunkter, som logga 1200 × 1. Nu står det "Bilden har för udda mått" när den väljs som ritning, vid Byt underlag, som foto eller som logga. Gränsen går vid att den långa sidan är mer än 500 gånger den korta; en smal men rimlig bild, och en som bara är liten, tas emot som förut (V1.11.1).
- Säkerhetskopior och filer från Samarbeta: en ritningsbild som bara är en remsa läses inte in, och mått som filen påstår för en ritning men som ingen ritning kan ha (noll, negativa eller orimligt stora) tros inte längre (V1.11.1).

---

## V1.11 (2026-11-28)

- **Radera eller redigera en flik eller ritning genom att hålla inne på den.** Håll fingret på en flik i raden av flikar, eller på en ritning i raden under, så kommer en ruta med Redigera och Radera. En flik med flera ritningar raderas med alla sina ritningar – frågan säger hur många ritningar och objekt det gäller – och Ångra ställer allt tillbaka. Samma ruta öppnas med ⋯ på varje rad under Ritningsinställningar → Underlag, där ordningen ändras (V1.10.32).
- **Flera sidor ur en PDF: en flik eller egna flikar.** När fler än en sida är vald kommer ett val vid knapparna: "Egna flikar" (som förut) eller "Ny flik med ritningar", där alla sidorna blir ritningar i en ny flik som du namnger direkt. Valet går över hela bredden med halva var (V1.10.33).
- En ritning som inte gick att läsa in hela vägen (en sida som inte gick att spara, fullt minne) eller ett uppdrag som sedan inte gick att spara lämnade de redan inlästa sidorna kvar i lagringen utan att synas någonstans, och uppdraget kunde ligga kvar i listan fast det inte var sparat. Nu tas de bort, och rutan står kvar att försöka igen. Samma sak när självtestet avbröts mitt i sin PDF-inläsning (V1.10.31).
- **Välj sidor ur en PDF genom att se dem.** En PDF med flera sidor visar nu sidorna som bilder att bläddra bland. Bocka i de sidor du vill ha (eller tryck på bilden), och skriv ett namn under sidan om du vill – då heter ritningen så direkt. Alla och Ingen finns överst, och knappen säger hur många ritningar det blir. Förut valdes sidan på sitt nummer utan att synas, och ritningarna hette Ritning 1, 2, 3. Gäller nytt uppdrag, Ny flik, + Ritning i en flik och Byt underlag (där väljs en sida). Självtestet mäter hur lång tid en sidas bild tar på telefonen (V1.10.31).
- Ett tryck på ritningen i symbolverktyget, Mät eller ritverktygen innan något var valt gjorde ingenting och sa ingenting. Nu står det vad som ska väljas först, till exempel "Välj först en symbol eller ett område i listan" (V1.10.30).
- Förhandsvisningen av en Word- eller Excel-fil där en del saknades eller var avklippt visade en tom sida som om den vore filen. Nu står det att filen inte gick att visa här (V1.10.29).
- **Säkerhetsgranskning av låset (V1.10.29).** Med kod på gäller nu också: den krypterade automatiska kopian heter "Autokopia" med fyra tecken i stället för uppdragets namn; filer som delats till en annan app ligger inte kvar i appens tillfälliga mapp (de tas bort vid nästa delning, när appen låses och när den startas); det du sökt efter finns inte kvar i minnet när appen låses; inbjudningslänken med Samarbetas kod sparas inte längre som den är; och Androids lista över senaste appar visar ingen bild av appen (Android 13 och nyare). Under Automatisk säkerhetskopia står nu rakt ut att en PIN-kod med siffror går att pröva sig fram till för den som kopierar filerna, och att ett lösenord skyddar på riktigt.
- **Android-appen: okrypterade automatiska kopior tas bort när koden slås på.** Förut låg den automatiska säkerhetskopian som gjorts före koden kvar oläst men läsbar i Dokument/PlanPin/Autokopior tills uppdraget ändrades nästa gång – fast appen sa att allt var krypterat. Nu tas de kopiorna bort direkt när koden slås på, och varje uppdrag får en ny, krypterad. Byts koden görs kopiorna om med den nya (V1.10.29).
- **Självtestet har ett nytt steg, "Fotonas platsuppgifter".** Ett foto med kamerans egna uppgifter (där platsen kan stå) körs genom alla sätt telefonen gör foton mindre på – i Android-appen också Android-delens eget – och steget säger ifrån om något av dem släpper igenom uppgifterna (V1.10.29).
- Objektlistan som drogs med ett finger och fick ett andra finger på skärmen kunde bli hängande halvvägs. Nu går den tillbaka till sitt läge, som rutorna (V1.10.29).
- Självtestets rapport visade "NaN kB" för appens minne på en telefon som inte gav den uppgiften. Nu utelämnas den (V1.10.29).
- **Fullt minne lämnar inga bilder efter sig.** Tog telefonens minne slut mitt i en inläsning – en fil från Samarbeta eller en säkerhetskopia – låg de bilder som redan hunnit sparas kvar i minnet utan att höra till något uppdrag, och tog plats just när det var som trängst. Nu tas de bort igen när inläsningen avbryts, och uppdraget står som det var före (V1.10.29).
- Samarbeta: fick medhjälparen en fil där ett objekt låg i en grupp som filen inte hade med, rättade appen till objektet – och räknade sedan rättelsen som medhjälparens egen ändring. Objektet tog då aldrig mer emot ägarens version och skickades som förslag till ägaren. Nu räknas rättelsen inte som en ändring (V1.10.29).
- Samarbeta: ett förslag som ändrar ett objekts typ och kontrollpunkter visades med appens interna tecken ("door of-"). Nu står typens namn och hur punkterna är bedömda, till exempel "Dörr · 1 godk., 1 ej godk., 3 ej bedömda" (V1.10.29).
- Samarbeta: avståndet för möjliga dubbletter räknas nu på centimetern, som det visas. Förut kunde två objekt som stod som "0,5 m från varandra" falla utanför gränsen 0,5 m (V1.10.29).
- Gick det inte att spara när en ritning raderades stod det ändå "… är raderad" med Ångra. Nu står bara att det inte gick att spara (V1.10.29).
- En ruta som drogs ner med ett finger och fick ett andra finger på skärmen kunde bli hängande halvvägs, eller stängas när det första fingret släpptes. Nu går den tillbaka till sin plats (V1.10.29).
- **Ritningen följer med när telefonen vänds.** Förut låg ritningen kvar på samma ställe i pixlar när skärmen vändes eller fönstret ändrade bredd, så den kunde hamna helt utanför skärmen. Nu står samma del av ritningen kvar i mitten, lika stor i förhållande till ytan som förut – en ritning som fyllde ytan gör det fortfarande, och har du zoomat in är du kvar på samma ställe (V1.10.23).
- Efter Rensa i Diagnosverktyg stod knappen Rensa kvar, fast allt var rensat – att loggen visades igen räknades som något att rensa. Nu försvinner knappen (V1.10.28).
- **+ Lägg till i flikraden.** I stället för "+ Ny flik" och en fråga om placering inne i rutan finns nu knappen + Lägg till sist i flikraden. Den öppnar en liten meny med två val: Flik/Plan/Byggnadsdel, eller Ritning (som läggs i den flik du står i). Rutan som öppnas frågar inte längre var ritningen ska ligga (V1.10.27).
- Självtestet i Android-appen har ett nytt steg, "Fil och länk som lämnas till appen": en fil läses på samma sätt som när den öppnas från filhanteraren eller med Dela, en främmande fil avvisas, och inbjudningslänken känns igen (V1.10.25).
- **"Alla" i objektlistan är ordnad efter flik och ritning.** Varje flik har en rubrik, under den en mindre rubrik för varje ritning i fliken, och under den ritningens objekt i nummerordning. Denna visar som förut den öppna ritningens objekt. Vid sökning visas bara rubrikerna som har träffar (V1.10.25).
- Säkerhetskopians lösenord följer samma regel som appens eget: minst 10 tecken (förut 8). Äldre kopior med kortare lösenord går att läsa in som vanligt (V1.10.24).
- När du går tillbaka från ett uppdrag vars kort låg utanför skärmen på startsidan rullas sidan till kortet, så ritningen krymper in i kortet i stället för mot en plats som inte syns (V1.10.24).
- Ett nytt objekt kunde få samma nummer som ett annat, eller ta ett annat objekts plats, om numret hann bli upptaget medan objektets ruta var öppen – till exempel när en radering ångrades eller uppdraget ändrades i ett annat fönster. Nu får det nya objektet nästa lediga nummer när det sparas, och inget annat objekt påverkas (V1.10.23).
- Ändrades ett uppdrag från ett annat fönster eller en annan flik medan en ruta var öppen, visade vyn under rutan det gamla (till exempel uppdragets gamla namn) tills något annat ritade om den. Nu ritas vyn om när rutan stängs (V1.10.23).
- Med en kryssruta i fokus i ett lågt fönster (till exempel webbappen i ett litet fönster på datorn) trodde appen att tangentbordet var uppe och gjorde knapparna längst ner i bladet lägre. Nu räknas bara fält man skriver i (V1.10.22).
- En packad fil (till exempel en zip från ett annat program) som skadats på ett sätt som uppackningen själv inte märkte kunde läsas in med fel innehåll. Nu kontrolleras storleken och kontrollsumman på allt som packas upp, och en sådan fil avvisas som skadad (V1.10.20).
- **Flera ritningar i samma flik.** En flik kan nu innehålla flera ritningar – till exempel Hus A med en ritning per våningsplan, eller Plan 1 med en ritning per del. Under fliken finns en rad där du byter mellan flikens ritningar, och + Ritning lägger till en till. Knappen i flikraden heter + Ny flik; när du lägger till väljer du Ny flik eller fliken du står i. Fliken och ritningarna har egna namn (Ritningsinställningar → Namn), och i exporten och listorna heter ritningen till exempel "Hus A – Plan 1". Numreringen går genom hela uppdraget som förut. I Ritningsordning flyttar du hela flikar, och flikens ritningar inom fliken (V1.10.20; V1.10.21: det heter flik överallt i appen, och rutan för en ny flik eller ritning byter rubrik, namnfält och knapp efter vad du väljer).
- **Ta med i exporten** i Ritningsinställningar: stäng av en ritning du bara vill titta på i appen. Den syns som vanligt (överstruken i raden eller fliken), men varken ritningen eller dess objekt kommer med i PDF, Word eller Excel. Exportera säger vilka ritningar som är avstängda (V1.10.20).
- **Export på engelska.** Under Exportera finns nu Språk i exporten: Svenska eller English. Med English blir appens egna texter i PDF, Word och Excel engelska – rubriker, kolumner, informationsrutan och symbolförteckningen på översiktsritningarna, markeringarnas namn i den redigerbara PDF:en, Excel-bladen, filnamnen och mejlet. Det du själv skriver (beskrivningar, namn, egna kategorier och grupper) kommer med som det är; grupperna Brister och Noteringar blir Deficiencies och Remarks. Utförandekontrollens kontrollpunkter enligt BFS 2024:7 står kvar på svenska. Valet sparas med uppdraget (V1.10.19).
- När flera objekt raderades på en gång med objektlistan öppen stod de raderade objektens markörer kvar på ritningen bakom listan, med de gamla numren, tills något annat ritade om ritningen. Nu visar ritningen direkt de objekt som är kvar, med sina nya nummer (V1.10.9).
- Ett uppdrag som raderades precis när appen höll på att spara det (till exempel direkt efter att det skapats eller ändrats) kunde finnas kvar i lagringen och dyka upp igen nästa gång appen startades. Nu skrivs ett raderat uppdrag aldrig tillbaka – bara om du trycker Ångra.
- Två generella objekt som kommit till i exakt samma ögonblick (till exempel inlästa från en fil) kunde byta plats med varandra i listan varje gång objekten numrerades om. Nu står de kvar i samma ordning.
- Med tangentbord: Tab kunde lämna en ruta som inte hade några knappar (till exempel Flera objekt utan valda objekt) och hamna på sidan bakom. Nu stannar Tab alltid i den ruta som är öppen.
- Förhandsvisningen i exportrutan visade ingen bild för en ritning som saknade objekt och symboler, fast exporten gör en översiktsritning även för den. Nu visar förhandsvisningen samma ritningar som exporten.
- Webbversionen: med appen öppen i två flikar blev Radera all data aldrig klar i den flik där det gjordes förrän den andra fliken stängdes. Nu släpper den andra fliken lagringen direkt och börjar om tom.
- Säkerhet, webbversionen med två flikar: om PIN-koden slogs på i den ena fliken och den andra hann spara två gånger i snabb följd innan den hört det, kunde den andra sparningen hamna okrypterad i lagringen (eller krypterad efter att PIN stängts av, och då oläsbar). Nu nekas varje sådan sparning.
- En fil (säkerhetskopia eller delat uppdrag) som angav ett pappersformat med ett namn som inte finns kunde i sällsynta fall få namnet godkänt. Nu godtas bara A0–A4.
- **Översiktsritningarnas rubrik står nu alltid nere i mitten av sidan** (till exempel "Översiktsritning – Brister – Plan 1"), i PDF, i ritningarnas bilder och i förhandsvisningen. Förut stod den i rutan med uppdragsuppgifter och symbolförteckning, och försvann helt när rutan var avstängd. Rutan läggs aldrig över rubriken.
- **En bild som ritning frågas inte längre efter pappersformat.** Frågan är borta när ritningen läggs in, under Ritningsinställningar, under Skala och när symbolverktyget öppnas. Symbolerna ritas som på ett A3 och görs större med Symbolstorlek (×1–×3). Skalan på en bild sätts genom att kalibrera med en känd längd. För en PDF läses pappersformatet från filen som förut, och skalan väljs i listan 1:50–1:1000. En bild som redan fått ett pappersformat eller en skala 1:n i en tidigare version behåller dem.
- Exportera: texten som beskriver PDF:en ("Allt på ritningarna kan redigeras i till exempel Bluebeam") och upplysningen om kontrollpunkter stod kvar oförändrade när Redigerbart i PDF eller Objekttyper och kontrollpunkter bockades ur. Nu följer texten valet direkt.
- PDF: en mycket lång beskrivning som kortas med … och slutar mitt i ett långt ord utan mellanslag (till exempel en länk) fick en egen rad med bara tecknet …. Nu står … direkt efter texten.
- En ritad sak som sparats med fel form (till exempel efter ett avbrutet sparande) kunde göra att hela ritningen inte gick att öppna. Nu hoppas en sådan sak över när uppdraget läses, och Diagnosverktyget säger hur många det gällde.
- PDF-exporten kunde stå still i upp till en minut om en beskrivning innehöll ett enda mycket långt ord utan mellanslag (till exempel en inklistrad länk på flera tusen tecken). Nu går det på under en sekund.
- Ett tryck på till exempel Uppdragsinställningar i samma ögonblick som uppdraget stängdes kunde ge ett fel i felloggen. Nu händer ingenting i det läget.
- Med tangentbord: Tab stannar nu också i den stora förhandsvisningen, i Markera på foto och i QR-kameran, i stället för att gå till rutan bakom.

- I ett lågt fönster (till exempel med tangentbordet uppe) klämdes ett meddelande ihop till en smal remsa bredvid verktygsraden. Nu står det på en rad ovanför verktygen (V1.10.8).

- Ett sparat uppdrag med skadade uppgifter (ett namn eller en uppgift som inte är text) visas inte längre med tekniska platshållare på startsidan (V1.10.8).

- En skadad eller för stor fil i en säkerhetskopia eller ett delat uppdrag avvisas nu med appens egna ord ("Filen är skadad" / "Filen är för stor") i stället för ett engelskt felmeddelande (V1.10.7).

- Kategorins etikett och numren i listorna går nu att läsa i både ljust och mörkt läge, vilken färg kategorin eller gruppen än har (texten är färgen blandad mot textfärgen; ramen har kvar färgen). Med tangentbord stannar Tab i den ruta eller fråga som är öppen, och två fält har fått namn för skärmläsare (V1.10.6).

- Självtestet provar nu tre saker till på telefonen själv: att ritningens yta är målad hela tiden medan ritningen zoomas, att den automatiska säkerhetskopian går att skriva (Android-appen), och att webbappen svarar från sin sparade kopia, inte kan skicka något och håller nätet stängt (V1.10.6).

**Excel (V1.10.2)**
- Bladet med objekten heter nu "Objekt" (förut "Brister", fast det innehåller alla grupper).

**Symboler (V1.10.4)**
- **Excel-bladet Symboler** har nu samma rader och namn som Symbolförteckningen på översiktsritningarna: de vägledande markeringarna räknas ihop till förteckningens fyra rader, oavsett åt vilket håll de pekar.
- **Ritningen visades i bitar medan man zoomade (V1.10.5).** På telefonen kunde delar av ritningen bli svarta eller ligga kvar i fel storlek medan två fingrar zoomade. Själva ritningen målas nu på en yta som är lika stor som skärmen, i stället för som en mycket stor bild som telefonen håller i bitar.
- **Zooma ut med fingrarna långt isär (V1.10.5).** Om ett av fingrarna började vid skärmens högerkant eller på en av knapparna i vänsterkanten räknades det inte, och ritningen gled åt sidan i stället för att zoomas. Nu går ett sådant finger med i zoomningen så snart det rör sig – medan en tumme som bara vilar vid kanten (handen som håller telefonen) inte påverkar något.
- **Ritningen hoppade när ett tredje finger rörde skärmen (V1.10.5).** Zoomen mättes mellan "de två första fingrarna", så när ett av tre fingrar lyftes kunde ritningen plötsligt zooma in eller ut. Nu mäts den alltid mellan samma två fingrar.
- **En och samma hjälptext (V1.10.5)** för allt som sätts ut punkt för punkt – väggar, dörrar, fönster, brandcellsgränser, områden, mätningar, skyltar med hänvisningslinje och anteckningar: när första punkten är satt säger appen "Tryck/dra för att placera nästa".

**Övrigt (V1.10.4)**
- Byggloggen för Android-appen visar nu exakt vilka versioner av byggdelarna som användes.

**Fel som testerna av ritverktygen hittade (V1.10.3)**
- **Spara mätning.** Flera tryck på Spara i samma ögonblick sparade samma mätning flera gånger. Nu sparas den en gång.
- **Anteckning utan text.** En anteckning vars text raderades blev kvar som en tom ruta. Nu tas den bort (Ångra ger den tillbaka), och tomma anteckningar läses inte in från en säkerhetskopia.
- **Två saker med samma interna märke.** När mycket skapades på en gång (en stor säkerhetskopia som läses in) kunde två markeringar i sällsynta fall få samma interna märke, så att de valdes eller raderades tillsammans. Märkena är nu alltid olika.
- **Ångra efter en avbruten anteckning.** En ny anteckning som avbröts eller lämnades tom lämnade kvar ett steg i Ångra, så att första trycket på Ångra inte gjorde något.

**Fel som spam- och intrångstesterna hittade (V1.10.2)**
- **Radera ritning och sedan Ångra.** Om Radera-knappen i frågan fick två tryck i samma ögonblick och man sedan tryckte Ångra kom ritningen tillbaka utan sitt underlag. Ja-knappen i alla frågor gäller nu bara en gång.
- **Dubbeltryck på Lägg till** gav två grupper, kategorier eller checkpunkter med samma namn. Nu blir det en.
- **Ritningsordning.** Snabba tryck på pilarna kunde i ett ovanligt läge ge en tom plats i listan över ritningar, så att uppdraget inte gick att öppna.
- **Underlag från en PDF med inbyggda program, länkar, formulär eller bifogade filer.** Sådant kördes aldrig i appen, men delar av det låg kvar i den exporterade PDF:en och i säkerhetskopian, vilket kan få ett e-postfilter att stoppa protokollet. Nu följer bara själva ritningen (och markeringar från t.ex. Bluebeam) med.
- **För stora bilder** (över 260 megapixel) avvisas nu på samma sätt som logga och som foto som de redan gjorde som underlag – med besked, innan telefonen försöker läsa bilden.
- Tre lägen där appen loggade ett oväntat fel när man lämnade en ritning precis när något sparades eller ritades om.

**Småfel som de nya testerna hittade (V1.10.1)**
- **Område som ruta utan yta.** En ruta som drogs rakt åt sidan, utan höjd, sparades som ett område som inte syntes på ritningen men räknades i symbolförteckningen. Nu behöver rutan både bredd och höjd.
- **Säkerhetskopia som ändrats utanför appen.** Ett objekt med en plats utanför ritningen läses nu in som ett objekt utan plats, och objekt med samma eller ogiltigt nummer numreras om. En vanlig säkerhetskopia från appen påverkas inte.
- **Snabbtexter** kan inte längre förekomma två gånger i listan.
- **Sparade mätningar:** ett långt namn som kapades vid ett mellanslag slutade med mellanslaget.

---
- Redigerbar PDF: en skylts hänvisningslinje pekade inte riktigt mot skyltens mitt när den låg som egen markering – den gick till den punkt på skyltens kant som låg närmast pricken. Nu är det samma linje som på skärmen och i den vanliga PDF:en.
- Redigerbar PDF: en ritad dörrs stämpel tog tre gånger så stor plats som dörren åt varje håll (och kunde sticka ut utanför sidan), så ett tryck bredvid dörren i Bluebeam valde dörren. Nu tar stämpeln bara den plats öppningen och dörrbladets svep ritas på.
- Redigerbar PDF: två lika långa väggbitar eller brandcellsgränser från samma svep fick samma namn i filen. Nu har varje markering på en sida sitt eget.
- Fotoredigeraren stängd med Tillbaka (eller Esc) släpper nu fotots arbetsbilder direkt, precis som Avbryt – det sparar minne på telefonen med stora foton.
- Layoutkontrollen kunde anteckna ”innehållet är bredare än sin ruta” om objektlistan medan den drogs med fingret mellan halv och hel storlek. Nu väntar den tills listan står still.
- Svepet in från skärmens högra kant som öppnade objektlistan är borttaget. Listan öppnas med sin knapp. (Att dra i den öppna listan – till hel skärm, halv eller stängd – fungerar som förut.)
- Ett objekt som stod alldeles vid skärmens högra kant gick inte att trycka på, och ritningen gick inte att dra med ett finger som sattes ner där. Nu fungerar högra kanten som resten av ritningen. (En tumme som vilar där räknas fortfarande inte som ett zoomande finger.)
- Det runda handtaget för att vrida en avlång skylt (vägledande markering) eller en dörrs brandklass gick att ta i lite bredvid där det ritas – mer ju längre in man zoomat. Nu sitter greppet precis på handtaget.
- Diagnosverktyget: raderna om telefonen och Android-appen kunde visa ”undefined” eller ”NaN” när en uppgift saknades. Nu utelämnas det som saknas.
- Diagnosverktyget: en skadad anteckning i någon av appens egna loggar (till exempel från en äldre version) kunde göra att diagnosen inte gick att öppna eller kopiera. Nu hoppas en sådan anteckning över. Samma sak gäller självtestets jämförelse med förra körningen och tiderna under Vardagen.
- Efter att ritningarnas ordning ändrats (Ritningsordning) kunde generella objekt stå i en annan inbördes ordning i listan nästa gång appen startades. Nu får de sin ordning direkt när ritningarna flyttas.
- Diagnosverktyget: en tid som aldrig mättes kunde skrivas upp som 0 ms under Vardagen.

## V1.10 (2026-11-26)

**"+ Objekt" i objektslistan och generella objekt (V1.9.16–V1.9.17)**
- **"+ Objekt" i objektslistan.** Ett objekt kan läggas till utan att trycka på ritningen, även när ritningen har ett underlag. Knappen står i listans rubrik, där krysset stod förut. Listan stängs som tidigare med ett svep, ett tryck på ritningen eller telefonens bakåtknapp. På en ritning utan underlag heter knappen nu också "+ Objekt" (förut "+ Nytt objekt").
- **Följer numreringen eller Generellt.** I objektets ruta väljer du om det ska följa numreringen (det får nästa nummer och kan placeras på ritningen i efterhand) eller vara generellt.
- **Ett generellt objekt** har inget nummer och ingen markering på ritningen. Det står överst i objektslistan och överst i tabellen i PDF, Word och Excel, med "Generellt" i kolumnen för nummer.
- **Valet går att ändra efteråt.** Ett numrerat objekt som görs generellt förlorar sin markering på ritningen, och objekten efter får nya nummer. Ett generellt som görs numrerat får sista numret och kan sedan placeras.
- Generella objekt räknas inte som "saknar plats", och följer med i säkerhetskopian och i Samarbeta. Gör medhjälparen ett av ägarens objekt generellt blir det ett förslag hos ägaren.

**Samarbeta: möjliga dubbletter (V1.9.14)**
- När ägaren läser in medhjälparens fil letar appen efter sådant som båda kan ha lagt in: objekt nära ägarens objekt och symboler nära ägarens symboler av samma sort (inom 1 m, inställbart 0,1–10 m under Uppdragsinställningar → Samarbeta), och brandcellsgränser och områden som överlappar ägarens.
- De visas i granskningen med ritningsbiten, och du bestämmer själv vad som ska vara kvar. Appen tar aldrig bort något på egen hand.

**Anteckningar i Bluebeam (V1.9.15)**
- En anteckning med hänvisningspil exporteras som en textruta och en pil i samma grupp, så de flyttas tillsammans i Bluebeam. Texten är svart även efter att anteckningen flyttats (förut blev den blå), och pilen pekar dit den ska.

**Informationsrutan i det markerade ritningshuvudet (V1.9.18)**
- När ritningshuvudet är markerat under Ritningsinställningar görs informationsrutan (uppgifterna och symbolförteckningen) så liten som krävs för att rymmas helt i det du markerat, med fler spalter när bredden räcker. Förut krympte den som mest till 65 % och kunde sedan sticka ut över ramen.

**Android-appen (V1.9.13)**
- Knappen Ladda ner för Android hämtar appen från repot med dess nya namn, PlanPin.

**Självtestet**
- Nya steg för Samarbeta (medhjälparens markeringar, checkpunkter och dubbletter) och för generella objekt.

---

## V1.9.12 (2026-11-24)

**Foton vars storlek står långt in i filen (V1.9.11)**
- Står fotots storlek inte i filens första 256 kB läser appen nu vidare tills den hittas, så att fotot kan göras mindre på det snabba sättet i stället för att läsas helt.
- **Prova med egna foton** säger nu varför när ett foto inte går att läsa (filens sort och felets text). Förut stod bara "gick inte att läsa". Ett foto utan storlek i början provas på appens vanliga sätt i stället för att räknas som oläsligt.

**Självtestet i webbversionen inne i Claude (V1.9.12)**
- Självtestet noterade "Tillståndet rättades: uppdraget finns inte" bland felen när testuppdraget togs bort, fast inget var fel. Testet lämnar nu uppdragets vy innan uppdraget tas bort.
- Självtestets ruta med förloppet visas direkt när testet startas. Förut dröjde den knappt en halv sekund.

---

## V1.9.10 (2026-11-24)

**Samarbeta: allt medhjälparen gör följer med (V1.9.10)**
- **Ritverktygen följer med till ägaren.** Väggar, dörrar, fönster, sudd, symboler, anteckningar, mätningar, brandcellsgränser och områden som medhjälparen ritar läggs in hos ägaren när filen läses in. Förut stannade de på medhjälparens telefon.
- **Checkpunkter också.** Medhjälparen kan nu skapa checkpunkter, och de följer med till ägaren. Har medhjälparen gjort checkpunkten till ett objekt kommer bara objektet.
- **Ägarens markeringar skyddas som ägarens objekt.** Flyttar, ändrar eller raderar medhjälparen något som ägaren ritat, eller en av ägarens checkpunkter, blir det ett förslag. Granskningen visar ritningsbiten före och efter, med Godkänn och Avvisa. Att bocka av en checkpunkt går in direkt.
- **Knappen Skicka räknar allt.** "Skicka 5 ändringar" räknar nu även markeringar och checkpunkter, och beskedet när en fil läses in säger hur många markeringar och checkpunkter som kom.
- **"Skicka allt mitt igen"** (hette "Skicka alla mina objekt igen") skickar även markeringar och checkpunkter på nytt.
- **Självtestet provar det.** Ett nytt steg gör en av varje markering och en checkpunkt som medhjälpare, skickar filen och läser in den som ägaren: allt ska komma fram, ändringen i ägarens markering ska bli ett förslag och avbockningen gå rakt in.
- **Delades uppdraget med en äldre version?** Läs in en ny fil från ägaren en gång, så följer även checkpunkterna och det medhjälparen ritat tidigare med. Medhjälparens sida under Samarbeta säger till så länge det behövs. Båda telefonerna behöver den nya versionen.

**Markeringar håller formen när de flyttas i Bluebeam (V1.9.9)**
- **Skrafferade ytor behåller skrafferingen.** Förut blev "Utrymningsväg med nödbelysning" enfärgad och "Ej inventerat" osynlig när ytan flyttades i Bluebeam. Ytorna bär nu skrafferingen på Bluebeams eget sätt.
- **Textrutor ser likadana ut efter en flytt.** Förut hamnade texterna i informationsrutan snett under sina symboler, mätningens och anteckningens text bröts på två rader och anteckningens kant blev svart. Textrutorna görs nu efter Bluebeams egna regler redan i exporten. Anteckningens och mätningens rutor är därför något rymligare än förut.
- **Anteckningen flyttas hel.** Pilen har nu spets, knä och fäste mitt på rutans sida, som Bluebeams egna pratbubblor – förut följde bara pilen med när man drog i anteckningen. Pilen har därför en kort rak bit närmast rutan.
- **Anteckningens pilhuvud** ritas som Bluebeams eget: gult med blå kontur. Förut var det helblått och bytte utseende vid en flytt.
- **Prickarna behåller sin storlek.** Mätningens punkter och prickarna på hänvisningslinjer (fönsterklass, skyltar, objektnummer) är nu egna cirklar i samma grupp som linjen. Förut blev de dubbelt så stora när linjen flyttades. De följer med när gruppen flyttas, men inte när man drar i en enskild punkt på linjen.
- **Brandcellsgränserna ser likadana ut överallt.** De långa strecken har nu raka ändar och prickarna är runda – så som Bluebeam ritar linjen när den flyttas. Det gäller på ritningen i appen, i översiktsbilderna, i PDF:en och i symbolförteckningen. Förut hade strecken rundade ändar och bytte utseende vid en flytt i Bluebeam.

**Uppdragstypen heter Platsbesök (V1.9.8)**
- "Inventering/platsbesök" heter nu **Platsbesök** överallt: i valet av uppdragstyp, på startsidan och i dess filter, i uppdragsrutan, i rapportens titel och i mejlets ämne. Knappen heter "Nytt platsbesök". Uppdrag du redan har byter namn av sig själva; inget annat ändras.

**Säkerhetskopior och Samarbeta-filer läses in fortare (V1.9.7)**
- Bilderna i en fil kontrollerades och sparades en i taget: 600 foton tog 23 sekunder på en äldre telefon. Nu läses upp till fyra bilder samtidigt. Kontrollen av varje bild är densamma som förut, och fotona hamnar i samma ordning.

**Självtestet (V1.9.7)**
- Jämförelsen mellan sätten att packa en bild räknas inte längre in i stegets tid, och webbläsarens eget sätt får högst 2 sekunder (det tog 13 sekunder per gång på en äldre telefon, och då såg steget långsamt ut fast appen inte var det).
- Raderna om säkerhetskopia och Samarbeta visar tiden per bild, uppdelad på att kontrollera och att spara.

---

## V1.9.6 (2026-11-24)

En snabb uppdatering. Installera som vanligt, allt ligger kvar.

**Snabbare inläsning av ritningar, foton och export på telefoner**
- Självtesten från två telefoner visade att en PDF-sida tog 2–9 sekunder att packa som bild när den lästes in tillsammans med andra, men 0,2 sekunder ensam. Orsaken: webbläsarens eget sätt att packa en bild väntar på en ledig stund – och sådana kommer inte medan appen visar hur långt den har kommit. Bilder packas nu i en egen tråd som inte väntar på något och inte stör skärmen. Det gäller ritningssidor, foton, miniatyrer, redigerade foton och bilderna i en export.
- Går tråden inte att använda på en telefon packas bilden ändå utan väntan (webbläsarens sätt får en kort stund, sedan packas bilden direkt). Filerna blir exakt desamma som förut.

**Självtestet säger mer**
- Rapporten börjar med telefonen: modell, Android-version, WebView-version, batterisparläge, batteri och laddare – så att två körningar går att jämföra.
- Packningen mäts sida för sida, och samma sida och samma foto packas på appens tre sätt mitt under arbetet, så att rapporten visar vilket som är snabbast just på den telefonen.
- Nytt: **Prova med egna foton**. Välj upp till 20 foton från telefonen; appen gör dem mindre på sina olika sätt och visar tiderna. Inget foto sparas och rapporten innehåller bara tider och storlekar.
- Kopiera diagnos visar hur bilderna har packats sedan appen startades.

---

## V1.9.5 (2026-11-23)

En snabb uppdatering. Installera som vanligt, allt ligger kvar.

**Nytt**
- **Gör en checkpunkt direkt på ritningen.** När du håller på ritningen för ett nytt objekt finns valet **Objekt | Checkpunkt** överst i rutan. Väljer du Checkpunkt skriver du bara vad du ska titta på (tangentbordet kommer när du trycker i fältet) och trycker **Spara checkpunkt** – den hamnar i checklistan och där du höll på ritningen. Ingen omväg via Uppdragsinställningar → Checklista.

**Fixat**
- **Tangentbordet täckte fältet du skrev i.** När tangentbordet kom upp i en ruta låg Spara och Avbryt kvar längst ner och täckte nedre delen av fältet och raden under det, så att fältet såg ihoptryckt ut. Nu flyttas rutan så att fältet och raden under står ovanför knapparna, och knapparna tar mindre plats medan tangentbordet är uppe. Det gäller alla rutor med textfält: objektets beskrivning, checkpunkten, Uppdragsinformation, checklistan, grupper, kategorier, snabbtexter, ritningens namn, Skala, Håll still, kodlåset, Samarbeta och nytt uppdrag.

---

## V1.9.2 (2026-11-23)

En snabb uppdatering efter självtest på två telefoner. Installera som vanligt, allt ligger kvar.

**Snabbare**
- **PDF-ritningar läses in mycket fortare.** Att packa varje sida tog 4–5 sekunder på båda telefonerna, fast telefonen knappt arbetade – bilden hämtades tillbaka från grafikkretsen först. Nu hålls sidan i processorns minne från början; samma sida packades då på under 0,2 sekunder i testet.
- **Foton görs mindre på det sätt som är snabbast på just din telefon.** Android-appen har två sätt. Den tar tid på båda med de foton du faktiskt tar och använder det snabbare, och prövar det andra igen då och då. Webbläsardelens sätt packar dessutom fotot ur processorns minne, som PDF-sidorna. Diagnosverktyg visar tiderna för båda.
- **Säkerhetskopior och Samarbeta-filer läses in fortare.** Varje foto lästes förut i full storlek bara för att kontrollera att det är en riktig bild. Nu läses det i en åttondels storlek, vilket säger samma sak. På den äldre telefonen var det nästan hela tiden för inläsningen.
- **Självtestet går fortare:** testfotona görs i processorns minne (de tog 7–10 sekunder styck).

**Ändrat**
- **Färgtema** heter sidan med appens färger igen (Inställningar → Utseende och layout), som raden till den.

**Fixat**
- **Ord som bröts mitt i.** På en smal telefon med stor text stod det "Proto-koll" och "Redigerbar-t" på exportknapparna och "Uppdragsinformatio-n" i Uppdragsinställningar. Nu hamnar en exportknapp som inte får plats på raden under, och Uppdragsinformation bryts som "Uppdrags-information" när det måste.

---

## V1.9 (2026-11-22)

Samlar ändringarna från V1.8.1–V1.8.46.

**Viktigt vid uppdatering**
- **Från V1.7 eller V1.8:** installera som vanligt, uppdragen ligger kvar. Säkerhetskopior gjorda i V1.7 och senare läses in som förut.
- **Android-appen ber om en ny behörighet, att vibrera.** Den ges vid installationen utan fråga. Appen har fortfarande ingen internetbehörighet.
- **Efter installationen:** kör gärna Självtest (Inställningar → Diagnosverktyg) en gång, så finns det något att jämföra med nästa gång.

**Nytt**
- **Område "Ej inventerat".** En ny typ bland Områden i symbolverktyget: delen av ritningen markeras bara med röda diagonala linjer – inget färgas mellan dem, så ritningen syns som den är. Den är inte en överstrykning som de andra områdena: linjerna är röda även där de korsar ritningens svarta linjer. Den ritas som de andra områdena (ruta eller punkt för punkt), finns i PDF:en (också redigerbar i Bluebeam) och får en egen rad i symbolförteckningen.
- **Sneda vägledande markeringar.** En ny vägledande markering med pilen 45° snett – uppåt eller neråt, åt höger eller vänster. Välj riktning med de fyra pilarna i kolumn 2, som för de andra. Pekar pilen åt vänster vänds hela skylten så att gubben springer mot pilen. Den finns genomlyst och efterlysande, med och utan rullstol, och står på samma rad i symbolförteckningen som de raka markeringarna.
- **Diagnosverktyget säger vad som sticker ut – och ser mycket mer.** Överst står nu en **Bedömning** i klartext: det som avviker på just den här telefonen (krascher, minnesbrist, avbrutna jobb, full lagring, långsam start, ryckig ritning, telefonens textstorlek, loggade fel) eller att inget gör det. Under den står det den bygger på, med flera nya delar:
  - *Telefonen och skärmen:* fönstrets storlek, kanterna telefonen håller för sig själv, hur stor telefonen gör appens text, skärmens takt – och i Android-appen modell, Android-version, WebView, batterisparläge och telefonens text- och visningsstorlek.
  - *Kontroll av det som är sparat:* att varje foto och ritning finns kvar i lagringen, att objekten ligger på sin ritning och att numreringen stämmer, och hur stora uppdragens poster är.
  - *Säkerhet:* att säkerhetspolicyn är på och andra adresser spärrade, hur kodlåset står, och i Android-appen att den saknar internetbehörighet, inte är byggd i felsökningsläge och inte kopieras till Androids moln. Skulle säkerhetspolicyn någon gång stoppa något står det där.
  - *Händelselogg:* de senaste 150 stegen i appen – vilka knappar, rutor och verktyg som använts, och tryck och drag på ritningen – så att det går att se vad som hände före ett fel. Aldrig texter, namn, foton eller var på ritningen. Den är på från början, stängs av med en kryssruta där, och töms med Rensa.
  - *Sessioner och frysningar:* när appen startades och hur den slutade (i bakgrunden som vanligt, eller mitt i användningen), och när den har stått still i 0,2 s eller mer.
  - *Layoutkontroll:* appen ser själv efter i varje vy att knapparna och texterna får plats, går att nå och inte ligger under varandra på just den här skärmen och textstorleken – och likadant för varje meddelande och fråga som visas – och säger vilken knapp eller ruta och hur många pixlar om något inte gör det. Aldrig vad som står i den.
  - Fel loggas med var i koden de uppstod, och starten visas i delar (i Android-appen också Androids egen del).
- **Självtestet provar mer.** Nu också fönster, suddgummi, väggar och brandcellsgränser i flera led, färgade områden av varje typ, dörr- och fönsterklasser och en skylt med hänvisningslinje; varje skylt ritas en gång; hur mjukt ritningen rör sig när den flyttas och zoomas; PDF både med och utan redigerbara markeringar; krypteringen (nyckeln ur en kod, fel kod och ändrad fil avvisas); hur fort telefonens lagring skriver och läser; Samarbeta från delning till mottagning; och i Android-appen dess egna delar. Varje körning jämförs med den förra, så ett steg som blivit långsammare syns.
- **Android-appen får vibrera.** Utan den behörigheten vibrerar Androids webbdel aldrig, så den korta vibrationen när en punkt sätts, ett objekt lyfts eller en QR-kod lästs har troligen inte fungerat i Android-appen. Behörigheten ges vid installationen (ingen fråga) och kommer med nästa version av Android-appen; Diagnosverktyget visar om telefonen har vibrator och om den står på tyst, då den inte vibrerar.
- **Syns om telefonen stänger appen medan kameran är öppen.** Kameran tar mycket minne, och en del telefoner stänger då appen i bakgrunden så att fotot går förlorat. Händer det står det nu i Diagnosverktyget, under Avslut och avbrutna jobb och i bedömningen.
- **Större dörr- och fönsterklasser, tydligare fönsterlinje.** Etiketterna för dörrars och fönsters brandtekniska klass är nu 2,25 mm höga på papperet (tidigare 1,5 mm), och fönsterklassens linje och prick är lika kraftiga som skyltarnas hänvisningslinje: 0,7 mm linje och 2 mm prick, fortfarande i klassens färg.
- **Förstoringsglaset när ett färgat områdes hörn dras.** Det kom inte fram när hörnen på ett område flyttades; nu gör det det, och ritningen flyttar sig själv vid kanten som för allt annat som dras.
- **Hänvisningslinje till skyltarna.** En skylt kan stå en bit bort från det den visar – till exempel utanför byggnaden där den inte är i vägen – med en svart linje, 0,7 mm tjock på papperet, från en prick (minst 2 mm, större när skyltarna görs större) vid saken in mot skyltens mitt. Slå på den med knappen (en skylt med linje och prick) i rutan bredvid kolumnen: första trycket sätter pricken (den fastställs som första punkten på en linje, när du lyfter fingret eller håller still), sedan drar du ut skylten dit den ska stå. Ett tryck utan att dra ut ger en vanlig skylt. En vald skylt får eller tappar linjen med samma knapp. Pricken och skylten flyttas var för sig (en vald skylts prick är markerad med en ring, som fönsterklassens), och drar du i linjen flyttas båda. Linjen finns på översiktsritningarna och i PDF:en (i den redigerbara hör den ihop med skylten). Dörr- och fönsterklasser och Anteckning har ingen, de har redan sina egna linjer.
- **Områden och två grupper i symbolverktyget.** När symbolverktyget öppnas står två knappar bredvid verktygslådan: **Symboler** (en skylt med en springande figur) med Anteckning och skyltarna, och **Områden** (en fylld L-form) med Område, Brandcellsgräns och dörr- och fönsterklasserna. Ett tryck på ritningen väljer bara det som hör till gruppen som visas, och verktyget minns gruppen till nästa gång. Ett område är en del av ritningen som färgas efter vad den är till för – **Utrymningsväg** (grön), **Nödbelysning** (ljusgul) eller **Utrymningsväg med nödbelysning** (grönt med ljusgula diagonala streck, en fjärdedel gult, ett streck var fjärde millimeter på papperet oavsett skala), färgerna ur Tabell 10-5. Det ritas antingen som en ruta som dras ut från första hörnet, eller punkt för punkt – då bara med raka sidor i 90 graders vinklar, och en sida lägger sig i linje med första punkten när den kommer nära den – och stängs när sista punkten sätts på den första (eller med Klar – ett område med minst tre punkter sparas också om du väljer något annat i kolumnen, byter ritsätt eller grupp eller lägger ifrån dig verktyget, medan en eller två punkter försvinner); välj sätt med rektangeln eller den oregelbundna formen i rutan bredvid. Färgen läggs på som en överstrykningspenna: svarta linjer och möbler under området är fortfarande svarta. Ett valt område kan flyttas, få sina hörn dragna fritt vart som helst (en ruta förblir en ruta), byta typ eller raderas. Områdena finns på alla översiktsritningar, under allt annat, och varje typ får en rad i symbolförteckningen – i PDF (även redigerbar), Word och förhandsvisningen.
- **Symbolverktyget har en verktygslåda som knapp.** Knappen som förut visade texten ISO visar nu en verktygslåda, ritad som linjalen och pennan bredvid.
- **Tydligare när en punkt sätts, och förstoringsglaset ovanför fingret.** När första punkten eller ett hörn sätts sprids tre ringar ut från punkten, som ringar på vatten, så stora att de syns runt tummen – även när telefonen inte vibrerar – och startpunkten är en hel orange prick med vit kant i stället för en blek ring. Förstoringsglaset hamnar ovanför fingret i första hand; nära överkanten ställer det sig bredvid fingret, och under det bara när det inte finns plats någon annanstans. I Mät står glaset bredvid krysset så att det inte skymmer det, och krysset syns också när du drar i en punkt i en sparad mätning.
- **Mät: ett kryss ut till kanterna när linjen dras.** Medan du drar mätlinjen går ett streckat kryss genom dess ände ut till kanterna – rakt över och upp och ner – så du ser var du står i linje med en dörr eller vägg och var du ska byta riktning för att mäta vinkelrätt. Förstoringsglaset är kvar, med samma kryss tvärs över glaset. Krysset ligger bakom verktygen.
- **Dörr- och fönsterklasserna har alltid samma höjd på papperet.** Etiketterna är lika höga oavsett ritningens skala (2,25 mm, se ovan), och texten i dem är större. Bredden följer fortfarande skalan – den längsta klassen är lika bred som en dörrkarm på 1 200 mm – men etiketten blir aldrig smalare än sin text, så den går alltid att läsa.
- **Linjer börjar med att du placerar första punkten.** När du ritar en vägg, brandcellsgräns, dörr, fönster, mätning, skalans linje, ett område eller textrutans pil börjar inte linjen direkt. Först flyttar fingret startpunkten dit du vill ha den, med förstoringsglaset. Lyft fingret eller håll det still så sitter punkten (en liten vibration när du håller). Sedan går linjen från punkten till fingret – i samma drag om du höll still, annars med nästa tryck var som helst. Håller du still mitt i en vägg, brandcellsgräns eller mätning blir det ett hörn där och du drar vidare. Hur länge du håller still ställer du in under Inställningar → Utseende och layout → Rörelse, på en rad med en liten ruta för sekunderna (3 sekunder från början). Ångra tar bort en placerad punkt.
- **Ritningen följer med när du drar mot kanten.** Ritar, mäter eller flyttar du något och kommer nära kanten av det som syns flyttar sig ritningen själv åt det hållet – fortare ju närmare kanten – så du kan fortsätta utan att släppa och flytta med två fingrar. Gäller allt du drar med ett finger på ritningen: ritverktygen, brandcellsgränser och symboler, Mät, skalan, områden, objekt och checkpunkter. Ritningen stannar när dess kant syns.
- **Dörr- och fönsterklassernas färg följer tiden.** Kanten och spetsarna har samma färg som en brandcellsgräns med samma tid (15 gul, 30 turkos, 60 röd och så vidare), texten är svart så den alltid går att läsa. Trådglas är grått. I symbolförteckningen och Excel är de svarta, en rad för dörrar och en för fönster, oavsett hur många klasser och färger som finns. I symbolkolumnen visar deras knappar, som Brandcellsgränsens, den valda tidens färg.
- **Brandteknisk klass för fönster.** Direkt under dörrklassen i symbolverktyget: en etikett med ifyllda spetsar och en kort hänvisningslinje med en punkt i änden, för fönster som är för smala för att etiketten ska få plats på dem. Välj brandklass (E, EI, EW eller Trådglas) och tid (15–360) i kolumn 2; med Trådglas försvinner tiden. Texten är lika stor som dörrklassens. Punkten läggs på fönstret och står kvar där. Dra i etiketten så vrids den runt punkten och står ändå alltid rak (den fäster rakt upp, ner och åt sidorna); dra i punkten för att flytta alltihop. Den ligger som dörrklasserna: över brandcellsgränserna och under symbolerna. I PDF:en är den en egen markering som heter som klassen, och i förteckningen och Excel en egen rad med etiketten XX-XX.
- **Brandteknisk klass för dörrar.** I symbolverktyget, direkt under Brandcellsgräns, finns en ny symbol: dörrens brandtekniska klass på en vit etikett med spetsiga ändar. Klassen sätts ihop av fyra listor i kolumn 2: brandklass (EI, E, EW, EI 15/EW eller de äldre A, B och F), tid (15–360), brandgastäthet (S₂₀₀, Sₐ eller ingen) och extra (C, M, CM eller ingen). Etiketten skrivs som du är van, till exempel EI 120-S₂₀₀CM, EI 60-C eller E 30. Den är lika bred som texten, och den längsta möjliga klassen ryms i en 1200 mm dörrkarm (på en ritning utan skala som om skalan vore 1:100). Den vrids med den runda knoppen som skyltarna, och texten vänds så att den alltid läses nerifrån eller från höger. Förstoringsglaset visas när du lägger ut eller flyttar den, med hela etiketten synlig så att spetsarna kan läggas mot dörrkarmen. Appen minns valen till nästa gång. Markerar du en utlagd dörrklass ändrar listorna bara den. I PDF:en är den en egen markering som heter som klassen, och i symbolförteckningen och Excel-bladet Symboler är alla dörrklasser en rad, med etiketten XX-XX.
- **Allt på ritningarna går att redigera i Bluebeam.** Med valet Redigerbart i PDF (förut Redigerbara symboler) blir allt du lagt på ritningen egna markeringar i PDF:en, på alla översiktsritningar: väggar och brandcellsgränser som polylinjer där varje hörn är en knutpunkt du kan dra i, dörrar och fönster, raderingar, mätningar med sin text, objektens nummer (flytta eller ta bort), skyltar och anteckningar. Rutan med uppgifter och symbolförteckning är en grupp som flyttas som en, och varje text i den är en textruta du kan skriva om. Sidan ser ut precis som förut tills du ändrar något. Översiktsritningarna som följer med Word-exporten är likadana. Med valet av ritas allt fast som förut.
- **Samarbeta: möjliga dubbletter.** Lägger ni båda en punkt på ungefär samma ställe blev det förut två objekt när filerna möttes. Nu jämför appen medhjälparens nya objekt med dem som redan finns när du läser in filen. Ligger två inom 1 m från varandra – eller nästan på samma ställe om ritningen saknar skala – visas de bredvid varandra i Förslag med text, grupp, kategori, prioritet och foton. Är de samma raderar du det ena (det går att ångra), annars trycker du Behåll båda. Paren har samma streckade ring på ritningen som förslagen, och knappen under ritningen säger hur många som väntar.
- **Sök bland uppdragen på startsidan.** Samma förstoringsglas som i objektlistan: tryck på det så glider sorteringen undan och sökfältet ner på dess plats. Du kan söka på uppdragets namn, nummer, datum, handläggare, typ eller ritningarnas namn. Raden under visar hur många som syns, och Rensa tömmer sökningen. Ett tryck till på förstoringsglaset stänger sökningen och tar tillbaka sorteringen.
- **ISO-symbolerna kan vridas.** Tryck på en utplacerad symbol och dra i den runda knoppen ovanför den: symbolen vrids runt sin mittpunkt dit du vill och stannar där du släpper – 10°, 20° eller vad du vill. Nära rak, 90°, 180° och 270° fastnar den lite grann, så de vanligaste lägena är lätta att träffa. Kopiera ger kopior som är vridna lika mycket. Vridningen följer med i PDF (där symbolen fortfarande går att flytta i Bluebeam), i översiktsritningarna och lägesbilderna i Word, och i säkerhetskopior.

**Fixat**
- **Ritverktygen stack upp under ritningsflikarna i ett brett men lågt fönster.** I ett fönster runt 650 × 560 px (en surfplattas halva skärm, en vikbar telefon) fick de stora knapparna inte plats på höjden, så översta verktyget (Vägg) hamnade under raden med ritningar. Nu används de mindre knapparna där. Hittat av appens egen layoutkontroll.
- **Diagnosen visade två inställningar fel.** "Täta objekt som prickar" och "Spara foton i mobilen" stod som av fast de var på (tills man stängt av och slagit på dem igen).
- **Starten i diagnosen räknade med tiden för PIN-koden.** Med kodlås ingick tiden det tog att skriva koden i "Start"; nu räknas bara appens egen tid, och upplåsningen har en egen rad.
- **Ett namn i ett enda långt ord – till exempel en ritnings filnamn – fick inte plats.** Fem ställen, alla hittade av appens egen layoutkontroll eller testerna som byggdes runt den:
  - Meddelandet längst ner ("… tillagd", "… är raderad") gick ut ur sin ruta och ut ur skärmen, och med **Ångra** kunde knappen hamna utanför skärmen så att det inte gick att ångra.
  - Frågan "Radera …?" för en ritning eller checkpunkt blev bredare än skärmen, så att **Radera** hamnade utanför.
  - I objektlistan med **Alla** gjorde ritningens namn listan bredare än sin plats, så att den gick att skjuta i sidled.
  - I objektrutan och **Skala** trycktes rubriken ihop till en bokstav per rad och rutan blev bredare än skärmen.
  - Rutan "Läser in …" när en säkerhetskopia läses in blev bredare än skärmen.

  Nu bryts namnet på flera rader, eller förkortas med … bredvid rubriken.
- **Frågan "Radera …?" på en liggande telefon med stor text.** Med telefonen på sidan, stor text och ett långt namn blev frågan högre än skärmen, med knapparna delvis utanför. Nu rullas frågans text, och knapparna står kvar längst ner i den.
- **Självtestets knappar bröts mitt i ordet.** På en smal telefon med stor text stod det "Snab-b" och "Norm-al" på knapparna under Självtest. Nu står orden hela, och den knapp som inte får plats bredvid de andra hamnar på raden under.
- **Ett meddelande kunde hamna ovanför skärmen.** Visades ett meddelande över en öppen ruta och fönstret sedan blev lägre – tangentbordet kom fram eller telefonen vreds – stod meddelandet kvar ovanför skärmens kant. Nu flyttar det med.
- **En kategori med ett långt ord stack ut ur objektlistan vid mycket stor text.** Med telefonens text på 150 % kunde ett långt ord i kategorins etikett gå ut under listans kant; nu bryts ordet. Hittat av appens egen layoutkontroll.
- **En lagring som inte gick att öppna lämnade inget spår.** Det loggas nu som ett fel och står i bedömningen.
- **Fel som citerade det de föll på.** Ett fel om en text som inte gick att läsa, eller om en fil, kunde ta med en bit av texten eller filens namn i felloggen. De loggas nu utan citatet och utan sökvägen.
- **Självtestets rapport räknade fel på ritningssidorna.** Med redigerbara markeringar räknades markeringarnas bilder som ritningssidor ("63 ritningssidor som original" för en ritning).
- **Dörrklassens första lista doldes på vissa skärmar.** På en skärm runt 600 px hög stack rutan med dörrklassens fyra listor upp under ritningsflikarna, så att Brandklass inte gick att trycka på. Nu går valen vidare i en andra kolumn när de inte får plats, med Gör om och Ångra tillsammans överst i den.
- **Förstoringsglaset kommer när du flyttar eller ändrar något.** Det kom inte när du flyttade en symbol på en inzoomad ritning, och inte när du drog i ett hörn på en brandcellsgräns eller vägg (polylinje) eller i en mätnings punkt. Nu kommer det för allt du ritar, flyttar eller ändrar med fingret, och det du flyttar ligger mitt i glaset. Drar du i ett hörn syns linjerna i glaset där de är nu, inte där de låg innan.
- **Ritverktygens rutor står på samma rader.** I alla verktyg med flera kolumner (symbolverktyget, och ritverktygen och Mät på en liggande telefon) står rutorna i kolumnerna bredvid nu i jämnhöjd med raderna i första kolumnen, och de öppnade rullistorna likaså. Symbolkolumnen stannar på hela rader när du rullar den. Kolumnernas underkanter ligger jämnt – symbolkolumnen är alltid ett helt antal rader hög, så ingen halv symbol skymtar längst ner. Kolumnerna är också smalare och ligger närmare skärmkanten (mindre luft runt och mellan rutorna, rutorna lika stora som förut), så de skymmer mindre av ritningen – i alla verktyg, stående och liggande och med verktygen till höger. Knapparna längst ner står mitt under kolumnen. Alla rutor är lika stora; på en liggande telefon var verktygens rutor förut något mindre än rutorna bredvid.
- **Bättre i Bluebeam när man flyttar saker.** Brandcellsgränserna har nu Bluebeams egen sorts linjestil, så prickarna blir kvar som prickar när Bluebeam ritar om en flyttad gräns (förut blev de små streck). Fönsterklassens hänvisningslinje är en egen linje med punkt i änden, grupperad med etiketten – punkten kan dras till fönstret som en knutpunkt. Informationsrutans textrutor är lika breda som rutan, så texten inte bryts på flera rader när rutan flyttas. Mätningarnas och anteckningarnas textrutor blev helt fyllda med kantens färg när de flyttades – nu behåller de sin vita eller gula botten. Mätningarnas linjer har prickar i ändarna även när Bluebeam ritar om dem.
- **Rullistorna stängs när du trycker bredvid dem.** Öppnade du en rullista (brandcellsgränsens Klass och Tid, dörr- och fönsterklassens listor) och tryckte på samma ruta igen, öppnades listan på nytt – den gick bara att stänga genom att välja det som redan var valt. Tryckte du på en annan ruta öppnades den listan i stället. Nu stänger ett tryck var som helst utanför listan bara listan, utan att något annat händer.
- **Allt på ritningen ligger i en fast ordning.** Underst väggar, dörrar och fönster, sedan brandcellsgränserna, sedan dörrarnas brandtekniska klasser, sedan symbolerna och överst anteckningarna – oavsett i vilken ordning du lade ut dem. Förut kunde en dörrklass som lades ut efter en symbol hamna över den. Ordningen är densamma på skärmen, i exportens bilder och i PDF:ens markeringar i Bluebeam. Medan du lägger ut eller flyttar något ligger det överst i förstoringsglaset.
- **Klass och Tid för brandcellsgränsen syns på en liggande telefon.** På en låg skärm var de två rutorna tomma (valet fungerade, men det syntes inte vad som var valt). Nu visar de klass och tid på alla skärmar. Ryms inte alla val i kolumnen fortsätter de i en kolumn till bredvid, som i de andra ritverktygen.
- **Startsidan visar inte längre "Skapa ditt första uppdrag" medan uppdragen läses in.** När appen startade, och efter att du skrivit in PIN-koden, kunde startsidan för ett ögonblick se tom ut innan uppdragen kom fram – längre på en långsam telefon eller om appen stängts mitt i en inläsning. Nu står det "Läser in uppdragen…" tills de är framme, och upplåsningen är klar först när de syns.

**Ändrat**
- **Mätningar fungerar som allt annat ritat.** En sparad mätning i Mät kan nu lyftas genom att du håller fingret på den, precis som väggar, symboler och anteckningar – du behöver inte trycka fram den först. Alla linjer (väggar, dörrar, fönster, brandcellsgränser, mätningar och anteckningens pil) är lika lätta att träffa med fingret, och knappen som tar bort en vald mätning heter Radera som för allt annat ritat.
- **Fotona i PDF och Word läggs in som de är.** Har ett objekt två till fyra foton sätts de nu in som de sparades, sida vid sida i fotorutan, i stället för att först ritas ihop till en ny bild. Exporten går fortare – mest på långsammare telefoner – och fotona blir inte packade en gång till. Rutan ser ut som förut: varje foto fyller sin del med mitten kvar, med samma mellanrum. Med fem eller fler foton, eller om ett foto inte går att lägga in som det är, görs bilden som tidigare.
- **Självtestet visar vad som tar tid när en PDF-ritning läses in.** Raden Läs in PDF:en visar tiden för att rita upp sidan och för att packa bilden var för sig, och provar sida 1 ett andra sätt (i processorns minne i stället för grafikkortets). Det visar vilken del som behöver bli snabbare på telefoner där inläsningen är långsam.
- **Självtestet provar Android-appens eget sätt att göra foton mindre.** Android-delen kan läsa ett foto direkt i halv eller kvarts storlek. Självtestet jämför det med det vanliga sättet och visar tiden per foto, och hur mycket av den som går åt till att flytta fotot mellan appens två delar inne i telefonen (inget lämnar telefonen). Fotona görs fortfarande på det vanliga sättet tills jämförelsen visat att det nya är snabbare – samma storlek och kvalitet som förut.
- **Självtestet visar om fotona blir långsammare.** Raden Objekt med foton visar nu de första och de sista tio fotona var för sig, med hur lång tid det tar att läsa fotot och att packa det mindre – så syns det om telefonen saktar ner efter många foton, och var.

---

## V1.8 (2026-11-18)

Samlar ändringarna från V1.7.18–V1.7.48.

**Viktigt vid uppdatering**
- **Från V1.7:** installera som vanligt, uppdragen ligger kvar.
- **Från V1.5:** uppdatera först till V1.6 och öppna appen en gång, och uppdatera sedan till V1.8. Säkerhetskopior gjorda i V1.6 och senare läses in som förut.

**Ändrat**
- **Informationsrutan ligger överst i ritningshuvudet.** Det som är ritat i det markerade ritningshuvudet – symboler, anteckningar, linjer och objekt – hamnar nu under rutan med uppdragsinformationen och symbolförteckningen i exporten, i stället för ovanpå den. Förut kunde redigerbara symboler och anteckningar ligga över förteckningen.
- **Skyltarna är skarpa i PDF:en.** Skyltarna läggs nu in som vektorer, som ISO-symbolerna i Bluebeam, och är skarpa hur mycket du än zoomar. Förut var varje skylt en bild som blev suddig när man zoomade in. Det gäller skyltarna på ritningen, de redigerbara markeringarna och symbolförteckningen, och filen blir mindre.
- **En ritning som är en bild blir inte längre en enda bild i PDF:en.** När underlaget är en bild (JPEG eller PNG) läggs bilden in en gång, och skyltar, siffror, linjer och informationsrutan ritas som vektorer ovanpå – redigerbara i Bluebeam precis som på en PDF-ritning. Förut blev hela översiktsritningen en bild.
- **En PDF känns igen även utan .pdf i namnet.** En PDF som kommer från en annan app i telefonen, utan .pdf i namnet eller med fel filsort, läses nu in som PDF. Förut försökte appen läsa den som en bild, och det gick inte.
- **Exporten väntar inte på förhandsbilderna.** Trycker du på PDF, Word eller Excel innan bilderna i Exportera är klara, slutar de nu att göras, så att exporten får hela telefonens kraft. Förut kunde de också i sällsynta fall ändra kategorifärgerna mitt i exporten.
- **Exporten går lika fort när skärmen släcks.** Släcktes skärmen eller byttes app under en lång export saktade telefonen ner appen kraftigt: ett uppdrag med 100 plan tog 18 minuter i stället för några få. Nu fortsätter exporten i full fart, och skärmen hålls tänd medan exporten pågår där telefonen tillåter det. Diagnosverktyget visar hur länge en export var i bakgrunden.
- **Diagnosverktyget visar mer.** Hur appen avslutades de senaste gångerna (Android 11 och nyare: om du stängde den, om den kraschade eller om Android stängde den för minnesbrist), en export eller inläsning som avbröts och var den var, telefonens och appens minne och hur mycket exporten som mest använde, hur lång tid inläsningar av ritningar och säkerhetskopior tar, hur lång tid det tar att göra ett foto mindre och spara det och hur stora fotona från kameran är, hur fort en ritning visas och om det hackar när du flyttar och zoomar, och de senaste automatiska säkerhetskopiorna. Fortfarande inget om uppdragen – bara antal, storlekar och tider.
- **Lika stora knappar och fält.** Alla knappar är nu lika höga (48 px), liksom textrutor, datum och val. Snabbtexterna i objektrutan är lika höga som kategorierna, textlänkarna har samma storlek och knappen Ingen bredvid 1, 2 och 3 när du byter prioritering på flera objekt är lika hög som de.
- **Förvald grupp är en stjärna i Grupper.** Grupperna och den förvalda gruppen är nu en enda tabell: gruppen med ★ får nya objekt automatiskt. Tryck på stjärnan på en annan grupp för att byta, eller på den ifyllda för att inte ha någon förvald grupp. Beskedet säger "Brister är förvald" eller "Ingen förvald grupp". Förut fanns en separat rad med val under tabellen. Gruppens namn går före antalet objekt: blir raden trång står antalet som "3 Obj.", och räcker inte det döljs det.
- **Självtest i Diagnosverktyget.** Appen kan testa sig själv på telefonen: den gör ett eget testuppdrag från en PDF-ritning, lägger in objekt med foton, kategorier, grupper, prioriteringar, skyltar, anteckningar, väggar, dörrar, mått, brandcellsgränser, skala, områden och en checklista, flyttar, raderar och ångrar, sparar och läser tillbaka, exporterar till PDF, Word och Excel och gör en säkerhetskopia och läser in den igen. Varje steg loggas med tid, minne och om det gick bra, och exportfilerna kontrolleras (ritningen kvar som original-PDF, skyltarna som vektorer). Välj Snabb (~1 min), Normal (3–5 min) eller Tung (5–15 min), och tryck Kopiera självtestets rapport när det är klart. Dina uppdrag rörs inte, testuppdraget tas bort efteråt, inget sparas utanför appen och inget skickas någonstans. Stängs appen mitt i ett test finns stegen fram dit kvar i rapporten, och testuppdraget tas bort vid nästa start. Medan testet kör visar rutan en förloppsrad med procent, steget det är på och tiden, och i Android-appen telefonens temperatur, processor och minne just då. Rapporten visar temperaturen från start till slut, Androids värmenivå (om telefonen saktade ner för att den blev varm), om laddaren satt i, hur hårt appen arbetade och en rad var 30:e sekund. Rapporten visar också hur länge appen var i bakgrunden eller hade släckt skärm under varje steg (då saktar Android ner appen) och om skärmen hölls tänd, och Avbryt går alltid att trycka på – även medan exporten visar sin egen förloppsruta.
- **Foton görs mindre med telefonens snabba sätt.** När du tar ett foto läser appen nu in det direkt i den storlek det ska sparas i, i stället för att först packa upp hela 12-megapixelbilden. Fotot blir exakt likadant – samma storlek, vridet åt samma håll – och telefoner som inte klarar det använder det gamla sättet. Självtestet i Diagnosverktyget visar vilket sätt telefonen använde och hur lång tid ett foto tar.
- **Grupp och Prio i objektlistan över hela skärmen.** När objektlistan fyller skärmen visar varje objekt sin grupp (färg och namn, eller "Utan grupp") och sin prioritet, på samma rad som numret och kategorin – bara det som inte ryms hamnar på raden under. Ett tryck på ett objekt i den hela listan väljer det och listan stannar hel. Listan på en ritning utan underlag visar dem likadant. Utförandekontroller har ingen prioritet och visar bara gruppen.
- **Objektlistan hoppar inte när den byter storlek.** När du drar listan mellan halv och hel skärm ligger objektet du tittar på kvar på samma ställe. Grupp och Prio står kvar där de står och tonas bara ut när du drar listan mot halv skärm, och tonas in när listan har blivit hel – de hoppar aldrig ner en rad.
- **Sökningen ligger bakom ett förstoringsglas.** Sökfältet i objektlistan tar ingen plats förrän du behöver det: tryck på förstoringsglaset bredvid ✕ så glider kategorierna bort och sökfältet glider ner på deras plats, med tangentbordet uppe. Denna/Alla och resten av listan står kvar. Ett tryck till stänger sökningen, tar bort den och tar tillbaka kategorierna. Förstoringsglaset sitter på samma ställe i alla lägen av listan – halv, hel och när du väljer objekt. I listan på en ritning utan underlag sitter det bredvid + Nytt objekt. Raden med antalet valda ligger också tätare under kategorierna. Medan du skriver med tangentbordet uppe kliver Exportera och knapparna för valda objekt undan.
- **Välj flera objekt genom att hålla inne.** Knappen Välj i objektlistan är borta: håll fingret på ett objekt i listan en halv sekund så börjar du välja direkt, medan fingret ligger kvar, med det objektet valt (telefonen surrar). När du släpper väljs inget annat objekt av misstag. Raden med antalet och Klar ligger under sökrutan, och Alla är en ruta i samma kolumn som objektens rutor – ett tryck väljer alla som visas, ett tryck till släpper dem, och rutan är ifylld när alla är valda. Likadant i listan på en ritning utan underlag.
- **Objektlistan kan ta hela skärmen.** Svep listan bort från sin kant (åt höger när den ligger till vänster) så fyller den hela skärmen. Ett kort svep tillbaka, eller att dra den till mitten, gör den halv igen; drar du den förbi halva läget stängs den. Bakåtknappen gör den halv först. Listan öppnas alltid halv. Svepet fungerar också i sökfältet, och på kategoriraden när den är rullad hela vägen åt det håll du sveper (annars rullar raden som vanligt).
- **Långa namn bredvid ett antal följer samma regel överallt.** I Grupper, Kategorier, ritningsflikarna och rubriken på en ritnings sida går namnet först: får det inte plats kortas antalet till "3 Obj.", sedan döljs det, och först därefter kortas namnet med "…". Förut kunde en lång ritningsflik skjuta antalet utanför skärmen, och rubriken bröt namnet mitt i ett ord.
- **Inget "null" i Kategorier.** Bredvid varje kategori stod texten "null", och i Grupper när bara en grupp fanns kvar. Informationstexten i Kategorier är nu "Skapa och tilldela olika objekt olika kategorier."
- **Knapparna svarar direkt.** Flera knappar väntade tills hela uppdraget var sparat innan något hände på skärmen – på ett stort uppdrag en halv sekund eller mer. Nu syns ändringen direkt och sparas medan du fortsätter: stjärnan för förvald grupp, nya och ändrade grupper och kategorier, snabbtexter, att radera ett objekt och Ångra, checklistan, skalan, symbolstorleken, valen i Exportera, markerade områden och att radera loggan. Går sparningen inte står det som förut att det inte kunde sparas.
- **Exportera varnar för det som döljs.** Överst i Exportera, där det står vilka objekt som saknar foto, står det nu också när något är ritat i ritningshuvudet, till exempel "Plan 1: 18 ritade saker i ritningshuvudet". Ett tryck visar ritningen så att du kan flytta det. Varningen visas bara när Informationsruta/Symbolförteckning är påslagen.
- **Diagnosverktyget:** rätt ental och flertal ("1 lägesbild"), läsningar under 10 ms visas med en decimal i stället för 0 ms, och raden om varaktig lagring visas inte i Android-appen, där uppdragen ligger i appens egen lagring.

---

## V1.7.17 – 2026-11-16

**Nytt**
- **Diagnosverktyg i stället för Fellogg.** Under Inställningar → Diagnosverktyg står hur appen fungerar på telefonen: appversion, webbläsarmotor, skärm och minne, hur mycket som är sparat och hur stora fotona är, hur snabbt ett foto läses ur telefonens lagring, hur lång tid det tar att starta appen, öppna ett uppdrag och spara, felen och de senaste exporterna med tiden för varje ritning och hur fotona lades in. Tryck på **Kopiera diagnos** och klistra in texten när du behöver hjälp. Inget om uppdragen följer med – inga namn, beskrivningar eller foton, bara antal, storlekar och tider.

**Ändrat**
- **Snabbare foton i exporten, särskilt i Android-appen.** Varje foto läses nu en gång ur telefonens lagring i stället för tre, fotona som görs när fotokvaliteten väljs används igen i stället för att göras om, och äldre foton som sparats lite större (upp till 1 800 px) läggs in som de är. I Android-appen tog fotodelen av en export med 30 foton nästan 14 sekunder.

---

## V1.7.16 – 2026-11-16

Samlar ändringarna från V1.7.1–V1.7.16.

**Nytt**
- **Informationsruta/Symbolförteckning.** Ett nytt val under Ta med i exporten i Exportera bestämmer om rutan med uppdragsinformationen och symbolförteckningen kommer med på översiktsritningarna. Valet sparas per uppdrag och är påslaget från början.
- **Tiderna för de senaste exporterna står i Fellogg.** Under Inställningar → Fellogg visas de 10 senaste exporterna med hur lång tid de tog och hur tiden fördelades på ritningar, lägesbilder, foton och själva filen, plus antal objekt och foton. I Android-appen står också hur lång tid det tog att spara filen i telefonen. Det gör det lätt att se var en långsam export fastnar. Inget om uppdraget sparas, och Rensa tar bort tiderna tillsammans med felen.

**Ändrat**
- **Utseende och Layout och visning är en sida.** Under Inställningar heter den nu Utseende och layout och samlar ljust eller mörkt, accentfärg, föredragen marginal, täta objekt som prickar och mjuka övergångar.
- **Numret i lägesbilden står där objektet sitter.** I exportens lägesbilder ligger objektets nummer nu mitt på objektets plats, utan pricken och hänvisningslinjen bredvid.
- **Snabbare export med PDF-ritningar.** En PDF- eller Word-export med en tung PDF-ritning tar nu ungefär en tredjedel av tiden. Fotona läggs in som de är sparade i stället för att göras om, och den lilla översikten i lägesbildernas hörn görs ur den redan ritade ritningen, och PDF-filen blir mindre eftersom varje ritning bara läggs in en gång. Lägesbilderna klipps ur ritningen i stället för att ritas om en och en, lika skarpa som förut. Stapeln står inte heller still under de långa stegen, och när PDF-filen sparas står det Sparar PDF-filen.
- **Dagens tips och inställningen Visa tips är borttagna.** Tipset över ritningen var det enda tipset i appen. Meddelandena om objekt 1 och om objekt som saknar plats finns kvar.
- **Exportrutan visar inte längre ungefär hur lång tid som är kvar.** Uppskattningen stämde sällan. Steget och procenten visas som förut.
- **Större objektlista när du väljer objekt.** I Välj-läget står antalet valda, Alla och Klar i listans rubrik, där Objekt och ✕ annars står, och knapparna Grupp, Kategori, Prioritering och Radera ligger på en enda rad längst ner. Får de inte plats bläddrar du i raden med ett svep åt sidan. Listan får ungefär en tredjedel mer plats än förut. Listan stängs med ett svep som vanligt, eller med ✕ när du tryckt Klar.
- **Brandcellsgränserna ser ut som i exporten.** På ritningen är linjen alltid 1 mm bred på ritningens papper, med strecken lika långa som i PDF:en, och den växer och krymper med ritningen när du zoomar. Förut blev den aldrig smalare än en viss bredd på skärmen, så när du zoomade ut blev linjen tjockare och strecken längre än de blir i exporten. Utzoomad över en stor ritning är linjen nu lika smal som när ritningen skrivs ut i liten skala.

**Fixat**
- **Långa ritningsnamn i exportrutan.** Ett långt namn kortas nu av med … i stället för att skjuta procenten utanför rutan.
- **Ingen blå blixt när du trycker på ett objekt i listan.** Telefonens webbläsare lade en blå ruta över det du tryckte på, och eftersom raden öppnas och listan rullar samtidigt hamnade blixten ibland också ovanför, över kategorierna. Den är nu avstängd i hela appen.
- **Grupp- och kategoriraden i objektlistan går att svepa i.** När raden är för lång för listan bläddrar du nu i den med ett svep åt sidan. Förut drog svepet i stället in hela objektlistan. Svep på objekten i listan stänger den som förut.
- **Symbolförteckningen hamnar alltid i det markerade ritningshuvudet.** Är ritningshuvudet för litet läggs förteckningen i fler spalter eller med uppgifterna bredvid listan, och vid behov mindre. Förut kunde den hamna mitt på ritningen, till exempel när den markerade byggnaden låg precis intill ritningshuvudet. Får den inte plats ens i minsta storleken ligger den så mycket i ritningshuvudet som går.

---

## V1.7 (2026-11-15)

Samlar ändringarna från V1.6.1–V1.6.41.

**Viktigt vid uppdatering**
- **Från V1.6:** installera som vanligt, uppdragen ligger kvar.
- **Från V1.5:** V1.7 flyttar inte längre över det V1.5 sparade i telefonen och läser inte V1.5:s säkerhetskopior. Uppdatera först till V1.6, öppna appen en gång så att uppdragen flyttas, och uppdatera sedan till V1.7. Säkerhetskopior gjorda i V1.6 och senare läses in som förut.

**Nytt**
- **Markera ritningshuvud och byggnad.** Under Ritningsinställningar → Markerade områden drar du en ruta över ritningshuvudet och, om du vill, runt byggnaden. Rutan sparas inte när du släpper: den får ett handtag i varje hörn, så du kan dra i hörnen för att ändra storleken och i rutan för att flytta den, och trycker Klar när den sitter rätt. Ändra öppnar en sparad ruta på samma sätt, och Avbryt lämnar den som den var. Symbolförteckningen läggs i ritningshuvudet – den fyller det, och om det är för litet går den utanför i stället för att bli svårläst, men aldrig över byggnaden. Är ritningshuvudet minst dubbelt så brett som högt (längs över- eller underkanten) står uppdragsuppgifterna alltid i en egen spalt bredvid listan, och listan delas i så få spalter som behövs för att få plats. Mellan spalterna är det alltid minst 1 cm fritt. Mycket långa ord, som en länk, bryts i stället för att gå utanför rutan. Lägesbildernas översikt visar byggnaden i stället för hela arket. Det som är markerat används alltid i exporten; utan markeringar placeras allt automatiskt som förut.
- **Tydligare lägesbilder i exporten.** Numret ligger inte längre ovanpå det det pekar ut: en liten prick sitter exakt på platsen och numret står bredvid med en hänvisningslinje, likadant som på översiktsritningarna. Översikten i hörnet är ett vitt kort med ritningens namn där hela ritningen syns skarpt, utsnittet är inramat och objektet är en prick i sin färg.
- **Skanna QR-koden utan att ta en bild.** När medhjälparen läser in uppdraget första gången visar Skanna QR-koden kameran som en sökare, och koden läses så fort den syns – inget att trycka på. På telefoner med flera kameror på baksidan väljer sökaren huvudkameran (annars ger telefonen gärna vidvinkeln, där koden blir för liten). Där kameran inte kan visas som sökare finns Fota QR-koden kvar, och koden kan alltid skrivas in. Kan telefonen inte läsa QR-koder alls visas bara kodfältet.
- **Android: öppna filer direkt i PlanPin.** Tryck på ett delat uppdrag eller en säkerhetskopia i filhanteraren, eller välj Dela → PlanPin, så öppnas appen och filen läses in – du behöver inte leta upp den med Läs in säkerhetskopia. Android känner inte till filsorten, så PlanPin erbjuds för zip-filer och filer av okänd sort; är det inte en fil från PlanPin säger appen det och inget händer. En okrypterad säkerhetskopia läses in först när du har svarat ja; en krypterad frågar efter sitt lösenord som vanligt.
- **Android: telefonens egen kamera kan läsa QR-koden.** QR-koden bär nu en länk (planpin://samarbeta/…). Läser telefonens kamera den öppnas PlanPin med koden ifylld. Fil och kod kan komma i vilken ordning som helst: koden väntar på filen (högst en kvart) och tvärtom. Alla telefoners kameror öppnar inte sådana länkar – sökaren i appen fungerar alltid.

- **Kopiera en symbol på ritningen.** Tryck på en utplacerad symbol och välj "Kopiera" (ikonen med två papper). Varje tryck på ritningen sätter sedan ut en likadan symbol med samma riktning, tills du trycker "Klar". Ångra tar bort den senaste kopian.
- **Senast använda symboler överst.** De fyra symboler du senast satte ut står överst i symbollistan, nyast först, med ett streck som skiljer dem från resten. Listan sparas och finns kvar nästa gång.

**Nytt: automatisk säkerhetskopia**
- **Android: kopia av uppdraget du arbetar i.** När du har ändrat något sparas en kopia av uppdraget, högst var tionde minut och när du lämnar appen, i Dokument/PlanPin/Autokopior. Varje uppdrag har en fil som skrivs över, så bara den senaste kopian finns kvar. Om appen kraschar eller telefonens data försvinner läser du in kopian med Läs in säkerhetskopia på startsidan.
- **Samma PIN-kod som appen.** Har du PIN-kod på krypteras kopian med den, så det finns ingen extra kod att komma ihåg. Utan PIN-kod sparas kopian okrypterad. Filen heter alltid som uppdraget, så den är lätt att hitta.
- **Ritningarna följer med, inte fotona.** Fotona finns kvar i appen, och i mobilens bilder om "Spara foton i mobilen" är på. Vill du ha med fotona gör du en vanlig säkerhetskopia.
- **Inställningar → Säkerhet och lagring → Säkerhetskopia.** Där stänger du av och slår på den automatiska kopian och ser när de senaste kopiorna sparades. Radera allt tar bort kopiorna också.
- **Webbappen påminner varje timme.** Har du en ändring som inte är säkerhetskopierad och det har gått en timme sedan den gjordes, frågar appen om du vill säkerhetskopiera – var du än är i appen, men aldrig mitt i något du gör. "Inte nu" frågar igen om en timme. Valet heter "Påminn om säkerhetskopiering" och finns under Inställningar → Säkerhet och lagring.

**Nytt: brandcellsgränser**
- **Rita brandcellsgränser i symbolverktyget.** Brandcellsgräns finns direkt efter Anteckning i ISO-listan. Den ritas som väggar: dra en linje i taget, linjerna hänger ihop tills du trycker på den gröna bocken, och hörnen kan flyttas efteråt.
- **Klass och tid.** I rutan med val finns två rullistor: en för brandteknisk klass (EI, EW eller E) som visar klassens streck, och en för tid (15–360 minuter) som visar tidens färg. Tiden ger färgen och klassen strecken: EI har tre korta streck, EW två och E ett. Väljer du en ritad gräns ändras hela den. Ditt senaste val finns kvar till nästa gång.
- **Exakt 1 mm i exporten.** Brandcellsgränserna är alltid 1 mm breda på den utskrivna ritningen. På skärmen blir de aldrig tunnare än att de syns.
- **Alltid med på översiktsritningarna.** Brandcellsgränserna finns på alla översiktsritningar: varje grupps ritning och mätningarnas ritning. Valet "Symboler visas på" styr bara symbolerna och anteckningarna.
- **Förteckning och Excel.** Symbolförteckningen får en rad per sort som används, till exempel en röd linje med tre korta streck för EI 60. Excel får en flik med antal meter per klass och tid, totalt och per ritning.

**Rättat**
- **Långa namn kortades när en säkerhetskopia lästes in.** Fälten för uppdragsnamn, ritningens namn, uppdragsnummer och kontrollant tog emot hur lång text som helst, men det som var längre än 120 tecken (uppdragsnamn), 80 (ritningens namn och kontrollant) eller 60 (uppdragsnummer) kom tillbaka avkortat från en säkerhetskopia eller ett delat uppdrag. Nu tar fälten emot precis så mycket som kommer tillbaka.
- **Android: den automatiska kopians filnamn kunde sluta mitt i en emoji** när ett långt uppdragsnamn hade en emoji just där namnet kortas. Namn och texter kortas nu aldrig mitt i ett tecken.
- **Objektlistan ryms på smala telefoner.** På en smal skärm skars krysset som stänger listan av i kanten, liksom Klar, Kategori och Radera i Välj-läget, och valet mellan den här ritningen och alla gick ur sin ruta. Listan är nu aldrig smalare än att allt får plats. Har telefonen stor text flyttar knapparna ner en rad i stället för att kapas, och på en liten skärm släpper sökraden och rubriken taget när du rullar, så att objekten alltid syns.
- **Checklistans knappar.** Knappen som raderar en checkpunkt låg kloss mot ramen bredvid "Flytta". Varje knapp är nu så bred som sitt ord.
- **Brandcellsgränser håller sin tjocklek.** Linjen blev dubbelt så tjock när objektlistan stängdes, och tunn som ett hårstrå medan listan var öppen eller när du zoomade ut, tills ritningen ritades om. Nu följer den zoomen direkt: 1 mm på pappret, aldrig tunnare än att den syns.
- **Förstoringsglaset blinkar inte vid snabba tryck.** Det kommer först när fingret har legat kvar en kort stund (under en femtedels sekund) och tonar mjukt in; ett snabbt tryck för att placera eller välja en symbol visar det inte alls. När det väl syns följer det fingret direkt som förut.
- **Prickarna blinkar inte längre.** Täta objekt som visas som prickar blinkade till (blev nummer en kort stund och krympte sedan igen) varje gång ritningen ritades om – när du bytte eller placerade en symbol, öppnade pennan, Mät, inställningar eller objektlistan. Nu ritas de direkt som de ska vara, även inzoomat och när ett objekt är markerat i listan.
- **Rutor som dras ner med musen (på dator).** När en ruta hade dragits ner med musen kunde nästa ruta fastna en bit ner när den drogs, och trycket efteråt gjorde ingenting: draget hade markerat text på sidan, och webbläsaren drog då den markerade texten i stället för rutan. Ett drag i rutans överkant markerar inte längre någon text. På telefon, där man sveper med fingret, fanns felet inte.

**Ändrat: ritning i stället för plan**
- **Det som hette plan heter ritning.** En flik i ett uppdrag behöver inte vara ett våningsplan – det kan lika gärna vara en annan byggnad, en fasad eller en detalj – så appen säger ritning överallt: "+ Ny ritning", "Ritningsinställningar", "Radera ritningen" och "3 ritningar" på uppdragskortet. En ritning som lämnas utan namn heter "Ritning 1", "Ritning 2" och så vidare. Ritningarna du redan har behåller sina namn.
- **Filen eller bilden som ritningen visar heter underlag.** När du lägger till en ritning väljer du "Med underlag" eller "Utan underlag", och sidan under Ritningsinställningar där filnamnet står och där du byter fil heter "Underlag", med knappen "Byt underlag". "Placera på ritning" och "Tryck på ritningen" heter som förut.
- **"Denna" och "Alla"** väljer i objektlistan mellan den här ritningens objekt och alla ritningars (förut "Detta plan" och "Alla plan"). Ritningens namn under rubriken "Objekt" står som du har skrivit det, inte längre i versaler.
- **Exporten säger också ritning:** kolumnen i Excel heter "Ritning".

**Ändrat: samma ord och samma knappar överallt**
- **Radera heter Radera.** Checkpunkter, loggan och markerade områden hade "Ta bort". Nu heter knappen Radera, har röd text som alla andra Radera och frågar först – också för ett markerat område, som förut försvann direkt.
- **Säkerhetskopiera och Läs in säkerhetskopia.** Knapparna heter likadant på startsidan och under Säkerhet och lagring (förut "Gör säkerhetskopia", "Återställ" och "Läs in fil"). Läs in säkerhetskopia läser också in delade uppdrag, precis som förut. I rutan där du väljer lösenord heter knappen "Spara med lösenord" i stället för "Kryptera".
- **Grupper, + Ny checkpunkt, + Ny snabbtext, Accentfärg.** "Redigera grupper" heter "Grupper", "+ Lägg till …" heter "+ Ny …" som för grupper och kategorier, och under Utseende heter valen "Ljust eller mörkt" och "Accentfärg" (förut Tema och Färgtema).
- **Kortare frågor.** "Radera objekt 1?" i stället för "Är du säker att du vill radera objekt 1?", och texten under lovar inte längre att något raderas "för gott" när det går att ångra.
- **Radera uppdraget står sist i Uppdragsinställningar**, ensam på sin rad – som Radera ritningen i Ritningsinställningar. Sidan med säkerhetskopian heter "Säkerhetskopia". I menyn som kommer när du håller inne på ett uppdrag står Redigera, och Radera under den.
- **En röd knapp ser likadan ut överallt:** röd text och vanlig ram. Krysset som stänger objektlistan är inte längre rött – det raderar ingenting.
- **Avbryt bara där något kan gå förlorat.** Rutor där du bara väljer (Uppdragstyp, med eller utan underlag, Ny ritning, Byt grupp, kategori eller prioritering, pappersformat, menyn på ett uppdrag) har ingen Avbryt: du stänger dem med ett tryck utanför, ett svep nedåt eller bakåtknappen. Från "Ny inventering" går du tillbaka med "‹ Uppdragstyp" överst, och Byt kod och Stäng av PIN-kod har "‹ Säkerhet och lagring" överst i stället för en Tillbaka-knapp. Klar i kalibreringsraden har samma färg som alla andra Klar.
- **Den färdiga filen stängs bara med Stäng.** Rutan som kommer när en export eller en säkerhetskopia är klar går inte längre att svepa bort eller stänga med ett tryck utanför, eftersom filen försvinner när rutan stängs. Stäng frågar först: "Exporten avbryts och filen försvinner när du stänger. Är du säker?"
- **Uppdragsinformation sparas av sig själv** när du lämnar sidan, som ritningens namn. Knappen "Spara uppgifter" är borta – förut försvann det du hade skrivit om du stängde rutan utan att trycka på den.
- **Checklistan före exporten visas bara när något återstår.** Är allt avbockat kommer du direkt till exporten.
- **Allt du trycker på svarar.** Knappar, rader, flikar och länkar sjunker in eller mörknar medan fingret ligger på dem, och webbläsarens egen grå blink är borta.
- **Inga tomma rutor.** Ett objekt utan foto visar ingen ruta med "Inga foton än", objekt utan foto har ingen tom bildruta i listan, och "Inga snabbtexter än." står som vanlig text utan ram.
- **Småsaker:** valen för symbolstorlek fyller sin rad, "Ingen" ser likadan ut när du byter grupp eller kategori för flera objekt, uppdragskorten säger "objekt" med hela ordet och bryter inte raden mitt i "3 ritningar", knappen "Läs in säkerhetskopia" får alltid plats på en rad, loggans format heter JPEG, och versionen står som "PlanPin V1.6.x" överallt.

**Ändrat: rutor som står still och knappar inom räckhåll**
- **Rutan står still när du går mellan en meny och dess sidor.** I Uppdragsinställningar, Ritningsinställningar, Inställningar och exporten byts bara innehållet: rutan glider inte in på nytt och krymper inte, så länken tillbaka står där rubriken stod. Väljer du något på en sida som ritas om – en förvald grupp, ljust eller mörkt – ligger sidan kvar där du hade rullat i stället för att hoppa till toppen.
- **Rutan glider ner när den stängs**, hur du än stänger den: tryck utanför, bakåtknappen, Avbryt eller Spara. Förut gled den bara när du svepte ner den och försvann annars tvärt.
- **Besked visas ovanför rutan.** När en ruta är öppen ligger besked som "Uppgifterna är sparade" ovanför rutan i stället för över dess rader och knappar, och följer med ner när rutan stängs. Ett kort besked bryts inte längre i två rader på en smal telefon.
- **Exportera:** först det som saknas och valen för vad som ska med, och PDF, Word och Excel står fast i rutans nederkant så att de alltid är inom räckhåll. Avbryt är borta – rutan stängs med ett tryck utanför, ett svep eller bakåtknappen – liksom knappen "Tillbaka till exporten" under listan över det som saknas (länken överst finns kvar).
- **Knappar som står fast i nederkanten** (Spara i objektrutan, PDF, Word och Excel i exporten) går ända ner till rutans kant. Förut rullade innehållet förbi i en remsa under dem.
- **Ritningsinställningar och Uppdragsinställningar står i namnraden** också när ritningen har ett underlag, på samma plats som på en ritning utan underlag. I marginalen finns bara listan, ISO, Mät och pennan, så mindre av ritningen täcks.
- **Ritningsflikarna:** den valda fliken rullas alltid in så att den syns hel med en skymt av grannen, raden står kvar där du rullade den i stället för att hoppa tillbaka till början, och den tonar ut i kanten när det finns fler flikar åt det hållet.
- **Lagringsmätaren visar hur fullt det är.** Överst en stapel för hur mycket som används – i Android-appen mätt mot telefonens lediga utrymme ("600 MB använt · 23,4 GB ledigt på telefonen"), i webbappen mot 5 GB – och under den fördelningen mellan uppdragen, så att det syns vilket uppdrag som är störst. Stapeln blir röd när mindre än en femtedel är kvar. Förut var Android-appens stapel alltid full. För det här har Android-appen fått en liten egen del som läser två tal från telefonen (ledigt och totalt utrymme); den läser inget annat, skriver inget och skickar inget.

**Ändrat**
- **Ett Klar i Välj-läget.** I objektlistan bredvid ritningen fanns två Klar. Nu försvinner knappen Välj medan du väljer, och Klar står nere bredvid Alla – på samma ställe som i listan på en ritning utan underlag.
- **Sökfältet i objektlistan heter "Sök".** Hela texten fick inte plats i den smala listan. Raden med grupper och kategorier tonar ut i kanten när det finns fler att rulla till, i stället för att sluta i en halv knapp.
- **Förstoringsglaset visar symbolen.** När du lägger ut eller flyttar en symbol visar förstoringsglaset själva symbolen i rätt storlek och riktning, lite genomskinlig i en tunn orange ram, i stället för ett kryss – så du ser exakt var den hamnar, till exempel jäms med en vägg. Symboler som redan ligger där syns också i förstoringsglaset.
- **Förstoringsglaset anpassar sig efter symbolen.** När du lägger ut eller flyttar en symbol förstorar glaset aldrig mer än att symbolen tar knappt halva glaset, så du ser alltid vad som finns runt om – även när ritningen är inzoomad (förut fyllde symbolen glaset eller blev större än det). Är ritningen så inzoomad att glaset knappt skulle förstora alls visas det inte. När du flyttar en symbol ligger den alltid mitt i glaset, var på symbolen du än tog tag.
- **Symbolkolumnen rullar.** Pilarna upp och ner i ISO är borta; när alla symboler inte får plats rullar du kolumnen med fingret (eller mushjulet). Kolumnen står kvar där du lämnade den när du väljer en symbol, och en markerad symbol rullas fram så att den syns. Ett svep i kolumnen flyttar aldrig ritningen. Rutan med Klar, Gör om, Ångra och symbolens riktningar står alltid i kolumnen bredvid, med underkanten i nivå med symbolkolumnens, så den hoppar inte längre mellan under och bredvid.
- **Klass och Tid för brandcellsgränser.** Ett tryck på klassen eller tiden öppnar en liten kolumn bredvid verktygen, i samma stil, i stället för en stor lista över hela skärmen. Varje val visar sitt streckmönster eller sin färg; den valda är markerad. Ett tryck bredvid, på samma knapp igen eller mobilens bakåtknapp stänger kolumnen utan att något ritas. Kolumnen går aldrig ovanför eller under kolumnen den öppnas från; får inte alla tider plats rullar den.
- **Skala i rätt ordning.** Knappen Skala (i Mät) öppnar rutan Skala direkt, där du väljer skala och pappersformat. Raden ovanför ritningen visas bara när du väljer "Kalibrera med en känd längd" och har bara knappen Klar, som tar dig tillbaka till rutan Skala – liksom mobilens bakåtknapp och när en kalibrering är sparad. Skala och pappersformat står under varandra på smal skärm, så "Välj pappersformat" inte klipps.
- **Inga Stäng-knappar i inställningarna.** Appinställningar, Uppdragsinställningar, Ritningsinställningar och Skala stängs som allt annat: tillbaka-länken överst, svep ner, tryck utanför rutan eller mobilens bakåtknapp. Ett ändrat namn på ritningen sparas fortfarande när rutan stängs, och Radera ritningen tar nu hela bredden.
- **Säkerhet och lagring samlar allt på ett ställe.** Raderna Foton, Säkerhetskopia och Säkerhet och lagring under Inställningar är nu en rad, "Säkerhet och lagring". Sidan har tre avsnitt: Lagring (hur mycket som används och om fotona sparas i mobilen), Säkerhetskopia (påminnelsen eller den automatiska kopian, Säkerhetskopiera och Läs in säkerhetskopia) och Säkerhet (PIN-kod eller lösenord). Länken i påminnelsen går direkt till avsnittet Säkerhetskopia.
- **"Mått och avstånd".** Valet i exportrutan som tar med de sparade mätningarna heter nu "Mått och avstånd".
- **Mät vinkelrätt och Mät fritt är egna verktyg.** I Mät trycker du direkt på hur du vill mäta – du behöver inte längre välja mätverktyget först och sedan sättet. Byter du sätt mitt i en mätning finns det du mätt kvar.
- **Snyggare rutor med val.** I alla verktyg står rutan med val i samma kolumn som verktygen och fortsätter i en kolumn till först när den första är full. Skalan i Mät tar aldrig mer plats än en knapp (en kalibrerad skala visas som "Kal.").
- **Klar är en grön bock som gör samma sak överallt.** Bocken avslutar det du håller på med och lägger ifrån sig verktyget, med ett enda tryck. Det gäller väggar, brandcellsgränser, mätningar och symboler. Inget raderas, och en färdig mätning står kvar med sin längd så att du kan spara den. Vill du bara avsluta en linje och direkt börja nästa dubbeltrycker du på ritningen.
- **Smalare valruta i symbolverktyget.** Rutan med Kopiera, Radera, Gör om och Ångra är nu en kolumn bred, som i de andra verktygen. Den står under symbolerna, eller bredvid dem när den inte får plats där.
- **Sparade mätningar går att redigera** i "Mät": tryck på en mätning för att välja den, så får varje punkt en styrpunkt. Dra i en styrpunkt för att flytta punkten, eller i linjen för att flytta hela mätningen. En mätning ritad i räta vinklar behåller dem: flyttar du ett hörn följer grannpunkterna med så att vinklarna står kvar, och en ändpunkt glider längs sin linje.
- **Väggar som ritas i följd är en vägg.** En polylinje hålls ihop när du avslutar den: den väljs, flyttas och raderas som en helhet, och vald visar den en styrpunkt i varje hörn. Drar du i ett hörn följer båda väggarna som möts där med, som styrpunkter i AutoCAD eller Bluebeam. Med "Rätvinkligt" lägger sig hörnet i linje med grannhörnen när du kommer nära. Gäller väggar ritade från V1.6.9.
- **Gör om:** bredvid varje "Ångra" i ritverktygen och symbolerna finns nu en "Gör om"-pil som tar tillbaka det du ångrat. Ångra och Gör om ligger alltid längst ner i rutan med val, och suddet ligger sist bland ritverktygen.
- **Objektlistan öppnas i samma marginal som verktygen** (inställningen heter nu "Föredragen marginal" under "Inställningar → Layout och visning"), och marginalens knappar göms medan listan är öppen.
- **Ritningsinställningar är en meny** som de andra inställningarna: "Namn", "Underlag", "Pappersformat och symbolstorlek" och "Markerade områden", med nuvarande värde under varje rad. Varje del öppnas som en egen sida med tillbaka överst.
- **Underlag** visar filnamnet på underlaget du laddade upp (för underlag tillagda från V1.6.8) och "Ritningsordning": ritningarna i en lista där du flyttar dem upp eller ner med pilarna, utan att rutan stängs.
- **"Grupper"** i Uppdragsinställningar samlar grupperna och förvald grupp på samma sida.
- **Checklista och Snabbtexter:** en knapp, "+ Ny checkpunkt" respektive "+ Ny snabbtext", öppnar fältet. Efter en tillagd checkpunkt står fältet kvar för nästa.
- Uppdragstypen väljs när uppdraget skapas och går inte längre att ändra under "Uppdragsinformation".
- "Redigera ritningen" är borttagen från sidan "Ritning" – ritverktygen finns i ritningsvyn.
- Rutan "Sparas på enheten" på startsidan är borttagen (skyddade uppdrag visar fortfarande att de är skyddade).
- "Denna" och "Alla" i objektlistan står på samma rad, och "Välj" bredvid "+ Nytt objekt" är lika hög som den.
- Många texter är omskrivna och kortare, bland annat på startsidan, i exporten, under Samarbeta och i Ritningsinställningar. Knappar och sidor som texterna hänvisar till står inom citattecken och heter som i appen (till exempel "Placera på ritning", "Läs in säkerhetskopia", "+ Ny ritning").
- I flyttläget och när du markerar ett område står Avbryt och Klar alltid bredvid varandra.
- **Samarbeta går åt ett håll: ägaren skickar hela uppdraget, medhjälparen skickar sina ändringar.** Utbytet av ändringsfiler åt båda hållen blev lätt rörigt, så nu är rollerna tydliga:
  - Ägarens fil är alltid hela uppdraget – ritningarna med sina underlag, inställningarna och alla objekt med de slutliga numren. Den ersätter det medhjälparen har, utom det medhjälparen lagt till eller ändrat men inte skickat än; det ligger kvar och går med i nästa fil.
  - Medhjälparens fil innehåller medhjälparens egna nya och ändrade objekt. Nya objekt numreras efter ägarens när ägaren läser in filen, i den ordning de gjordes.
  - **Ändrar medhjälparen ett av ägarens objekt blir det ett förslag.** Ägaren får besked när filen läses in ("2 nya objekt, 1 förslag att granska"), objektet får en streckad ring på ritningen och märket "Förslag" i listan, och granskningen öppnas direkt – den finns också under Samarbeta och som knappen Granska N förslag i ritningsvyn. Där står vad som skiljer (beskrivning, grupp, kategori, prioritet, kontrollpunkter, plats, foton) med Godkänn och Avvisa per förslag, eller för alla på en gång. Godkänn lägger in medhjälparens version med numret kvar; Avvisa behåller ägarens. Ett nytt förslag för samma objekt ersätter det gamla.
  - **Medhjälparen kan inte radera ägarens objekt eller ritningar.** Objektrutan har ingen Radera-knapp för ägarens objekt, Välj-radering hoppar över dem med besked, och + Ny ritning och Radera ritningen finns inte hos medhjälparen. Skulle en radering ändå nå ägaren (en gammal fil) behålls objektet och ägaren får veta det. Sina egna objekt raderar medhjälparen som vanligt, och raderingen följer med till ägaren.
  - Medhjälparens egna tecken på ritningen (anteckningar, mått, symboler) stannar på medhjälparens telefon. Ägarens följer med i ägarens fil.
  - Knappen **Skicka alla mina objekt igen** hos medhjälparen skickar allt eget på nytt, om en fil kommit bort på vägen.
- **Osynkade objekt syns på ritningen** hos medhjälparen: ett objekt som ägaren ännu inte fått – nytt, eller ändrat sedan den senaste filen – ritas fyrkantigt (mjuka hörn) i sin vanliga gruppfärg. När filen är skickad blir det runt. Ägaren har aldrig fyrkantiga objekt, eftersom ägarens fil alltid är hela uppdraget. Checkpunkter är fortfarande vita med streckad kant. Protokollen påverkas inte.
- Uppdragets kort på startsidan visar "N förslag" hos ägaren när förslag väntar.

**Fixat**
- **Rätt sak väljs i symbolverktyget.** Ett tryck på en symbol eller en anteckning som ligger på en brandcellsgräns väljer nu symbolen eller anteckningen, inte gränsen under.
- **Säkrare inläsning av filer.** Bilder i säkerhetskopior och samarbetsfiler som är orimligt stora hoppas över, så att en trasig eller tillverkad fil inte kan få appen att krascha. Meddelandet efter inläsningen säger hur många bilder som var skadade eller för stora.
- **Sparfel syns.** Om ett foto inte kunde sparas i objektet efter uppladdningen säger appen nu till (webbversionen).
- **Förstoringsglaset hamnar inte längre utanför skärmen.** När du ritade nära nederkanten eller verktygen kunde förstoringsglaset hamna nedanför skärmen eller under menyerna. Nu står det alltid helt på ritytan, helst ovanför fingret, och flyttar sig åt sidan förbi verktygen.
- **Rutan ovanför ritverktygen klipps inte längre.** På en låg skärm kunde väggbredden hamna under rubriken så att den inte gick att trycka på. Rutan fyller nu kolumnen ovanför verktygen och fortsätter bredvid först när den är full.
- **Meddelanden täcker inte längre verktygen.** På smala telefoner kunde ett meddelande i ritverktygen eller symbolerna lägga sig över Ångra. Nu står det i det fria utrymmet bredvid verktygen, även när meddelandet kom innan verktygen öppnades.
- **Sparade mätningar visar sin linje igen**, streckad mellan punkterna. Sedan V1.5.7 syntes bara punkterna. Samma fel tog bort pilspetsen på textrutornas pilar i ritningsvyn; den syns nu igen (exporten var inte påverkad).
- **Objekt i äldre uppdrag i webbversionen syns igen.** Uppdrag som sparades i webbversionen före V1.5.7 visades utan objekt, eftersom objekten låg kvar i det äldre sparformatet. Objekten var aldrig borta: de, fotona och de extra platserna läses nu in som vanligt (varje extra plats blir ett eget objekt, numrerat efter de andra, som i appens flytt från V1.5), och nästa sparning skriver dem i dagens format.

---

## V1.6 (2026-11-08)

Samlar ändringarna V1.5.1–V1.5.22.

**Innan du uppdaterar från V1.5:** uppdragen i appen följer med automatiskt vid första starten (se nedan), men gör gärna en säkerhetskopia eller exportera protokollen först – det kostar inget.

**Nytt**
- **Uppdragen följer med från V1.5.** Vid första starten efter uppdateringen flyttas allt som fanns i appen över till den nya lagringen: uppdrag, ritningar, foton, snabbtexter och inställningar. Har du PIN-kod ber appen om den gamla koden först, och koden gäller sedan som vanligt. Underobjekt (4.1, 4.2 …) blir egna objekt med samma text, numrerade efter de andra. Säkerhetskopior gjorda med V1.5 (med eller utan lösenord) kan också läsas in.
- **Samarbeta – två i samma uppdrag, utan server.** Under Uppdragsinställningar → Samarbeta bjuder du in en medhjälpare med en kod (QR-kod eller text). Du som bjuder in är ägare och bestämmer numreringen. Medhjälparen får hela uppdraget som en fil, och sedan skickar ni ändringar till varandra som filer åt båda hållen – med Quick Share, Bluetooth, mejl eller vad telefonen har i sin dela-meny. Objekt som inte skickats är märkta "Ej synkad", och planvyn har knappen Skicka N ändringar. Medhjälparens objekt numreras efter ägarens när de läses in, och vid en krock gäller ägarens version. Filerna är krypterade med koden.
- **Logga i protokollet.** Ladda upp en logga (JPG, PNG eller SVG) under Inställningar → Logga och välj vänster, mitten eller höger. Den läggs i sidhuvudet på tabellsidorna i PDF och Word när "Exportera med logga" är på.
- **Checklista.** Egna kontrollpunkter under Uppdragsinställningar → Checklista. De kan placeras på ritningen (streckad bricka med bock) och blir ett vanligt objekt när de får beskrivning eller foto. Före exporten visas checklistan, och appen frågar om du vill gå vidare med punkter kvar. Checklistan följer aldrig med i protokollet.
- **Översiktsritningarna i exporten är ritningens egen sida** i full storlek (A1 förblir A1), utan rubriker och sidfot. Uppdragets uppgifter och symbolförteckningen står i en ruta i ritningshuvudets stil, placerad där ritningen har plats.
- **Symbolstorlek per plan** (Planinställningar): Auto efter pappersformatet, eller ×1–×3, för symboler, anteckningar och exportens nummer.
- **Utgåva/status** som nytt fält i Uppdragsinformation. Tomma uppgifter följer aldrig med i protokollet.
- **Inställningar är en meny** i samma stil som Uppdragsinställningar: Utseende, Ritningen, Foton, Logga, Säkerhet och lagring, Android-app, Fellogg och Integritet, med nuvarande värde under varje rad.
- Startsidans knapp heter **Läs in fil** och tar emot både säkerhetskopior och delade uppdrag.
- Uppdragets kort på startsidan visar "Delat" när uppdraget delas.
- **Välj appens färg** under Inställningar → Utseende → Färgtema: Orange (som förut), Blå, Grön, Petrol, Lila eller Grafit. Knappar, flikar, länkar och kryssrutor byter färg, i både ljust och mörkt läge. Ritningen och protokollet påverkas inte.
- Nya symboler i planvyn: Uppdragsinställningar är en mapp med ett litet kugghjul och Planinställningar ett våningsplan med samma kugghjul i hörnet. Det ensamma kugghjulet betyder bara appens egna inställningar.

**Ändrat**
- **Underobjekt (4.1, 4.2 …) är borttagna.** Grupper och kategorier gör samma jobb. Kan komma tillbaka i en bättre form, till exempel som en indelning vid exporten.
- **Uppdragstypen Anteckningar är borttagen.** En inventering utan ritning gör samma sak och kan få en ritning senare. Valet heter "Med ritning" och "Utan ritning".
- Alla undersidor i appen har samma mönster: tillbakalänk överst ("‹ Inställningar", "‹ Uppdragsinställningar") och Stäng nederst. Knapparna Tillbaka och Klar är borta.
- Inga fält delar rad i formulären, på alla skärmbredder.
- Kortare och tydligare texter i Inställningar, i rutan Uppdragstyp och i rutan för nytt uppdrag ("Namn på ritning", "t.ex. Plan 1", "Ej angivet").
- Rubriken Uppdragsinställningar visar uppdragstypen under rubriken i stället för bredvid, så den bryts inte på smala skärmar.
- Knapparna Säkerhetskopiera och Radera uppdraget lägger sig på var sin rad på smala skärmar.
- Webbversionen visar det som bara finns i appen som dämpade rader märkta "Endast i appen".
- Stor genomgång av koden: gamla namn och onödig bakåtkompatibilitet borttagna. Säkerhetskopior från V1.2–V1.4 kan inte läsas in i V1.6 (de från V1.5 kan). Från och med V1.6 går kopior från de två senaste versionerna alltid att läsa in, och det kontrolleras automatiskt inför varje ny version.
- Inför uppladdningen: hela koden genomgången och uppstädad, och fyra nya testsviter som inte fanns förut – "apan" (slumpmässiga tryck, svep och inmatning i en minut, allt ska hänga ihop efteråt), avbrottstestet (appen dödas mitt i en sparning, en radering, en PIN-ändring eller en inläsning och startas igen – inget får gå sönder), startmätningen (storlek och starttid med budgetar) och en kontroll av att alla texter i appen är svenska.

**Fixat**
- Efter låsning låg uppdragsnamn, kontrollantens namn och grupp- och kategorinamn från en export kvar i minnet. Nu töms allt.
- Ett objekt som visats på flera platser i V1.5 får efter flytten rätt nummer på varje plats, även om den gamla lagringen innehöll dubbletter eller trasiga bildhänvisningar.
- Checklistans knappar Placera/Flytta och Ta bort lägger sig under texten på smala skärmar, så att ett långt ord ("brandcellsgränsen") inte bryts mitt i.
- Knappen Ta emot fil under Samarbeta såg ut som en rubrik i versaler; nu en vanlig knapp. Inbjudningskoden håller sig på en rad även med stor text.
- Mappsymbolen för Uppdragsinställningar fyller sin knapp lika mycket som plansymbolen (den var något liten).
- Säkerhetskopiera alla och Läs in fil på startsidan får var sin rad på telefoner (de delade rad och "Säkerhetskopiera alla" bröts på två rader).
- "Säkerhetskopiera" bröts mitt i ordet på smala skärmar.
- Rubriken "Uppdragsinställningar" bröts på två rader på smala skärmar (med stor text krymper rubriken lite i stället).

---

## V1.5 (2026-11-05)

Samlar V1.4.1–V1.4.18.

**Nytt**
- **Grupper.** Varje objekt tillhör en grupp (Brister och Noteringar från början, eller egna). Gruppen ger objektets färg på ritningen och blir ett eget avsnitt i protokollet. En förvald grupp för nya objekt väljs genom att hålla inne en grupp, eller under Uppdragsinställningar. Objekt kan också vara utan grupp.
- **Kategorier** är egna och valfria (till exempel Utrymningsväg) och färgar numren på exportens översiktsritningar.
- **Symbolförteckning** under varje översiktsritning: kategorierna, skyltarna som används, anteckningar och "Kompletterat på plats – saknas i ritningsunderlaget".
- **Fem nya ISO 7010-skyltar:** Återsamlingsplats, Utrymningsfönster med stege, Räddningsfönster, Utrymningsstege och Utrymningshiss, samt Utrymningsfönster. Tillgänglighetsanpassad vägledande markering, vit och efterlysande. Skyltarna sorterade efter färg.
- **Sparade mätningar** i Mät, med namn, exporterade på en egen översiktsritning med "Exportera med mätningar".
- **Täta objekt visas som prickar.** I en klunga behåller ungefär varannan markör sitt nummer och resten visas som små prickar i gruppens färg. Prickarna följer med när du zoomar och får tillbaka numret när det finns plats. Kan stängas av under Inställningar → Ritningen.
- **Runda knappar i marginalen** nertill, där tummen når dem: objektlistan, Uppdragsinställningar, Planinställningar, ISO, Mät och pennan. Till vänster eller höger efter vilken hand du håller telefonen i (Inställningar → Ritverktygen). Knapparna tonas ner medan ritningen flyttas.
- Pappersformatet "Annat" med egna mått.
- Säkerhetskopian är en vanlig zip-fil med uppgifterna som JSON och ritningar och foton som filer, så den kan öppnas utan appen. Snabbtexterna och kontrollantens namn följer med.
- Appen tål telefonens textstorlek upp till 150 % utan att något klipps.
- Fotons EXIF-data (position, telefonmodell) tas bort när de läses in. Bilder över 260 megapixel nekas.
- Med PIN-kod på hålls flera öppna flikar i samma webbläsare i takt: låses en, låses alla.
- Alla tryckytor är minst 44 px, och alla rutor har namn för skärmläsare.

**Ändrat**
- Exportvalet "Endast brister på översikt" ersatt av "Symboler visas på", med en ruta per grupp. Exportvalet heter "Redigerbara symboler".
- Sidhuvudet i protokollet säger "Platsbesök" och datum för alla uppdragstyper.
- "Mer" heter Uppdragsinställningar, och "Ändra ▾" på planfliken heter Planinställningar.
- Inget ritverktyg är förvalt, så det som redan är ritat kan plockas upp direkt.
- Exportens bilder packas vid sidan av huvudtråden, och numreringen på översikten placeras 6–8 gånger snabbare.

**Fixat**
- Svart ruta vid symbolkolumnen och svart vald anteckning i mörkt läge.
- Kamerans tillfälliga fil på Android raderas efter fotot.
- Appen säger tydligt ifrån när lagringen är full.
- Webbversionen uppdaterar sig även när webbläsaren har en egen kopia av filerna.
- Text på en kategoris färg är svart eller vit, det som läses bäst.

---

## V1.4 (2026-11-03)

Samlar V1.3.2–V1.3.14.

**Nytt**
- **Symbolverktyget (ISO).** ISO 7010-skyltar på ritningen: handbrandsläckare, inomhusbrandpost, brandlarmsknapp, utrymningsplats och vägledande markeringar uppåt, neråt, åt vänster och åt höger. Symbolerna är 7,5 mm på ritningens papper; pappersformatet läses från PDF:en eller väljs när ritningen läggs in.
- **Anteckning med hänvisningspil:** en gul ruta med text och en blå pil till platsen den gäller.
- **Redigerbart i Bluebeam och Acrobat:** symbolerna och anteckningarna ligger som markeringar i PDF:en och kan flyttas, ändras och få ny text.
- Med symboler blir det två översiktsritningar i PDF:en: en med bara symbolerna och en med bristerna ovanpå (eller bara bristerna, med valet "Endast brister på översikt").
- Excel har ett blad med antal av varje symbol.
- **Förhandsvisning:** översiktsritningarna visas medan du väljer vad som ska med, och den färdiga filen kan bläddras igenom sida för sida innan du sparar.
- **Ritverktygen som symboler i en kolumn** i vänsterkanten. Tryck på ett verktyg igen för att lägga ifrån dig det. Håll inne något du ritat för att lyfta och flytta det, dra i en ände för att ändra längden.
- **Mät** har en egen knapp ovanför pennan och visar med en decimal, i km från 1 000 m.
- Stora exporter delas i flera PDF- och Word-filer (2 000 objekt per fil).
- En mätare under Inställningar visar hur mycket lagring varje uppdrag tar.
- Lägesbilderna i protokollet visas utan symboler.

**Ändrat**
- Inställningarna med varje förklaring direkt under sin inställning, och PIN-koden flyttad från startsidan till Inställningar.
- Startsidan: "+ Nytt uppdrag" centrerat på breda skärmar, "Obj." som kortform, grön bock i stället för hänglås på statuskortet.
- Medan ett verktyg är ute visas bara dess egen knapp.
- I webbversionen i Claude visas det som bara den installerade appen kan som dämpade platshållare ("Endast i appen").

---

## V1.3.1 (2026-11-01)

**Fixat**
- Att ta eller välja ett foto och spara objektet går snabbt även med mycket stora kamerabilder: kameran lämnar över högst 2 560 px, och nya foton förminskas i bakgrunden så fort de lagts till.

**Ändrat**
- Appen säger "objekt" överallt där det stod "punkt": objektlistan, underobjekt, "Välj flera objekt".

---

## V1.3 (2026-11-01)

Samlar V1.2.4–V1.2.20.

**Nytt**
- **Lösenord som alternativ till PIN-kod**, med styrkemätare. Kontrollantens namn sparas krypterat.
- **Mer** är en meny med sidor: Uppdragsinformation, Kategorier, Snabbtexter samt Säkerhetskopia och radering.
- Före exporten visas det som saknas (objekt utan foto eller beskrivning) överst i Exportera, med en väg rakt dit.
- Håll inne ett uppdrag på startsidan för Redigera eller Radera. Svep in från kanten för att öppna objektlistan.
- Sortering av uppdragen på "Senaste". "Visa tips" kan stängas av.
- Ritverktygens Ångra står bredvid "Avsluta linjen" och backar ett steg i taget, även efter att verktygen stängts och öppnats igen.
- Skala och kalibrering mot en känd längd bland ritverktygen, så måtten visas i meter. Inställningen "Spara foton i mobilen".
- "Ladda ner V… för Android" under Inställningar i webbversionen: en vanlig länk till APK-filen i samma version på GitHub. Appen hämtar eller skickar fortfarande ingenting själv.

**Ändrat**
- Samma ord överallt: uppdrag, plan, datum, uppdragsinformation, lägesbilder, radera.
- En enda "Är du säker?"-ruta för allt som raderar, med lika breda knappar.
- Inga zoomknappar – nyp för att zooma. Tydligare planflikar. Svep mellan plan borttaget.
- Ett typsnitt och en liten skala av textstorlekar överallt. Mjuka övergångar mellan startsidan och ritningen, som kan stängas av ("App-animeringar").
- Meddelanden visas i nedre delen av skärmen. Snyggare menyer med lika breda knappar.

**Fixat**
- Objektlistan hoppade tillbaka när man rullade i den, och den sista raden låg gömd under Exportera-knappen.
- Texten "null" kunde dyka upp över ritningen när dagens tips visats.
- Tillståndet hålls ihop vid parallellt arbete, och fel loggas och visas i stället för att sväljas tyst (Fellogg).

---

## V1.2.3 (2026-10-31)

**Nytt**
- GitHub bygger även en AAB-fil för Google Play, vid sidan av APK-filen.

## V1.2.1 (2026-10-31)

**Fixat**
- Arbetsflödet som bygger Android-appen hos GitHub.

## V1.2 (2026-10-31)

**Nytt**
- **Android-appen.** Byggs automatiskt av GitHub varje gång koden laddas upp. Egen lagring på telefonen och ingen behörighet att använda internet. Exporter och säkerhetskopior sparas i Dokument/PlanPin, kamerafoton kopieras till Bilder/PlanPin, "Maila / dela" öppnar Androids delningsmeny.
- Webbappen fungerar som förut och uppdaterar sig själv.

---

## V1.1 och tidigare

Webbappen på GitHub Pages: tre uppdragstyper (Inventering med prioritering, Utförandekontroll med kontrollpunkter enligt BFS 2024:7, Anteckningar utan ritning), ritning som PDF eller bild, numrerade punkter med underpunkter, foto med markering i bilden, beskrivning med snabbtexter, kategorier med färger, flera plan, ritverktyg (väggar, dörrar, fönster, sudd, mätning), punktlista med sök och filter, export till PDF, Word och Excel med lägesbilder, PIN-kod med AES-256-kryptering, krypterade säkerhetskopior, ljust och mörkt läge, fungerar utan uppkoppling.
