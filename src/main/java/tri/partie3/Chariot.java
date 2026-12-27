package tri.partie3;

import java.util.Random;

/** Un chariot déplace des palettes d'un quai à un autre, toute la journée. */
public class Chariot extends Thread {
    private final Quai[] quais;
    private final Random hasard;
    private int deplacements = 0;   // le nombre de palettes déplacées
    private int reculs = 0;         // le nombre d'essais ratés (question 13)

    public Chariot(String nom, Quai[] quais, long graine) {
        super(nom);
        this.quais = quais;
        this.hasard = new Random(graine);
    }

    @Override
    public void run() {
        try {
            while (true) {
                Quai depart = quais[hasard.nextInt(quais.length)];
                Quai arrivee = quais[hasard.nextInt(quais.length)];
                if (depart != arrivee) {
                    Thread.sleep(hasard.nextInt(20));   // le chariot roule jusqu'au quai de départ
                    if (!deplacer(depart, arrivee)) {
                        reculs++;
                        Thread.sleep(hasard.nextInt(10));
                    }
                }
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " : interrompu");
        }
    }

    /** Déplace une palette. Renvoie false si un des deux quais n'a pas pu être réservé. */
    private boolean deplacer(Quai depart, Quai arrivee) throws InterruptedException {
        if (!depart.essayerDeReserver(20)) {
            return false;
        }
        try {
            Thread.sleep(2);              // le chariot se place devant le quai de départ
            if (!arrivee.essayerDeReserver(20)) {
                return false;
            }
            try {
                if (depart.getPalettes() > 0) {
                    Thread.sleep(2);      // le chariot roule jusqu'au quai d'arrivée
                    depart.retirerPalette();
                    arrivee.ajouterPalette();
                    deplacements++;
                }
                return true;
            } finally {
                arrivee.liberer();
            }
        } finally {
            depart.liberer();
        }
    }

    public int getDeplacements() {
        return deplacements;
    }

    public int getReculs() {
        return reculs;
    }
}
