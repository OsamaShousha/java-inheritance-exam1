

## "Java – Djur och arv"

## 1. Beskrivning av programmet

Det här projektet är en Java-applikation där användaren kan skapa olika djur: `Dog`, `Cat` och `Rabbit`.

Programmet använder objektorienterad programmering (OOP), framför allt:

- Arv (Inheritance)
- Inkapsling (Encapsulation)
- Abstraktion (Abstraction)
- Polymorfism (Polymorphism)
- Konstruktorer (Constructors)
- Metodöverskuggning (Method Overriding)

Syftet är att återanvända gemensam kod och göra programmet enkelt att utöka med nya djursorter.

## 2. Superklassen Animal

`Animal` är en abstrakt superklass som innehåller de egenskaper och metoder som är gemensamma för alla djur.

Klassen innehåller:

- `name` – djurets namn
- `age` – djurets ålder
- Konstruktorer för att initiera objektets gemensamma egenskaper
- Getter- och settermetoder
- Validering av namn och ålder
- Den abstrakta metoden `toString()`

Superklassen är abstrakt eftersom jag inte vill skapa ett generellt djur direkt. Jag vill i stället skapa konkreta djur som ärver från `Animal`.

Den abstrakta metoden `toString()` ligger i superklassen eftersom alla djur ska kunna beskrivas, men varje djursort behöver sin egen implementation.

## 3. Subklasserna

### Dog

`Dog` är en subklass som ärver från `Animal`.

Den har den egna egenskapen:

- `ownerName` – hundens ägare

Konstruktorn använder `super(name, age)` för att initiera de gemensamma egenskaperna från superklassen.

Hundens egen egenskap hanteras genom en settermetod.

### Cat

`Cat` är en subklass som ärver från `Animal`.

Den har den egna egenskapen:

- `isVaccinated` – visar om katten är vaccinerad

Konstruktorn använder `super(name, age)` och initierar sedan kattens specifika egenskap.

### Rabbit

`Rabbit` är en subklass som ärver från `Animal`.

Den har den egna egenskapen:

- `color` – kaninens färg

Konstruktorn använder `super(name, age)` för att återanvända superklassens konstruktor.

Varje subklass implementerar den abstrakta metoden `toString()` med `@Override`.

## 4. Ny sort

Jag har lagt till subklassen `Rabbit`, som ärver från den abstrakta superklassen `Animal`.

I `Rabbit` har jag:

- Skapat en egen konstruktor med `super(name, age)`
- Lagt till det privata fältet `color`
- Skapat getter- och settermetoder
- Implementerat den abstrakta metoden `toString()` med `@Override`

I `Main` lade jag till raderna som skapar ett objekt av den nya subklassen och skickar objektet till den befintliga metoden som tar emot `Animal`.

Jag behövde inte ändra den befintliga metoden eftersom den använder polymorfism. Java anropar automatiskt den implementation av `toString()` som tillhör objektets faktiska klass.

Det innebär att programmet kan utökas med fler djursorter utan att den gemensamma metoden behöver ändras.

### Statiska variabler (`static`)

En statisk variabel tillhör klassen och inte ett enskilt objekt. Det betyder att alla objekt av samma klass delar på samma statiska variabel.

En statisk variabel skapas och initieras när klassen laddas av JVM (Java Virtual Machine). Den lagras i klassens runtime-data, inte separat i varje objekt.

**Skillnaden mellan statiska variabler och instansvariabler:**

- `static`: Tillhör klassen och delas av alla objekt.
- Instansvariabel: Tillhör ett specifikt objekt. Varje objekt har sitt eget värde.

I min kod använder jag exempelvis:

```java
public static final int MIN_AGE = 0;
public static final int MAX_AGE = 50;
public static final String DEFAULT_NAME = "Unknown";
```

Dessa konstanter är gemensamma för alla objekt av klassen `Animal`. Eftersom de är `static` behöver jag inte skapa ett objekt för att komma åt dem. Eftersom de också är `final` kan deras värden inte ändras efter initieringen.

## 5. Inkapsling och validering

Jag har gjort instansvariablerna `private` för att skydda objektets data.

I stället för att komma åt fälten direkt använder jag getter- och settermetoder.(kontrollerad  åtkomst)

Settermetoderna innehåller validering:

- Namnet får inte vara `null` eller tomt.
- Åldern måste vara större än eller lika med `MIN_AGE` och mindre än eller lika med `MAX_AGE`.
- Djurspecifika egenskaper hanteras i respektive subklass.

På detta sätt kontrolleras data innan de lagras i objektet.

## 6. Polymorfism

Polymorfism innebär att en referens av typen `Animal` kan referera till objekt av olika subklasser, exempelvis `Dog`, `Cat` och `Rabbit`.

Eftersom alla dessa klasser ärver från `Animal` kan de behandlas på ett gemensamt sätt.

När metoden `toString()` anropas använder Java den implementation som finns i objektets faktiska klass.

Det gör att jag kan lägga till nya djursorter utan att ändra den gemensamma logiken.(Det gör koden mer flexibel, återanvändbar och lättare att underhålla.)

## 7. Sammanfattning

Projektet visar hur objektorienterad programmering kan användas för att skapa en tydlig och återanvändbar struktur.

Superklassen innehåller gemensamma egenskaper och regler, medan subklasserna innehåller egenskaper och beteenden som är specifika för varje djursort.

Genom arv, abstraktion och polymorfism blir programmet enklare att underhålla och utöka.

### 1. Hjälpmedel

Under arbetet använde jag följande hjälpmedel:

- **ChatGPT:** För att få förklaringar av Java och OOP, särskilt arv, polymorfism, inkapsling, `static` och `super`.
- **Google Gemini:** För att få alternativa förklaringar, diskutera lösningar och kontrollera min förståelse.
- **O'Reilly:**"https://www.oreilly.com/search/?q=java&rows=50" För att läsa Java-relaterad kurslitteratur och fördjupa mina kunskaper inom Java.

**Vad hjälpte mig mest?**

AI-verktygen hjälpte mig mest genom att förklara svåra koncept på ett enklare sätt och ge exempel. O'Reilly hjälpte mig att fördjupa mina teoretiska kunskaper.

**Vad ändrade jag i AI-förslagen?**

Jag använde inte AI-förslagen direkt utan att förstå dem. Jag gick igenom koden, anpassade lösningarna efter uppgiftens krav och skrev om delar för att passa min egen kodstruktur. Jag testade också koden själv för att kontrollera att den fungerade och att jag förstod hur den fungerade.

