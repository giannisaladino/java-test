package concorso;

public class Fotografo extends Partecipante {
    private String nickname;
    private String paese;
    private int eta;

    public Fotografo(String id, String nickname, String paese, int eta) {
        super(id);
        this.nickname = nickname;
        this.paese = paese;
        this.eta = eta;
    }

    public String getNickname() {
        return nickname;
    }

    public String getPaese() {
        return paese;
    }

    public int getEta() {
        return eta;
    }

    @Override
    public void mostraInfo() {
        System.out.println("Fotografo: " + nickname + ", Paese: " + paese + ", Età: " + eta + ", Punti: " + getPunteggioTotale());
    }
}
