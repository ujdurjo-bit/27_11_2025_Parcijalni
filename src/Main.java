import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        EvidencijaVozila evidencija = new EvidencijaVozila();

        try {
            Automobil auto1 = new Automobil("DU-123-DU", "Volkswagen", 2001, 5);
            Automobil auto2 = new Automobil("ZG-456-ZG", "Toyota", 2019, 3);
            Motocikl motor1 = new Motocikl("ST-789-ST", "Piaggio", 2021, "spori");
            Motocikl motor2 = new Motocikl("MA-012-MA", "Kawasaki", 2023, "brzi");

//             Automobil greškaReg  = new Automobil("", "Yugo", 1945, 5);
//             Motocikl greškaGod = new Motocikl("MA-012-MA", "Kawasaki", -2023, "jači");

            evidencija.dodajVozilo(auto1);
            evidencija.dodajVozilo(auto2);
            evidencija.dodajVozilo(motor1);
            evidencija.dodajVozilo(motor2);
//            evidencija.dodajVozilo(greškaReg);
//            evidencija.dodajVozilo(greškaGod);


            evidencija.prikaziSvaVozila();
            evidencija.spremiPodatke("vozila.txt");

        } catch (Vozilo.NeispravniPodaciException e) {
            System.out.println("Greška pri evidentiranju vozila: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Pojavila se greška: " + e.getMessage());
        }
    }
}
