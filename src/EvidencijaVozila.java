import java.io.*;
import java.util.*;

public class EvidencijaVozila {
    private List<Vozilo> vozila = new ArrayList<>();

    public void dodajVozilo(Vozilo vozilo) {
        vozila.add(vozilo);
    }

    public void prikaziSvaVozila() {
        for (Vozilo v : vozila) {
            v.prikaziPodatke();
        }
    }

    public void spremiPodatke(String datoteka) throws IOException {
        File file = new File(datoteka);

        try (FileWriter writer = new FileWriter(file)) {
            for (Vozilo v : vozila) {
                writer.write(v.toString() + "\n");
            }
        }
    }

    public void ucitajPodatkeIzDatoteke(String datoteka) {
        try {
            File file = new File(datoteka);
            FileReader reader = new FileReader(file);

            int character;
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Greška u učitavanju iz datoteke: " + e.getMessage());
        }
    }
}