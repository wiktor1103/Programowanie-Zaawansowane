import java.io.Serializable;
import java.util.Objects;

public class Osoba implements Serializable {
    private String imie;
    private int indeks;

    public Osoba(String imie, int indeks) {
        this.imie = imie;
        this.indeks = indeks;
    }

    public String getImie() { return imie; }
    public int getIndeks() { return indeks; }

    @Override
    public String toString() {
        return "Osoba{imie='" + imie + "', indeks=" + indeks + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Osoba)) return false;
        Osoba osoba = (Osoba) o;
        return indeks == osoba.indeks && Objects.equals(imie, osoba.imie);
    }

    @Override
    public int hashCode() {
        return Objects.hash(imie, indeks);
    }
}
