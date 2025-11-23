package concorso;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestoreConcorsi {
    private List<Concorso> concorsi;

    public GestoreConcorsi() {
        concorsi = new ArrayList<>();
    }

    public void aggiungiConcorso(Concorso c) {
        concorsi.add(c);
    }

    public Concorso cercaConcorso(String nome) {
        for (Concorso c : concorsi) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }
        }
        return null;
    }

    public void stampaClassifiche() {
        for (Concorso c : concorsi) {
            c.stampaClassifica();
            System.out.println();
        }
    }

    // salvo tutti i concorsi in file
    public void salvaConcorsi(String directory) throws IOException {
        for (Concorso c : concorsi) {
            String filename = directory + File.separator + c.getNome() + ".dat";
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename));
            oos.writeObject(c);
            oos.close();
        }
    }

    // carico tutti i concorsi dalla directory
    public void caricaConcorsi(String directory) throws IOException, ClassNotFoundException {
        concorsi.clear();
        File dir = new File(directory);
        File[] files = dir.listFiles((d, name) -> name.endsWith(".dat"));

        if (files != null) {
            for (File f : files) {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
                Concorso c = (Concorso) ois.readObject();
                concorsi.add(c);
                ois.close();
            }
        }
    }
}
