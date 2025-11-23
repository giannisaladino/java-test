package concorso;

public class RegolaGiuria implements RegolaValutazione {
    @Override
    public void assegnaPunti(Foto foto, Evento evento, Concorso concorso) {
        if (evento.getTipo() == Evento.TipoEvento.VOTO_GIURIA) {

            foto.getAutore().aggiungiPunti(evento.getValore() * 10);
        } else if (evento.getTipo() == Evento.TipoEvento.PENALITA) {
            foto.getAutore().aggiungiPunti(-evento.getValore());
        }
    }
}
