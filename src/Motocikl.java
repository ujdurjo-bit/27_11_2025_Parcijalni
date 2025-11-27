public class Motocikl extends Vozilo {
    private String tipMotora;

    public Motocikl(String registarskiBroj, String markaVozila, int godinaProizvodnje, String tipMotora)
            throws NeispravniPodaciException {
        super(registarskiBroj, markaVozila, godinaProizvodnje);

        if (tipMotora == null || tipMotora.isEmpty()) {
            throw new NeispravniPodaciException("Tip motora je obavezan!");
        }

        this.tipMotora = tipMotora;
    }

    public String getTipMotora() { return tipMotora; }

    @Override
    public void prikaziPodatke() {
        System.out.println("Motocikl: " + getMarkaVozila() + ", registarski broj " + getRegistarskiBroj() + ", godina proizvodnje: " + getGodinaProizvodnje() + ", tip motora: " + tipMotora);
    }

    @Override
    public String toString() {
        return  "Motocikl: " + getMarkaVozila() + ", registarski broj " + getRegistarskiBroj() + ", godina proizvodnje: " + getGodinaProizvodnje() + ", tip motora: " + tipMotora;
    }
}