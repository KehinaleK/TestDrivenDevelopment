import java.util.Dictionary;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

public class Yatzy {

    public static void main(String[] args) {
        Yatzy yatzy = new Yatzy();
        
        int[] desValides = {1,3,6,4,2};

        yatzy.valeurDes(desValides);
        yatzy.verifScopeValeur(desValides);
        yatzy.chance(desValides);
        
    }

    // définir le dés
    
    /* créer une instance seulement si le lancé est bon */
    public void valeurDes(int[] valeurs){
        if (valeurs.length != 5) {
            throw new IllegalArgumentException("Il faut avoir 5 dés");
            
        }
    }
    
    public void verifScopeValeur(int[] valeurs){
        for(int v : valeurs){
            if (v < 1 || v > 6) {
                throw new IllegalArgumentException("Les valeurs doit etre entre 1 et 6");    
            }
        }
    }


    /* implémentation Chance */
    public int chance(int[] valeurs) {

        int somme = 0;

        for(int v:valeurs){
            somme += v;
        }

        return somme;

    }

    public int countOccurencec(int i, int[] valeurs) {

        int count = 0;
        
        for(int v:valeurs) {
            if (v == i) {
                count ++;
            }
        }
       
        return count;
    }

    public int scoreYatzi(int[] valeurs) {
        
        for(int v: valeurs) {
            int count = countOccurencec(v, valeurs);

            if (count == 5) {
                return 50;    
            }

            
        }return 0;
    }

    public int scoreOnes(int[] valeurs) {

        int count = countOccurencec(1, valeurs);
        return 1 * count;
    }
    
    
    
    

    

        // affiche le décompte des valeurs 1..6
        /*System.out.println("Counts: " + counts);
        int score;
        for (int i = 1; i <= 6; i++){
            if (counts.get(i) == 5){
                System.out.println("Yatziiiii");
                score = 50;
            }
            else if (counts.get(i) == 4){
                score = 4*i;
                System.out.println("Score is " + score);           
            }
        }

    }*/


    
    

    

}


/*Map<Integer,Integer> counts = new HashMap<>();
        for(int k = 1; k <= 6; k++){
            counts.put(k, 0);*/
