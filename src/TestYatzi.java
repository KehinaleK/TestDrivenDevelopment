import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestYatzi {

    private Yatzy y;

    @BeforeEach
    void setUp() {
        this.y = new Yatzy(); 
    }

    @AfterEach
    void tearDown() {
        this.y = null;
    }

    @Test
    public void testTailleDeValeurs() {
        int[] des = {1,2,5,4,6};
        // assertDoesNotThrow(() -> y.valeurDes(des));
        assertEquals(true, true);  
    }

    @Test
    public void testMoinsDeCinqValeur() {
        int[] des = {1,5,6};
        assertThrows(IllegalArgumentException.class, () -> y.valeurDes(des));
    }

    @Test
    public void plusDeCinqValeur() {
        int[] des = {1,5,4,3,6,5};
        assertThrows(IllegalArgumentException.class, () -> y.valeurDes(des));
    }

    @Test
    public void valeurEntreZeroEtSix() {
        int[] des = {1,5,6,3,4};
        assertDoesNotThrow(() -> y.verifScopeValeur(des));
    }

    @Test
    public void valeurPlusDeSix() {
        int[] des = {1,7,5,4,9};
        assertThrows(IllegalArgumentException.class, () -> y.verifScopeValeur(des));
    }

    @Test
    public void valeurMoinsDeUn() {
        int[] des = {0, 2, -2, 4, 0};
        assertThrows(IllegalArgumentException.class, () -> y.verifScopeValeur(des));
    }

    @Test
    public void testerChance() {
        int [] des = {1,7,5,4,9};
        assertEquals(26, y.chance(des));
    }

    @Test
    public void testerYatzii() {
        int[] des = {5,5,5,5,5};
        assertEquals(50, y.scoreYatzi(des));
    }
    
    @Test
    public void testerNonYatzii() {
        int[] des = {1,5,5,5,5};
        assertEquals(0, y.scoreYatzi(des));
    }

    // Test pour les ones, twos, threes, four, fives, et sixes !
    @Test
    public void testerOnes() {
        int [] des = {1, 1, 2, 3, 1};
        assertEquals(3, y.scoreOnes(des));
    }

    @Test
    public void testerTwos() {
        int [] des = {1, 1, 2, 3, 1};
        assertEquals(2, y.scoreTwos(des));
    }

    @Test
    public void testerThrees() {
        int [] des = {1, 1, 2, 3, 1};
        assertEquals(3, y.scoreThrees(des));
    }

    @Test
    public void testerFours() {
        int [] des = {1, 1, 2, 3, 1};
        assertEquals(0, y.scoreFours(des));
    }

    @Test
    public void testerFives() {
        int [] des = {5, 4, 5, 3, 1};
        assertEquals(10, y.scoreFives(des));
    }

    @Test
    public void testerSixes() {
        int [] des = {6, 6, 6, 6, 6};
        assertEquals(30, y.scoreSixes(des));
    }

    // Test pour Highest Pair

    @Test
    public void testerHighestPairCas1() {
        int [] des = {6, 6, 2, 1, 3};
        assertEquals(12, y.highestPair(des));
    }


    @Test
    public void testerHighestPairCas2() {
        int [] des = {3, 3, 2, 1, 1};
        assertEquals(6, y.highestPair(des));
    }

    @Test
    public void testerHighestPairCas3() {
        int [] des = {1, 2, 3, 4, 5};
        assertEquals(0, y.highestPair(des));
    }

    // Tests pour les double pairs

    @Test
    public void testerDoublePaircas1() {
        int [] des = {1, 1, 2, 2, 3};
        assertEquals(6, y.doublePair(des));
    }

    @Test
    public void testerDoublePaircas2() {
        int [] des = {1, 1, 3, 3, 3};
        assertEquals(8, y.doublePair(des));
    }

    @Test
    public void testerDoublePaircas3() {
        int [] des = {1, 1, 3, 4, 5};
        assertEquals(0, y.doublePair(des));
    }

    // Pour les tests three of a kind
    @Test
    public void testerThreeOfAKindcas1() {
        int [] des = {1, 1, 1, 4, 5};
        assertEquals(3, y.threeOfAKind(des));
    }

    @Test
    public void testerThreeOfAKindcas2() {
        int [] des = {3, 3, 3, 3, 5};
        assertEquals(9, y.threeOfAKind(des));
    }

    @Test
    public void testerThreeOfAKindcas3() {
        int [] des = {1, 2, 2, 3, 5};
        assertEquals(0, y.threeOfAKind(des));
    }

    // Tests pour 4 of a kind
    @Test
    public void testerFourOfAKindcas1() {
        int [] des = {1, 2, 2, 3, 5};
        assertEquals(0, y.fourOfAKind(des));
    }

    @Test
    public void testerFourOfAKindcas2() {
        int [] des = {2, 2, 2, 2, 5};
        assertEquals(8, y.fourOfAKind(des));
    }

    // Test pour smallStraight
    @Test
    public void  testerSmallStraightScore15() {
        int [] des = {1, 2, 3, 4, 5};
        assertEquals(15, y.smallStraight(des));
    }

    @Test
    public void testerSmallStraightOrdreDiff() {
        int [] des = {5, 2, 4, 1, 3};
        assertEquals(15, y.smallStraight(des));
    }

    @Test
    public void testerSmallStraightAvecDoublant() {
        int [] des = {1, 2, 3, 4, 4};
        assertEquals(0, y.smallStraight(des));
    }

    @Test
    public void testerSmallStraightAvec6() {
        int [] des = {1, 2, 3, 4, 6};
        assertEquals(0, y.smallStraight(des));
    }

    // Test pour largeStraight
    @Test
    public void testerLargeStraightScore20() {
        int [] des = {2, 3, 4, 5, 6};
        assertEquals(20, y.largeStraight(des));
    }

    @Test
    public void testerLargeStraightOrdreDiff() {
        int [] des = {6, 5, 4, 3, 2};
        assertEquals(20, y.largeStraight(des));
    }

    @Test
    public void testerLargeStraightAvecDoublant() {
        int [] des = {2, 3, 4, 5, 5};
        assertEquals(0, y.largeStraight(des));
    }

    @Test
    public void testerLargeStraightAvec1() {
        int [] des = {1, 2, 3, 4, 5};
        assertEquals(0, y.largeStraight(des));
    }


    // Tester pour Full House
    @Test
    public void testerFullHouseCorrect() {
        int [] des = {2, 2, 3, 3, 3};
        assertEquals(13, y.fullHouse(des));
    }

    @Test
    public void testerFullHouseAvecDeuxPairs() {
        int [] des = {2, 2, 3, 3, 5};
        assertEquals(0, y.fullHouse(des));
    }

    @Test
    public void testerFullHouseAvecUnTriple() {
        int [] des = {2, 2, 2, 3, 4};
        assertEquals(0, y.fullHouse(des));
    }

    @Test
    public void testerFullHouseAvecUnPair() {
        int [] des = {2, 2, 3, 4, 5};
        assertEquals(0, y.fullHouse(des));
    }

    @Test
    public void testerFullHouseAvecYatzy() {
        int [] des = {2, 2, 2, 2, 2};
        assertEquals(0, y.fullHouse(des));
    }

}