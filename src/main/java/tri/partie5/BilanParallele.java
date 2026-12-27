package tri.partie5;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/** Le bilan de la journée, calculé par plusieurs threads (question 20). */
public class BilanParallele {

    /**
     * Coupe le tableau en nbTaches tranches, fait calculer les tranches par un pool de nbThreads threads,
     * puis renvoie le bilan de toutes les tranches ensemble.
     */
    public static Resultat calculer(int[] poids, int nbTaches, int nbThreads)
            throws InterruptedException, ExecutionException {
        ExecutorService pool = Executors.newFixedThreadPool(nbThreads);
        try {
            List<Future<Resultat>> futurs = new ArrayList<>();
            for (int i = 0; i < nbTaches; i++) {
                int debut = (int) ((long) poids.length * i / nbTaches);
                int fin = (int) ((long) poids.length * (i + 1) / nbTaches);
                futurs.add(pool.submit(new Tranche(poids, debut, fin)));
            }
            Resultat bilan = new Resultat(0, 0, 0);
            for (Future<Resultat> f : futurs) {
                bilan = bilan.ajouter(f.get());
            }
            return bilan;
        } finally {
            pool.shutdown();
        }
    }
}
