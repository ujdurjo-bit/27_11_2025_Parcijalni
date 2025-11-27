public class Automobil extends Vozilo {
    private int brojVrata;

    public Automobil(String registarskiBroj, String markaVozila, int godinaProizvodnje, int brojVrata)
            throws NeispravniPodaciException {
        super(registarskiBroj, markaVozila, godinaProizvodnje);

        if (brojVrata <= 0) {
            throw new NeispravniPodaciException("Broj vrata ne smije biti 0 ili negativan!");
        }

        this.brojVrata = brojVrata;
    }

    public int getBrojVrata() { return brojVrata; }



    @Override
    public void prikaziPodatke() {
        System.out.println("Automobil: " + getMarkaVozila() + ", registarski broj: " + getRegistarskiBroj() + ", Godina proizvodnje: " + getGodinaProizvodnje() + ", broj vrata: " + brojVrata);
    }

    @Override
    public String toString() {
        return "Automobil " + getMarkaVozila() + ", registarski broj " + getRegistarskiBroj() + ", godina proizvodnje: " + getGodinaProizvodnje() + ", broj vrata: " + brojVrata;
    }
}