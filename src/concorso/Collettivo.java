package concorso;

import java.util.ArrayList;
import java.util.List;

public class Collettivo extends Partecipante {
    private String nomeGruppo;
    private List<Fotografo> membri;

    public Collettivo(String id, String nomeGruppo) {
        super(id);
        this.nomeGruppo = nomeGruppo;
        membri = new ArrayList<>();
    }

    public String getNomeGruppo() {
        return nomeGruppo;
    }

    public void aggiungiMembro(Fotografo f) {
        membri.add(f);
    }

    public List<Fotografo> getMembri() {
        return membri;
    }

    @Override
    public void mostraInfo() {
        System.out.println("Collettivo: " + nomeGruppo + ", Punti: " + getPunteggioTotale());
        System.out.println("Membri:");
        for (Fotografo f : membri) {
            System.out.println(" - " + f.getNickname());
        }
    }
}
