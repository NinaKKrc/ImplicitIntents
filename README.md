# ImplicitIntents – Naloga 6

## Opis naloge

Aplikacija ImplicitIntents je izdelana v Android Studiu z uporabo Jave in XML. Namen naloge je odpiranje spletne strani, prikaz lokacije in deljenje besedila z implicitnimi nameni.

## Delovanje aplikacije

- **MainActivity** prikazuje tri vnosna polja in tri gumbe.
- **Open Website** odpre spletno stran v brskalniku.
- **Open Location** prikaže vneseno lokacijo na zemljevidu.
- **Share This Text** omogoča deljenje vnesenega besedila.
- **Intent.ACTION_VIEW** in **Uri** omogočata odpiranje spletne strani in lokacije.
- **resolveActivity()** preveri, ali obstaja ustrezna aplikacija.
- **ShareCompat.IntentBuilder** omogoča deljenje besedila s tipom `text/plain`.
- **intent-filter** omogoča sprejem povezave, ki se prikaže v **TextView**.

## Uporabljene tehnologije

- Android Studio
- Java
- XML
## Odgovori na vprašanja

1. **b** – Določimo dejanje, ne pa točno določene aktivnosti ali aplikacije.
2. **c** – `Intent.ACTION_VIEW`.
3. **b** – `Uri.parse("geo:0,0?q=" + loc)`.
4. **a** – Preverimo, ali obstaja aktivnost, ki zna obdelati namen.
5. **b** – `text/plain`.
6. **a** – `ShareCompat.IntentBuilder`.
7. **a** – Akcija `VIEW`, kategoriji `DEFAULT` in `BROWSABLE`, shema `http` ter gostitelj `developer.android.com`.
8. **a** – Z `getIntent().getData()` pridobimo URI in ga prikažemo v `TextView`.

## Končni izdelek

