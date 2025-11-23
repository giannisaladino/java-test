package concorso;

public class RegolaMista implements RegolaValutazione {
    private RegolaPopolarita popolarita = new RegolaPopolarita();
    private RegolaGiuria giuria = new RegolaGiuria();

    @Override
    public void assegnaPunti(Foto foto, Evento evento, Concorso concorso) {
        if (evento.getTipo() == Evento.TipoEvento.LIKE) {
            popolarita.assegnaPunti(foto, evento, concorso);
        } else if (evento.getTipo() == Evento.TipoEvento.VOTO_GIURIA) {
            giuria.assegnaPunti(foto, evento, concorso);
        } else if (evento.getTipo() == Evento.TipoEvento.PENALITA) {
            // applico la penalità da entrambe le regole
            foto.getAutore().aggiungiPunti(-evento.getValore());
        }
    }
}

