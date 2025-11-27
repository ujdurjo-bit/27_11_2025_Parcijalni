public abstract class Vozilo {
    private String registarskiBroj;
    private String markaVozila;
    private int godinaProizvodnje;

    public static class NeispravniPodaciException extends Exception {
        public NeispravniPodaciException(String message) {
            super(message);
        }
    }


    public Vozilo(String registarskiBroj, String markaVozila, int godinaProizvodnje) throws NeispravniPodaciException {


        if (registarskiBroj == null || registarskiBroj.isEmpty()) {
            throw new NeispravniPodaciException("Registarski broj je obavezan!");
        }
        if (markaVozila == null || markaVozila.isEmpty()) {
            throw new NeispravniPodaciException("Marka je obavezna!");
        }
        if (godinaProizvodnje < 0) {
            throw new NeispravniPodaciException("Godina ne smije biti negativna!");
        }

        this.registarskiBroj = registarskiBroj;
        this.markaVozila = markaVozila;
        this.godinaProizvodnje = godinaProizvodnje;
    }


    public void setRegistarskiBroj(String registarskiBroj) {
        this.registarskiBroj = registarskiBroj;
    }

    public void setMarkaVozila(String markaVozila) {
        this.markaVozila = markaVozila;
    }

    public void setGodinaProizvodnje(int godinaProizvodnje) {
        this.godinaProizvodnje = godinaProizvodnje;
    }

    public String getRegistarskiBroj() {
        return registarskiBroj;
    }

    public String getMarkaVozila() {
        return markaVozila;
    }

    public int getGodinaProizvodnje() {
        return godinaProizvodnje;
    }

    public void ucitajPodatke(String registarskiBroj, String markaVozila, int godinaProizvodnje) {
        this.registarskiBroj = registarskiBroj;
        this.markaVozila = markaVozila;
        this.godinaProizvodnje = godinaProizvodnje;
    }

    @Override
    public String toString() {
        return "Vozilo{" + "registarskiBroj " + registarskiBroj + '\'' +
                ", markaVozila " + markaVozila + '\'' +
                ", godinaProizvodnje " + godinaProizvodnje +
                '}';
    }

    public abstract void prikaziPodatke();

}

