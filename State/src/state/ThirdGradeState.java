package state;

/**
 * Represents the third grade vocabulary level
 * 
 * @author Muhammad Yaqub
 */
public class ThirdGradeState extends State {
    
    /**
     * Creates the third grade vocabulary state
     * 
     * @param vocabularyList the vocabulary list that owns this state
     */
    public ThirdGradeState(VocabularyList vocabularyList) {
        super(vocabularyList);
        words = FileReader.getWords("state/txt/third.txt");
    }
    
    /**
     * Leaves the game at the third grade level
     */
    @Override 
    public void increaseGrade() {
        /**
         * third grade is the highest level so no changes are needed
         */
    }

    /**
     * Changes the game to the second grade level
     */
    @Override 
    public void decreaseGrade() {
        vocabularyList.setState(vocabularyList.getSecondGradeState());
    }
}