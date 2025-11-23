package concorso;
import java.io.Serializable;

public abstract class Partecipante implements Serializable {
    private String id;
    private int punteggioTotale;

    public Partecipante(String id) {
        this.id = id;
        this.punteggioTotale = 0;
    }

    public String getId() {
        return id;
    }

    public int getPunteggioTotale() {
        return punteggioTotale;
    }

    public void aggiungiPunti(int punti) {
        punteggioTotale += punti;
    }

    public abstract void mostraInfo();
}
