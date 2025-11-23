package concorso;

import java.io.Serializable;
import java.time.LocalDate;

public class Foto implements Serializable {
    private String codice;  // codice univoco
    private String titolo;
    private String categoria;
    private String descrizione;
    private LocalDate dataInvio;
    private Partecipante autore;

    public Foto(String codice, String titolo, String categoria, String descrizione, LocalDate dataInvio, Partecipante autore) {
        this.codice = codice;
        this.titolo = titolo;
        this.categoria = categoria;
        this.descrizione = descrizione;
        this.dataInvio = dataInvio;
        this.autore = autore;
    }

    public String getCodice() {
        return codice;
    }

    public String getTitolo() {
        return titolo;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public LocalDate getDataInvio() {
        return dataInvio;
    }

    public Partecipante getAutore() {
        return autore;
    }

    public void mostraInfo() {
        System.out.println("Foto: " + titolo + " (" + categoria + "), Codice: " + codice);
        System.out.println("Descrizione: " + descrizione);
        System.out.println("Data invio: " + dataInvio);
        System.out.println("Autore: " + autore.getId());
    }
}
