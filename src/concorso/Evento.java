package concorso;

import java.io.Serializable;

public class Evento implements Serializable {
    public enum TipoEvento {
        LIKE,
        VOTO_GIURIA,
        PENALITA
    }

    private TipoEvento tipo;
    private int valore;

    public Evento(TipoEvento tipo, int valore) {
        this.tipo = tipo;
        this.valore = valore;
    }

    public TipoEvento getTipo() {
        return tipo;
    }

    public int getValore() {
        return valore;
    }
}
