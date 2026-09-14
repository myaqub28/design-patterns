package state;

/**
 * Stores the current vocabulary grade and handles its grade level changes 
 * 
 * @author Muhammad Yaqub
 */
public class VocabularyList {
    private State state;
    private FirstGradeState firstGradeState;
    private SecondGradeState secondGradeState;
    private ThirdGradeState thirdGradeState;

    /**
     * Creates a vocabulary list that begins at the first grade level
     */
    public VocabularyList() {
        firstGradeState = new FirstGradeState(this);
        secondGradeState = new SecondGradeState(this);
        thirdGradeState = new ThirdGradeState(this);
        state = firstGradeState;
    }

    /**
     * Gets a definition from the current grade level
     * 
     * @return a vocabulary definition from the current grade level
     */
    public String getNextDefinition() {
        return state.getNextDefinition();
    }

    /**
     * Gets the word that matches a definition from the current grade level
     * 
     * @param definition the definition to look up
     * @return the matching word for the definition
     */
    public String getMatchingWord(String definition) {
        return state.getMatchingWord(definition);
    }

    /**
     * Increases the current grade when possible
     */
    public void increaseGrade() {
        state.increaseGrade();
    }
    
    /**
     * Decreases the current grade when possible
     */
    public void decreaseGrade() {
        state.decreaseGrade();
    }

    /**
     * Gets the first grade state
     * 
     * @return the first grade state
     */
    public State getFirstGradeState() {
        return firstGradeState;
    }

    /**
     * Gets the second grade state
     * 
     * @return the second grade state
     */
    public State getSecondGradeState() {
        return secondGradeState;
    }

    /**
     * Gets the third grade state
     * 
     * @return the third grade state
     */
    public State getThirdGradeState() {
        return thirdGradeState;
    }

    /**
     * Sets the current grade state
     * 
     * @param state the state to make current
     */
    public void setState(State state) {
        this.state = state;
    }
}