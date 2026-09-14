package state; 

/**
 * Represents the first grade vocabulary level
 * 
 * @author Muhammad Yaqub
 */
public class FirstGradeState extends State {

    /**
     * Creates the first grade vocabulary state
     * 
     * @param vocabularyList the vocabulary list that owns this state
     */
    public FirstGradeState(VocabularyList vocabularyList) {
        super(vocabularyList);
        words = FileReader.getWords("state/txt/first.txt");
    }

    /**
     * Changes the game to the second grade level
     */
    @Override
    public void increaseGrade() {
        vocabularyList.setState(vocabularyList.getSecondGradeState());
    }

    /**
     * Leaves the game at the first grade level
     */
    @Override
    public void decreaseGrade() {
        /**
         * first grade is the lowest level so dont do anything
         */
    }
}