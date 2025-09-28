/**
 * Ez az osztály egyetlen raktári terméket reprezentál.
 */
public class Termek {

    private String nev;
    // JAVÍTÁS: Általában 'double'-t használunk pénzösszegekre a nagyobb pontosság miatt.
    private double ar;
    // JAVÍTÁS: A darabszám egész szám, ezért az 'int' a megfelelő típus,
    // és a 'keszletDb' név beszédesebb, mint a 'db'.
    private int keszletDb;

    /**
     * --- A TE EREDETI MEGOLDÁSOD ---
     * public Termek(String nev, float ar, float db){
     * this.nev = nev;
     * this.ar = ar;
     * this.db = db;
     * }
     */
    // --- A JAVÍTOTT KONSTRUKTOR ---
    public Termek(String nev, double ar, int keszletDb){
        this.nev = nev;
        this.ar = ar;
        this.keszletDb = keszletDb;
    }

    // --- GETTEREK (Ezek tökéletesek voltak a te logikád szerint!) ---
    public String getNev(){
        return this.nev;
    }

    public double getAr(){
        return this.ar;
    }

    public int getKeszletDb(){
        return this.keszletDb;
    }

    // --- SETTER (Ez a metódus hiányzott a kódodból) ---
    /**
     * Beállítja a termék készleten lévő darabszámát.
     * @param ujKeszletDb Az új darabszám.
     */
    public void setKeszletDb(int ujKeszletDb) {
        this.keszletDb = ujKeszletDb;
    }
}

