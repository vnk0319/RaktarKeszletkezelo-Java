import java.util.Scanner;

public class RaktarApp {

    public static void main(String[] args) {
        final String FAJLNEV = "raktar.csv";
        Scanner olvas = new Scanner(System.in);
        Raktar raktar = new Raktar();

        raktar.betoltesFajlbol(FAJLNEV);

        while(true){
            System.out.println("\n----------Menü----------");
            System.out.println("1. Termékek listázása");
            System.out.println("2. Új termék hozzáadása");
            System.out.println("3. Termék eladása (készlet csökkentése)");
            System.out.println("4. Termék keresése");
            System.out.println("0. Mentés és kilépés"); // JAVÍTVA: A menüpontot 0-ra cseréltem a feladatleírásnak megfelelően.

            String menu=olvas.nextLine();
            switch (menu){
                case "1":
                    raktar.listazTermekek();
                    break;
                case "2":{
                    System.out.println("Kérem a termék nevét!");
                    String nev = olvas.nextLine();

                    // JAVÍTÁS: A számmá alakításokat egy try-catch blokkba tesszük.
                    try {
                        System.out.println("Kérem a termék árát!");
                        // A beolvasott String-et itt, a try blokkon belül alakítjuk át.
                        double ar = Double.parseDouble(olvas.nextLine());

                        System.out.println("Kérem a termék nyitókészletét!");
                        int keszletDb = Integer.parseInt(olvas.nextLine());

                        Termek termek = new Termek(nev,ar,keszletDb);
                        raktar.addTermek(termek);
                        System.out.println("'" + nev + "' sikeresen hozzáadva a raktárhoz.");

                    } catch (NumberFormatException e) {
                        // Ha a Double.parseDouble vagy az Integer.parseInt hibát dob
                        // (mert a felhasználó nem számot írt be), akkor ez a blokk fut le.
                        System.err.println("Hiba: Az árnak és a készletnek érvényes számnak kell lennie!");
                    }
                    break;
                }
                case "3":{
                    System.out.println("Kérem a termék nevét!");
                    String nev = olvas.nextLine();

                    // A keresést elvégezzük a try-catch blokkon kívül.
                    Termek elad = raktar.findTermek(nev);

                    if(elad != null){
                        // JAVÍTÁS: A darabszám beolvasását és feldolgozását is try-catch blokkba tesszük.
                        try {
                            System.out.println("Kérem az eladni kívánt mennyiséget!");
                            int ertekesit = Integer.parseInt(olvas.nextLine());

                            if((elad.getKeszletDb() - ertekesit) >= 0){
                                elad.setKeszletDb(elad.getKeszletDb() - ertekesit);
                                System.out.println("Sikeres eladás! Új készlet: " + elad.getKeszletDb());
                            } else {
                                System.out.println("Nincs elég készlet ("+ elad.getKeszletDb() +" db) az értékesítéshez a "+elad.getNev()+" termékből!");
                            }
                        } catch (NumberFormatException e) {
                            System.err.println("Hiba: Az eladni kívánt mennyiségnek érvényes számnak kell lennie!");
                        }
                    } else {
                        System.out.println("Nincs ilyen termék, hogy: "+nev);
                    }
                    break;
                }
                case "4":{
                    System.out.println("Kérem a termék nevét!");
                    String nev = olvas.nextLine();
                    Termek talaltTermek = raktar.findTermek(nev); // A 'elad' név itt zavaró volt, átneveztem.
                    if(talaltTermek != null){
                        // JAVÍTÁS: A kiíratást formázottabbá tettem.
                        System.out.println("Találat: " + talaltTermek.getNev() + ", Ár: " + talaltTermek.getAr() + " Ft, Készlet: " + talaltTermek.getKeszletDb() + " db");
                    }else{
                        System.out.println("Nincs ilyen termék a raktárban.");
                    }
                    break;
                }
                case "0": // JAVÍTVA: A menüpontot 0-ra cseréltem.
                    System.out.println("Mentés...");
                    raktar.mentesFajlba(FAJLNEV);
                    System.out.println("Viszlát!");
                    return;
                default: // Hozzáadtam egy default ágat a hibás menüpontok kezelésére.
                    System.out.println("Érvénytelen menüpont, kérem válasszon a listából!");
                    break;
            }
        }
    }
}

