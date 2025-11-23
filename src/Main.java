import concorso.*;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Fotografo f1 = new Fotografo("F001", "FrancescoFoto", "Italia", 30);
        Fotografo f2 = new Fotografo("F002", "Giaski", "Belgio", 28);

        Collettivo c1 = new Collettivo("C001", "FotografiCasuali");
        c1.aggiungiMembro(f1);
        c1.aggiungiMembro(f2);

        RegolaValutazione regola = new RegolaPopolarita();
        Concorso concorso = new Concorso("ConcorsoFoto2025", "Paesaggi", regola);

        concorso.aggiungiPartecipante(f1);
        concorso.aggiungiPartecipante(f2);
        concorso.aggiungiPartecipante(c1);

        Foto foto1 = new Foto("P001", "Colline innevate", "Paesaggi", "Bellissimo panorama innevato", LocalDate.now(), f1);
        Foto foto2 = new Foto("P002", "Mare dopo la città", "Paesaggi", "Scatto urbano con il mare dietro", LocalDate.now(), c1);

        concorso.aggiungiFoto(foto1);
        concorso.aggiungiFoto(foto2);

        concorso.registraEvento(foto1, new Evento(Evento.TipoEvento.LIKE, 17));
        concorso.registraEvento(foto2, new Evento(Evento.TipoEvento.LIKE, 11));
        concorso.registraEvento(foto1, new Evento(Evento.TipoEvento.PENALITA, 5));

        concorso.stampaClassifica();

        GestoreConcorsi gestore = new GestoreConcorsi();
        gestore.aggiungiConcorso(concorso);
        gestore.stampaClassifiche();
    }
}
