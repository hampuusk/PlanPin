# PlanPin

**Numrerade objekt på ritningar, med foton och beskrivning, och ett färdigt protokoll i PDF, Word eller Excel.**

PlanPin är gjord för besiktningar, inventeringar och kontroller på plats. Du öppnar ritningen i telefonen, trycker där något ska noteras, tar ett foto och skriver vad det gäller. När du är klar exporterar du protokollet direkt från telefonen.

<p>
  <img src="docs/bild-start.png" width="200" alt="Startsidan med uppdragen">
  <img src="docs/bild-ritning.png" width="200" alt="Ritning med numrerade objekt och objektlistan">
  <img src="docs/bild-objekt.png" width="200" alt="Ett objekt med foto, kategori och beskrivning">
  <img src="docs/bild-export.png" width="200" alt="Exportera med det som saknas överst">
</p>

## Funktioner

**Uppdrag och ritningar**
- Två typer av uppdrag: **Platsbesök** (med prioritering) och **Utförandekontroll** (objekttyper med kontrollpunkter enligt BFS 2024:7). Båda kan påbörjas utan underlag och få ett underlag senare.
- Ritningar med en PDF eller en bild som underlag. En PDF med flera sidor kan läggas in som en ritning per sida.
- Flera ritningar i samma uppdrag, i flikar som visar antalet objekt. En flik kan ha flera ritningar – till exempel ett hus med sina våningsplan – som du byter mellan i raden under fliken.
- Sortering av uppdragen efter senast använda, datum, namn eller typ.

**Objekt**
- Tryck på ritningen för att sätta ett objekt. Objekten numreras automatiskt och får nya nummer om något raderas.
- Håll inne ett objekt och dra för att flytta det. Ett förstoringsglas visar exakt var det hamnar.
- **+ Objekt** i objektslistan lägger till ett objekt utan att trycka på ritningen. Ett objekt kan följa numreringen eller vara **generellt**: utan nummer och utan markering på ritningen, överst i tabellen med "Generellt" i nummerkolumnen.
- Foton från kameran eller bildalbumet, högst 10 per objekt, med markering direkt i fotot: pil, ring och penna i rött, och vridning. I Android-appen låter telefonens bildväljare dig inte markera fler än det finns plats för.
- Beskrivning med snabbtexter och förslag från tidigare objekt.
- Grupper (till exempel Brister och Noteringar, eller egna) som ger objekten deras färg på ritningen och blir egna avsnitt i protokollet (en förvald grupp för nya objekt, eller ingen), och egna kategorier med färger (till exempel Utrymningsväg). Prioritet 1–3.
- **Lägesbild:** ett utsnitt av ritningen runt objektet följer med i protokollet.

**Checklista**
- En egen lista med det du ska titta på vid platsbesöket, under Uppdragsinställningar. Bocka av punkterna medan du går runt.
- Checkpunkter kan placeras på ritningen före besöket. Tryck på en på plats så står det vad den gäller. Är det bra eller åtgärdat trycker du på Åtgärdad/godkänd (en beskrivning och foton kan följa med); annars fyller du i den som ett vanligt objekt.
- När du trycker på Exportera visas checklistan först, så att du ser att du har kollat allt. De åtgärdade/godkända checkpunkterna står sist i exporten i en egen tabell (i Excel på ett eget blad), och ett objekt som kom från en checkpunkt börjar sin beskrivning med "Checkpunkt: …".

**Objektlistan**
- Visas bredvid ritningen. Öppnas med listknappen i marginalen.
- Sök på nummer eller text och filtrera på grupp och kategori, på en ritning eller alla.
- Välj flera objekt för att byta grupp, kategori eller prioritet, eller radera dem samtidigt.

**Ritverktyg**
- Rita väggar, dörrar och fönster och sudda bort det som inte stämmer. Verktygen är symboler i en kolumn i vänsterkanten. Inget verktyg är förvalt, så det som redan är ritat kan plockas upp direkt.
- Håll inne något du ritat för att lyfta och flytta det, eller dra i en ände för att ändra längden.
- **Mät** längder och sträckor, med en decimal och i km från 1 000 m. Ange skala eller kalibrera mot en känd längd. En mätning kan sparas med ett namn, till exempel ett gångavstånd. De sparade mätningarna syns bara i Mät och kan exporteras på en egen översiktsritning.
- Ångra ett steg i taget. Ändringarna kan visas i blått i protokollet.

**Symbolverktyget (verktygslådan)**
- ISO 7010-skyltar på ritningen: handbrandsläckare, inomhusbrandpost, brandlarmsknapp, utrymningsplats, återsamlingsplats, utrymningsfönster, utrymningsfönster med stege, räddningsfönster, utrymningsstege, utrymningshiss och vägledande markeringar uppåt, neråt, åt vänster, åt höger och snett (45°), även tillgänglighetsanpassad väg för utrymning, både vita och efterlysande (gula). Skyltarna ligger sorterade efter färg, med de vägledande markeringarna i följd.
- Symbolerna är 7,5 mm (markeringarna 7,5 × 3,75 mm) på ritningens papper, gånger symbolstorleken som följer pappersformatet (A1 ×2) eller väljs per ritning. Pappersformatet läses från PDF:en. En bild har inget pappersformat: symbolerna ritas då som på ett A3, och skalan sätts genom att kalibrera med en känd längd.
- Skyltarna kan vridas fritt med en knopp, och få en **hänvisningslinje** med prick så att skylten kan stå en bit från det den visar.
- Två grupper i verktyget: **Symboler** och **Områden**. Under Områden finns **Brandcellsgräns** (klass och tid, färg efter tiden), **brandteknisk klass för dörrar och fönster**, och **färgade områden**: Utrymningsväg, Nödbelysning, Utrymningsväg med nödbelysning (överstrykning som inte täcker ritningens linjer) och Ej inventerat (röda diagonala linjer). Ett område ritas som en ruta eller punkt för punkt.
- **Anteckning med hänvisningspil:** en gul ruta med text i 10 pt och en blå pil till platsen den gäller. I Bluebeam är rutan och pilen en grupp som flyttas tillsammans.

**Export**
- **PDF:** ett avsnitt per grupp med en översiktsritning för varje ritning och en tabell med nummer, beskrivning, lägesbild och foton. Översiktsritningarna är ritningens egen sida i full storlek (en A1 förblir A1) med objekten och symbolerna utsatta; på dem har numren kategoriernas färger. Symbolerna får en egen översiktsritning, och du väljer vilka gruppers ritningar som också ska visa dem. På varje översiktsritning ligger en ruta i ritningshuvudets stil – översiktens namn, uppdragets uppgifter och en symbolförteckning – där ritningen har plats, oftast i marginalen ovanför ritningshuvudet. Rutan är aldrig bredare än sitt innehåll och står alltid med; inställningen Symbolförteckning styr bara om förteckningen står i den. Har du markerat ritningshuvudet hamnar rutan i dess vänstra kant, och görs så liten som krävs för att rymmas. En tabell fortsätter under den förra när den ryms, och en rad delas aldrig mellan två sidor.
- **Redigerbart i Bluebeam:** allt som lagts på ritningen – symboler, anteckningar, väggar, dörrar, fönster, brandcellsgränser, områden, mätningar och objektens nummer – ligger som markeringar på översiktsritningarna, så de kan flyttas, ändras i storlek, vridas och få ny text i Bluebeam och Acrobat.
- **Word:** samma tabell som redigerbar fil, med översiktsritningarna som separat PDF.
- **Logga:** ladda upp din logga (JPEG, PNG eller SVG) under Inställningar och välj om den ska stå till vänster, i mitten eller till höger. Med Exportera med logga hamnar den i sidhuvudet på tabellsidorna i PDF och Word.
- Stora uppdrag delas upp i flera PDF- eller Word-filer med högst 2 000 objekt per fil, så att exporten fungerar även på telefoner med lite minne.
- **Excel:** en sorterbar lista, för utförandekontroller ett eget blad med alla kontrollpunkter, ett blad med antal av varje symbol, och ett blad med de åtgärdade/godkända checkpunkterna.
- **Förhandsvisning:** översiktsritningarna visas medan du väljer vad som ska med, och den färdiga filen kan bläddras igenom sida för sida innan du sparar den.
- Innan du exporterar visas det som saknas, till exempel objekt utan foto eller beskrivning. Du kan fylla i det eller exportera direkt.

**Samarbeta – två i samma uppdrag, utan server**
- Under Uppdragsinställningar → Samarbeta bjuder du in en medhjälpare. Du som bjuder in är ägare och bestämmer numreringen. Medhjälparen får hela uppdraget som en fil och läser in den med en kod. Koden skannas från din skärm – appen visar kameran som en sökare och läser QR-koden så fort den syns – eller skrivs in.
- **I Android-appen** öppnas filen direkt: tryck på den i filhanteraren, eller välj Dela → PlanPin, så läses den in. Telefonens egen kamera kan också läsa QR-koden och öppna PlanPin med koden ifylld. Fil och kod kan komma i vilken ordning som helst.
- Filerna går åt ett håll i taget: ägaren skickar hela uppdraget (ritningarna med sina underlag, inställningarna och alla objekt med de slutliga numren), medhjälparen skickar sina ändringar – med Quick Share, Bluetooth, mejl eller vad telefonen har i sin dela-meny. Medhjälparens fil innehåller bara det som ändrats sedan förra, med foton. Ett objekt som inte skickats än är märkt "Ej synkad" och ritas fyrkantigt på ritningen; knappen Skicka i ritningsvyn räknar allt som inte är skickat.
- Allt medhjälparen gör följer med: objekt, det som görs med ritverktygen (väggar, dörrar, fönster, sudd, symboler, anteckningar, mätningar, brandcellsgränser och områden) och checkpunkter. En checkpunkt som medhjälparen gjort till ett objekt kommer som objektet.
- När ägaren läser in medhjälparens nya objekt numreras de efter ägarens, i den ordning de gjordes, och ägarens nästa fil ger medhjälparen de slutliga numren. Det medhjälparen lagt till eller ändrat men inte hunnit skicka ligger kvar när ägarens fil läses in.
- **Möjliga dubbletter:** objekt och symboler som medhjälparen lagt nära ägarens (inom 1 m, inställbart), och brandcellsgränser och områden som överlappar ägarens, visas i granskningen. Du bestämmer själv vad som är kvar.
- Ändrar medhjälparen ett av ägarens objekt blir det ett förslag hos ägaren: en streckad ring på ritningen, ett besked när filen läses in, och en granskning som visar vad som skiljer med Godkänn och Avvisa. Medhjälparen kan inte ta bort ägarens objekt eller ritningar; sina egna objekt tar medhjälparen bort som vanligt, och raderingen följer med.
- Detsamma gäller ritningen och checklistan: ändrar eller raderar medhjälparen en markering eller checkpunkt som är ägarens blir det ett förslag, och granskningen visar ritningsbiten före och efter. Att bocka av en checkpunkt går in direkt. Det medhjälparen själv ritat ändrar och raderar medhjälparen fritt.
- Filerna är krypterade med koden (AES-256) och avslöjar ingenting för den som får tag i dem utan koden. Ingenting går via nätet – appen skickar bara filen till dela-menyn.

**Säkerhet och integritet**
- Allt sparas bara på telefonen. Ingenting laddas upp och ingenting skickas någonstans. En mätare under Inställningar visar hur fullt det är – i Android-appen mätt mot telefonens lediga utrymme – och hur mycket lagring varje uppdrag tar, och appen säger tydligt ifrån om lagringen blir full.
- Fotons EXIF-data (position, telefonmodell) tas bort när de läses in, så de följer aldrig med i protokollen. Bilder över 260 megapixel nekas innan de läses in.
- Med PIN-kod eller lösenord på hålls flera öppna flikar i samma webbläsare i takt: låses en, låses alla.
- Lås med PIN-kod eller lösenord. Allt som sparas krypteras då (AES-256), och appen låses efter 30 minuter utan aktivitet.
- Säkerhetskopior är vanliga zip-filer (uppgifterna som JSON, ritningar och foton som filer) som kan läsas in på en annan telefon – och öppnas utan appen om det skulle behövas. De kan krypteras med ett lösenord du väljer. Snabbtexterna och kontrollantens namn följer med i kopian, och ett delat uppdrag fortsätter att vara delat efter inläsningen.
- Android-appen saknar helt behörighet att använda internet. Den har tre behörigheter: kameran (frågas första gången du tar ett foto), vibration (den korta vibrationen när en punkt sätts; ges vid installationen) och, bara på Android 10 och äldre, lagring.
- **Diagnosverktyget** (Inställningar) visar hur appen fungerar på telefonen och börjar med en bedömning i klartext av vad som avviker. Det ser efter att det sparade hänger ihop, hur säkerheten står, hur appen har startat och slutat, och att knappar, texter och meddelanden får plats på just den skärmen – och har en händelselogg över de senaste stegen i appen (knappar, rutor och tryck på ritningen; aldrig texter, namn eller foton) som kan stängas av. Allt stannar på telefonen och följer bara med om du själv kopierar diagnosen. **Självtestet** där kör ett eget testuppdrag genom allt appen kan – också krypteringen, lagringens fart och Samarbeta – och tar sedan bort det.
- Säkerhetskopior och delade uppdrag kan öppnas med Android-appen direkt från filhanteraren. Android känner inte till filsorten, så PlanPin erbjuds för zip-filer och filer av okänd sort; det som inte är en fil från PlanPin avvisas utan att läsas in, och en okrypterad säkerhetskopia läses in först när du har svarat ja.

**Övrigt**
- I en klunga av objekt behåller ungefär varannan markör sitt nummer och resten visas som små prickar i gruppens färg, så att ritningen syns även med många objekt. Prickarna följer med när du zoomar och får tillbaka numret när det finns plats (kan stängas av).
- Ljust och mörkt läge, och sex färgteman att välja mellan under Inställningar → Utseende och layout → Färgtema (ritningen och protokollet påverkas inte). Knappar och symboler anpassar sig efter skärmens storlek. Ritverktygen och objektlistan sitter som runda knappar nertill där tummen når dem, till vänster eller höger efter vilken hand du håller telefonen i (Inställningar → Utseende och layout → Föredragen marginal), och inställningarna för uppdraget och ritningen står i namnraden. Animeringarna kan stängas av.
- Fungerar utan uppkoppling när den väl är öppnad. Vid en uppdatering följer uppdragen med, och säkerhetskopior från de två senaste versionerna går alltid att läsa in.

Vad som är nytt i varje version står i [NYHETER.md](NYHETER.md).

## Kom igång

- **Webbappen** öppnas från repots GitHub Pages-adress. Lägg den på hemskärmen så fungerar den som en vanlig app, även utan uppkoppling.
- **Android-appen** finns under [Releases](../../releases/latest). Den går också att ladda ner från webbappen under **Inställningar → Ladda ner … för Android**.
