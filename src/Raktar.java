// A szükséges importok. A Java automatikusan panaszkodni fog, ha valamelyik hiányzik.
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;


/**
 * TODO: Írd meg ezt az osztályt a feladatleírás alapján!
 * Ez az osztály felel a termékek listájának kezeléséért.
 */
public class Raktar {
    // TODO: Add meg a tulajdonságot (egy Termek-eket tároló ArrayList)!
    private ArrayList<Termek> termekek = new ArrayList<>();

    // TODO: Írd meg a metódusokat (addTermek, listazTermekek, findTermek, mentes, betoltes)!
    public void addTermek(Termek termek){
        termekek.add(termek);
    }

    public void listazTermekek(){
        if (termekek.isEmpty()){
            System.out.println("A raktár üres");
        }else{
            for(Termek termeksor:termekek){
                System.out.println(termeksor.getNev()+" nevű termék készletet: "+termeksor.getKeszletDb()+", ára: "+termeksor.getAr());
            }
        }
    }
    public Termek findTermek(String nev){
        for(Termek hasonlit:termekek){
            if(hasonlit.getNev().equals(nev)){
                return hasonlit;
            }
        }
        return null;



    }
    public void mentesFajlba(String fajlnev){
        try
                (PrintWriter iro = new PrintWriter(new FileWriter(fajlnev))){
            for(Termek ironak:termekek){
                String sor= ironak.getNev()+";"+ironak.getAr()+";"+ironak.getKeszletDb();
                iro.println(sor);
            }
            System.out.println("Sikeres mentés a(z) '" + fajlnev + "' fájlba.");
        }
        catch (IOException e) {
            System.err.println("Hiba történt a fájlba írás során: " + e.getMessage());
        }
    }


    public void betoltesFajlbol(String fajlnev){
        termekek.clear();
        try(BufferedReader olvaso = new BufferedReader(new FileReader(fajlnev))){
            String sor;
            while((sor = olvaso.readLine()) != null){
                String[] termekBetolt = sor.split(";");

                String nev= termekBetolt[0];
                double ar = Double.parseDouble(termekBetolt[1]);
                int keszletDb = Integer.parseInt(termekBetolt[2]);
                Termek termek = new Termek(nev,ar, keszletDb);
                termekek.add(termek);

            }
        } catch (FileNotFoundException e) {
            System.out.println("Nincs mentett fájl, a filmtár üresen indul.");
        } catch (IOException e) {
            System.err.println("Hiba történt a fájl olvasása során: " + e.getMessage());
        }

    }
}
