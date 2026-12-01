public class Osoba {
    private int id;
    private String imie;
    private String nazwisko;
    private int dzien;
    private int miesiac;
    private int rok;

    public Osoba(int id, String imie, String nazwisko, int dzien, int miesiac, int rok ){
        this.id = id;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.dzien = dzien;
        this.miesiac = miesiac;
        this.rok = rok;
    }

    public int getId() {
        return id;
    }

    public String getImie() {
        return imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public int getDzien() {
        return dzien;
    }

    public int getMiesiac() {
        return miesiac;
    }

    public int getRok() {
        return rok;
    }
}
