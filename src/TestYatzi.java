import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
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

    // Tests about the values of the dice -------------------------------------------------------
    @Test
    @DisplayName("LongerThan5 : throw error if the dice outputs more than 5 values.")
    public void diceHasMoreThan5Values() {
        int[] dice = {1,2,5,4,6,2};
        assertThrows(IllegalArgumentException.class, () -> y.verifLenValues(dice));
    }

    @Test
    @DisplayName("ShorterThan5 : throw error if the dice outputs less than 5 values.")
    public void diceHasLessThan5Values() {
        int[] dice = {1,5,6};
        assertThrows(IllegalArgumentException.class, () -> y.verifLenValues(dice));
    }

    @Test
    @DisplayName("Value<1 : throw error if a die value is less than 1.")
    public void diceHasValueLessThan0() {
        int[] dice = {-1,5,6,3,4};
        assertThrows(IllegalArgumentException.class, () -> y.verifScopeValues(dice));
    }

    @Test
    @DisplayName("Value>6 : throw error if a die value is greater than 6.")
    public void diceHasValueMoreThan6() {
        int[] dice = {1,7,5,4,9};
        assertThrows(IllegalArgumentException.class, () -> y.validateDiceValues(dice));
    }

    @Test
    @DisplayName("OutOfScope : throw error if dice contains <1 and >6 values.")
    public void diceHasValuesLessThan0AndMoreThan6() {
        int[] dice = {0, 2, -2, 7, 0};
        assertThrows(IllegalArgumentException.class, () -> y.validateDiceValues(dice));
    }

    // Tests about the Chance category -------------------------------------------------------
    @Test
    @DisplayName("Chance : returns the sum of all dice values.")
    public void chanceReturnsTheRightSum() {
        int [] dice = {1,2,5,4,4};
        assertEquals(16, y.scoreChance(dice));
    }

    // Tests about the Yatzii category -------------------------------------------------------
    @Test
    @DisplayName("Yatzii : returns 50 if all dice values are the same.")
    public void returns50IfYatzii() {
        int[] dice = {5,5,5,5,5};
        assertEquals(50, y.scoreYatzi(dice));
    }

    @Test
    @DisplayName("Yatzii : returns 0 if not all dice values are the same.")
    public void returns0IfNotYatzii() {
        int[] dice = {1,5,5,5,5};
        assertEquals(0, y.scoreYatzi(dice));
    }

    // Test about the ones, twos... categories -------------------------------------------------------
    @Test
    @DisplayName("Number(1) : returns the sum of all ones.")
    public void returnsTheSumOfAllOnes() {
        int [] dice = {1, 1, 2, 3, 1};
        assertEquals(3, y.scoreNumber(1, dice));
    }

    @Test
    @DisplayName("Number(1) : returns 0 if no ones.")
    public void returns0IfNoOnes() {
        int [] dice = {2, 5, 2, 3, 4};
        assertEquals(0, y.scoreNumber(1, dice));
    }

    @Test
    @DisplayName("Number(2) : returns the sum of all twos.")
    public void returnsTheSumOfAllTwos() {
        int [] dice = {1, 1, 2, 2, 2};
        assertEquals(6, y.scoreNumber(2, dice));
    }

    @Test
    @DisplayName("Number(2) : returns 0 if no twos.")
    public void returns0IfNoTwos() {
        int [] dice = {1, 1, 4, 3, 1};
        assertEquals(0, y.scoreNumber(2, dice));
    }

    @Test
    @DisplayName("Number(3) : returns the sum of all threes.")
    public void returnsTheSumOfAllThrees() {
        int [] dice = {1, 1, 2, 3, 3};
        assertEquals(6, y.scoreNumber(3, dice));
    }

    @Test
    @DisplayName("Number(3) : returns 0 if no threes.")
    public void returns0IfNoThrees() {
        int [] dice = {1, 1, 4, 5, 1};
        assertEquals(0, y.scoreNumber(3, dice));
    }

    @Test
    @DisplayName("Number(4) : returns the sum of all fours.")
    public void returnsTheSumOfAllFours() {
        int [] dice = {1, 1, 2, 4, 3};
        assertEquals(4, y.scoreNumber(4, dice));
    }

    @Test
    @DisplayName("Number(4) : returns 0 if no fours.")
    public void returns0IfNoFours() {
        int [] dice = {1, 1, 2, 5, 1};
        assertEquals(0, y.scoreNumber(4, dice));
    }

    @Test
    @DisplayName("Number(5) : returns the sum of all fives.")
    public void returnsTheSumOfAllFives() {
        int [] dice = {1, 1, 2, 5, 5};
        assertEquals(10, y.scoreNumber(5, dice));
    }

    @Test
    @DisplayName("Number(5) : returns 0 if no fives.")
    public void returns0IfNoFives() {
        int [] dice = {1, 1, 2, 2, 1};
        assertEquals(0, y.scoreNumber(5, dice));
    }

    @Test
    @DisplayName("Number(6) : returns the sum of all sixes.")
    public void returnsTheSumOfAllSixes() {
        int [] dice = {6, 6, 6, 5, 5};
        assertEquals(18, y.scoreNumber(6, dice));
    }

    @Test
    @DisplayName("Number(6) : returns 0 if no sixes.")
    public void returns0IfNoSixes() {
        int [] dice = {1, 1, 2, 2, 1};
        assertEquals(0, y.scoreNumber(6, dice));
    }

    // Test about the highest pair -------------------------------------------------------

    @Test
    @DisplayName("Pair : returns 0 if no pair.")
    public void returns0IfNoPair() {
        int [] dice = {6, 4, 2, 1, 3};
        assertEquals(0, y.scoreHighestPair(dice));
    }

    @Test
    @DisplayName("Pair : returns sum of the pair.")
    public void returnsSumOfPair() {
        int [] dice = {6, 2, 2, 1, 3};
        assertEquals(4, y.scoreHighestPair(dice));
    }

    @Test
    @DisplayName("Pair : ignores third occurrence (still one pair).")
    public void returnsSumOfPairEvenIf3Occurrences() {
        int [] dice = {6, 2, 2, 2, 3};
        assertEquals(4, y.scoreHighestPair(dice));
    }

    @Test
    @DisplayName("Pair : returns sum of highest pair when two pairs exist.")
    public void returnsSumOfHighestPair() {
        int [] dice = {6, 2, 2, 4, 4};
        assertEquals(8, y.scoreHighestPair(dice));
    }

    @Test
    @DisplayName("Pair : returns highest pair even with 3 occurrences.")
    public void returnsSumOfHighestPairEvenIf3Occurrences() {
        int [] dice = {4, 2, 2, 4, 4};
        assertEquals(8, y.scoreHighestPair(dice));
    }

    // Test about the double pair -------------------------------------------------------

    @Test
    @DisplayName("DoublePair : returns sum of two pairs.")
    public void returnsSumDoublePair() {
        int [] dice = {1, 1, 2, 2, 3};
        assertEquals(6, y.scoreDoublePair(dice));
    }

    @Test
    @DisplayName("DoublePair : works even if one value appears 3 times.")
    public void returnsSumDoublePairEvenIf3Occurrences() {
        int [] dice = {1, 1, 2, 2, 2};
        assertEquals(6, y.scoreDoublePair(dice));
    }

    @Test
    @DisplayName("DoublePair : returns 0 if only one pair.")
    public void returns0IfOnlyOnePair() {
        int [] dice = {1, 1, 2, 5, 3};
        assertEquals(0, y.scoreDoublePair(dice));
    }

    @Test
    @DisplayName("DoublePair : returns 0 if no pair at all.")
    public void returns0IfNoPairAtAll() {
        int [] dice = {1, 4, 2, 5, 3};
        assertEquals(0, y.scoreDoublePair(dice));
    }

    // Test about the Three of a Kind -------------------------------------------------------
    @Test
    @DisplayName("ThreeOfAKind : returns 0 if no three of a kind.")
    public void returns0IfNoThreeOfAKind() {
        int [] dice = {1, 2, 1, 4, 5};
        assertEquals(0, y.scoreNumberOfAKind(3, dice));
    }

    @Test
    @DisplayName("ThreeOfAKind : returns sum of three identical dice.")
    public void returnsSumOfAllThreeOfAKind() {
        int [] dice = {1, 2, 2, 2, 5};
        assertEquals(6, y.scoreNumberOfAKind(3, dice));
    }

    @Test
    @DisplayName("ThreeOfAKind : ignores extra occurrences (4 still counts as 3).")
    public void returnsSumOfAllThreeOfAKindEvenIf4Occurrences() {
        int [] dice = {1, 2, 2, 2, 2};
        assertEquals(6, y.scoreNumberOfAKind(3, dice));
    }

    // Test about the Four of a Kind -------------------------------------------------------
    @Test
    @DisplayName("FourOfAKind : returns 0 if no four of a kind.")
    public void returns0IfNoFourOfAKind() {
        int [] dice = {1, 2, 1, 4, 5};
        assertEquals(0, y.scoreNumberOfAKind(4, dice));
    }

    @Test
    @DisplayName("FourOfAKind : returns sum of four identical dice.")
    public void returnsSumOfAllFourOfAKind() {
        int [] dice = {1, 2, 2, 2, 2};
        assertEquals(8, y.scoreNumberOfAKind(4, dice));
    }

    @Test
    @DisplayName("FourOfAKind : ignores extra occurrences (5 still counts as 4).")
    public void returnsSumOfAllFourOfAKindEvenIf5Occurrences() {
        int [] dice = {2, 2, 2, 2, 2};
        assertEquals(8, y.scoreNumberOfAKind(4, dice));
    }

    // Test about the Small Straight -------------------------------------------------------
    @Test
    @DisplayName("SmallStraight : returns 0 if a 6 is present.")
    public void Returns0IfHasA6() {
        int [] dice = {5, 2, 6, 1, 3};
        assertEquals(0, y.scoreSizeStraight(1, 5, dice));
    }

    @Test
    @DisplayName("SmallStraight : returns 0 if values are not unique.")
    public void Returns0IfHasNotAllUniqueValue() {
        int [] dice = {5, 6, 6, 1, 3};
        assertEquals(0, y.scoreSizeStraight(1, 5, dice));
    }

    @Test
    @DisplayName("SmallStraight : returns 15 for ordered sequence.")
    public void Returns15IfOrderedSequence() {
        int [] dice = {1, 2, 3, 4, 5};
        assertEquals(15, y.scoreSizeStraight(1, 5, dice));
    }

    @Test
    @DisplayName("SmallStraight : returns 15 for unordered sequence.")
    public void Returns15IfUnorderedSequence() {
        int [] dice = {1, 3, 5, 2, 4};
        assertEquals(15, y.scoreSizeStraight(1, 5, dice));
    }

    // Test about the Large Straight -------------------------------------------------------
    @Test
    @DisplayName("LargeStraight : returns 0 if a 1 is present.")
    public void Returns0IfHasA1() {
        int [] dice = {5, 2, 6, 1, 3};
        assertEquals(0, y.scoreSizeStraight(2, 6, dice));
    }

    @Test
    @DisplayName("LargeStraight : returns 0 if values are not unique.")
    public void Returns0IfHasNotAllUniqueValueLarge() {
        int [] dice = {5, 6, 6, 2, 3};
        assertEquals(0, y.scoreSizeStraight(2, 6, dice));
    }

    @Test
    @DisplayName("LargeStraight : returns 20 for ordered sequence.")
    public void Returns20IfOrderedSequence() {
        int [] dice = {2, 3, 4, 5, 6};
        assertEquals(20, y.scoreSizeStraight(2, 6, dice));
    }

    @Test
    @DisplayName("LargeStraight : returns 20 for unordered sequence.")
    public void Returns20IfUnorderedSequence() {
        int [] dice = {6, 4, 5, 2, 3};
        assertEquals(20, y.scoreSizeStraight(2, 6, dice));
    }

    // Test about the FullHouse -------------------------------------------------------
    @Test
    @DisplayName("FullHouse : returns 0 if no three of a kind and no pair.")
    public void returns0IfNoThreeOfAKindAndNoPair() {
        int [] dice = {1, 2, 4, 6, 5};
        assertEquals(0, y.scoreFullHouse(dice));
    }

    @Test
    @DisplayName("FullHouse : returns 0 if no three of a kind but a pair exists.")
    public void returns0IfNoThreeOfAKindButAPair() {
        int [] dice = {1, 2, 6, 6, 5};
        assertEquals(0, y.scoreFullHouse(dice));
    }

    @Test
    @DisplayName("FullHouse : returns 0 if no three of a kind but two pairs exist.")
    public void returns0IfNoThreeOfAKindButTwoPairs() {
        int [] dice = {2, 2, 6, 6, 5};
        assertEquals(0, y.scoreFullHouse(dice));
    }

    @Test
    @DisplayName("FullHouse : returns 0 if three of a kind exists but no pair.")
    public void returns0IfThreeOfAKindButNoPair() {
        int [] dice = {2, 1, 6, 6, 6};
        assertEquals(0, y.scoreFullHouse(dice));
    }

    @Test
    @DisplayName("FullHouse : returns sum if three of a kind and a pair exist.")
    public void returnsSumIfThreeOfAKindAndAPair() {
        int [] dice = {2, 2, 6, 6, 6};
        assertEquals(22, y.scoreFullHouse(dice));
    }
}
