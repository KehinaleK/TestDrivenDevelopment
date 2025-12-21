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

    // Fonctions pour les ones, twos, threes, fours, fives et sixes!
    // à refactorer, faire une fonction plus générale ! 

    public int scoreOnes(int[] valeurs) {

        int count = countOccurencec(1, valeurs);
        return 1 * count;
    }

    public int scoreTwos(int[] valeurs) {

        int count = countOccurencec(2, valeurs);
        return 2 * count;
    }

    public int scoreThrees(int[] valeurs) {

        int count = countOccurencec(3, valeurs);
        return 3 * count;
    }

    public int scoreFours(int[] valeurs) {

        int count = countOccurencec(4, valeurs);
        return 4 * count;
    }

    public int scoreFives(int[] valeurs) {

        int count = countOccurencec(5, valeurs);
        return 5 * count;
    }
    
    public int scoreSixes(int[] valeurs) {

        int count = countOccurencec(6, valeurs);
        return 6 * count;
    }
    
    // Pour PAIR, donc, retourner la somme de la plus haute paire
    // Donc, ici on retourn 2 * le nombre qui apparait au moins deux fois
    // genre pour 3 3 3 2 1, on retourne 3 + 3, ou alors pour 6 6 2 1 4, on retourne 6 + 6

    public int highestPair(int[] valeurs) {
        
        int maxNum = 0;

        for (int i = 1; i <= 6; i++){
            int count = countOccurencec(i, valeurs);
            if (count >= 2) {
                maxNum = i;
            }
        }

        return maxNum + maxNum;

    }

    // Pour les paires doubles ! 
    // ici on a un resultat diff de 0 seulement si on a deux paires.
    // donc si on a 2 2 1 1 4, on renvoie 1 + 1 + 2 + 2
    // si on a 3 3 1 2 4, on renvoie 0, si on a 3 3 3 2 2, on renvoie 3 + 3 + 2 + 2

    public int doublePair(int[] valeurs) {
        
        int nbPairs = 0;
        int res = 0;

        for (int i = 1; i <= 6; i++){
            int count = countOccurencec(i, valeurs);
            if (count >= 2) {
                nbPairs += 1;
                res += (i + i);

            }
        }

        if (nbPairs == 2) {
            return res;
        }
        else {
            return 0;
        }

    }

    // Pour Three of a Kind
    // Si on a 3 3 3 3 2, on retourne 3 + 3 + 3
    // si on a 2, 1, 2, 1, 5 on retourne 0
    // si on a 2, 2, 2, 5, 1, on retourne 2 + 2 + 2

        
    public int threeOfAKind(int[] valeurs) {

        for (int i = 1; i <= 6; i++){
            int count = countOccurencec(i, valeurs);
            if (count >= 3) {
                return i + i + i;
            }
        }

        return 0;
    
    }

    // Pareil mais pour 4 !

    public int fourOfAKind(int[] valeurs) {

        for (int i = 1; i <= 6; i++){
            int count = countOccurencec(i, valeurs);
            if (count >= 4) {
                return i + i + i + i;
            }
        }

        return 0;
    
    }    

    // Small Straight : 
    // si on a : 1, 2, 3, 4, 5  dans n'importe quel ordre on retourne 15
    // sinon 0

    public int smallStraight(int[] valeurs) {

        for (int i = 1; i <=5; i++){
            int count = countOccurencec(i, valeurs);
            if (count != 1) {
                return 0;
            }
        }

        return 15;
    }

    // Large Straight : la meme chose mais avec 2, 3, 4, 5, 6

    public int largeStraight(int[] valeurs) {

        for (int i = 2; i <= 6; i++){
            int count = countOccurencec(i, valeurs);
            if (count != 1) {
                return 0;
            }
        }

        return 20;
    }

    // Full House : si on a two of a kind et three of a kind 
    // si on a 2, 2, 3, 3, 3 on retourne la somme 8 sinon 0

    public int fullHouse(int [] valeurs) {

        int tripleValue = 0;
        int pairValue = 0;

        for(int i = 1; i <=6; i++) {
            int count = countOccurencec(i, valeurs);
            if (count == 3) {
                tripleValue = i;
            } else if (count == 2){
                pairValue = i;
            }
        }

        if (tripleValue != 0 && pairValue != 0) {
            return 3*tripleValue + 2*pairValue;
        }

        return 0;   
    }
    
    

    

}

