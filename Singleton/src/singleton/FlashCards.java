import java.util.ArrayList;
import java.util.Random;

/**
 * Provides one shared collection of vocabulary flash cards
 * This class is the singleton in the design pattern
 * 
 * @author Muhammad Yaqub
 */
public class FlashCards {
    private Random rand;
    private static FlashCards flashCards;
    private ArrayList<Word> words;

    /**
     * Creates the single flash card collection and loads its vocabulary words
     */
    private FlashCards() {
        rand = new Random();
        words = FileReader.getWords();
    }

    /**
     * Returns the single FlashCards object
     * 
     * @return the shared FlashCards instance
     */
    public static FlashCards getInstance() {
        if (flashCards == null) {
            flashCards = new FlashCards();
        }
        return flashCards;
    }

    /**
     * Returns one random vocabulary flash card
     * 
     * @return a random Word from the loaded vocabulary list
     */
    public Word getWord() {
        return words.get(rand.nextInt(words.size()));
    }
}