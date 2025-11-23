package concorso;

public class RegolaPopolarita implements RegolaValutazione {
    @Override
    public void assegnaPunti(Foto foto, Evento evento, Concorso concorso) {
        if (evento.getTipo() == Evento.TipoEvento.LIKE) {
            // ogni like vale 1 punto
            foto.getAutore().aggiungiPunti(evento.getValore());
        } else if (evento.getTipo() == Evento.TipoEvento.PENALITA) {
            foto.getAutore().aggiungiPunti(-evento.getValore());
        }
    }
}
