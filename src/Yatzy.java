// Hello ! 
// Here is the Yatzy file with all of the functions created
// to handle different game modes and situations.
// We tried to refactore it as much as possible to avoid repeating 
// code when possible while still making it readable !

public class Yatzy {
    

    public void validateDiceValues(int[] values){
        verifLenValues(values);
        verifScopeValues(values);
    }

    // To check if we have enough/too much values.
    public void verifLenValues(int[] values){
        if (values.length != 5) {
            throw new IllegalArgumentException("The dice must output 5 values !");
        }
    }

    // To check that we have enou
    public void verifScopeValues(int[] values){
        for(int v : values){
            if (v < 1 || v > 6) {
                throw new IllegalArgumentException("The values of the dice must be between 1 and 6.");    
            }
        }
    }
    

    // Functional function (nice) to count the 
    // num of occurences of one value in the output of
    // the dice. We use it for multiple categories.
    public int countOccurencec(int i, int[] values) {
        int count = 0;
        for(int v:values) {
            if (v == i) {
                count ++;
            }
        }
        return count;
    }

    // Cateory Chance ! ---------------------------------------------------------
    // The score is the sum of all the values of the dice.
    public int scoreChance(int[] values) {
        validateDiceValues(values);
        int somme = 0;
        for(int v:values){
            somme += v;
        }
        return somme;
    }

    // Category Yatzi ! ---------------------------------------------------------
    // The score is 50 if all of the values are the same.
    // Sinon, 0 pointé. 
    public int scoreYatzi(int[] values) {
        validateDiceValues(values);
        for(int v: values) {
            int count = countOccurencec(v, values);
            if (count == 5) {
                return 50;    
            }
        }
        return 0;
    }

    // Categories scoresNumber (ones, twos...) ---------------------------------------------------------
    // For this one, the score is the number we choose
    // times its number of occurences in the dice values.

    // We make a general function, because the logic
    // is the same for all nums.
    public int scoreNumber(int i, int[] values){
        validateDiceValues(values);
        int count = countOccurencec(i, values);
        return i * count;
    }
    
    // Category PAIR ! ---------------------------------------------------------
    // For this one, we return the sum of the highest pair.
    // So, we have to return the highest num in a pair times 2 !
    // If it appears three times (3,3,3,4,2), we still only
    // return 3 + 3.
    public int scoreHighestPair(int[] values) {
        validateDiceValues(values);
        int maxNum = 0;
        for (int i = 1; i <= 6; i++){
            int count = countOccurencec(i, values);
            if (count >= 2) {
                maxNum = i;
            }
        }
        return maxNum + maxNum;
    }

    // Category double Pair ! ---------------------------------------------------------
    // Here, we return a 0 only if we don't have two pairs
    // of two different numbers. 
    // If we have two pairs (of diff nums), we return the sum
    // of these two nums. So 2,2,1,1, returns 1+1+2+2
    // and 3,3,1,2,4 returns 0 and 3,3,3,2,2 returns 3+3+2+2
    public int scoreDoublePair(int[] values) {
        validateDiceValues(values);
        int nbPairs = 0;
        int res = 0;
        for (int i = 1; i <= 6; i++){
            int count = countOccurencec(i, values);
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

    // Categories numberOfAKind ! ---------------------------------------------------------
    // Here, these ofAKind categories return one number times of the number we choose.
    // If we look at threeOfAKind, and we have 3 1, we return 1+1+1. 
    // If we have 3,3,3,3,2, we return 3+3+3.
        
    public int scoreNumberOfAKind(int num, int[] values) {
        validateDiceValues(values);
        for (int i = 1; i <= 6; i++){
            int count = countOccurencec(i, values);
            if (count >= num) {
                return i * num;
            }
        }
        return 0;
    }

    // Categories small straight et large straight ! ---------------------------------------------------------
    // For the small one, if we have 1, 2, 3, 4, 5, in any order, we return 15,
    // otherwise, 0 pointé.
    // For the large one, it's the same but with 2, 3, 4, 5 and 6.
    public int scoreSizeStraight(int leftScope, int rightScope, int[] values) {
        validateDiceValues(values);
        int sum = 0;
        for (int i = leftScope; i <=rightScope; i++){
            int count = countOccurencec(i, values);
            if (count != 1){
                return 0;
            }
            else{
                sum += i;
            }
        }
        return sum;
    }

    // Category Full House ! --------------------------------------------------------- 
    // If we have a pair and a 3 of a kind !
    // We return the sum of all values, sinon hop là 0.
    public int scoreFullHouse(int [] values) {
        validateDiceValues(values);
        int tripleValue = 0;
        int pairValue = 0;
        for(int i = 1; i <=6; i++) {
            int count = countOccurencec(i, values);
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

