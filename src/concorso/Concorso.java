package concorso;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Concorso implements Serializable {
    private String nome;
    private String tema;
    private List<Partecipante> partecipanti;
    private List<Foto> foto;
    private RegolaValutazione regolaValutazione;

    public Concorso(String nome, String tema, RegolaValutazione regola) {
        this.nome = nome;
        this.tema = tema;
        this.regolaValutazione = regola;
        partecipanti = new ArrayList<>();
        foto = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void aggiungiPartecipante(Partecipante p) {
        partecipanti.add(p);
    }

    public void aggiungiFoto(Foto f) {
        foto.add(f);
    }

    public List<Partecipante> getPartecipanti() {
        return partecipanti;
    }

    public List<Foto> getFoto() {
        return foto;
    }

    // registra un evento e aggiorna i punteggi
    public void registraEvento(Foto f, Evento evento) {
        regolaValutazione.assegnaPunti(f, evento, this);
    }

    // classifica ordinata
    public List<Partecipante> getClassifica() {
        List<Partecipante> classifica = new ArrayList<>(partecipanti);
        Collections.sort(classifica, new Comparator<Partecipante>() {
            @Override
            public int compare(Partecipante p1, Partecipante p2) {
                if (p2.getPunteggioTotale() != p1.getPunteggioTotale()) {
                    return p2.getPunteggioTotale() - p1.getPunteggioTotale(); // decrescente
                } else {
                    return p1.getId().compareTo(p2.getId()); // alfabetico
                }
            }
        });
        return classifica;
    }

    public void stampaClassifica() {
        System.out.println("Classifica del concorso \"" + nome + "\":");
        List<Partecipante> classifica = getClassifica();
        for (Partecipante p : classifica) {
            p.mostraInfo();
            System.out.println("----------------------");
        }
    }
}
