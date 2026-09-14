package state;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

/**
 * Represents one grade level in the vocabulary game
 * 
 * @author Muhammad Yaqub
 */
public abstract class State {
    protected VocabularyList vocabularyList;
    protected HashMap<String, String> words;
    private Random rand;

    /**
     * Creates a state for the given vocabulary list
     * 
     * @param vocabularyList the vocabulary list that owns this state
     */
    public State(VocabularyList vocabularyList) {
        this.vocabularyList = vocabularyList;
        rand = new Random();
    }
    /**
     * Returns a random definition from this grades vocabulary words
     * 
     * @return a random definition
     */
    public String getNextDefinition() {
        ArrayList<String> definitions = new ArrayList<String>(words.keySet());
        return definitions.get(rand.nextInt(definitions.size()));
    }
    
    /**
     * Returns the word that matches the given definition
     * 
     * @param definition the definition shown to the player
     * @return the matching vocabulary word
     */
    public String getMatchingWord(String definition) {
        return words.get(definition);
    }

    /**
     * Changes the vocabulary list to the next grade whenever its possible
     */
    public abstract void increaseGrade();

    /**
     * Changes the vocabulary list to the previous grade when possible
     */
    public abstract void decreaseGrade();
}