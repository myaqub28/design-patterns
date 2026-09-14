package state;

/**
 * Represents the second grade vocabulary level
 * 
 * @author Muhammad Yaqub
 */
public class SecondGradeState extends State {

    /**
     * Creates the second grade vocabulary state
     * 
     * @param vocabularyList the vocabulary list that owns this state
     */
    public SecondGradeState(VocabularyList vocabularyList) {
        super(vocabularyList);
        words = FileReader.getWords("state/txt/second.txt");
    }

    /**
     * Changes the game to the third grade level
     */
    @Override
    public void increaseGrade() {
        vocabularyList.setState(vocabularyList.getThirdGradeState());
    }

    /**
     * Changes the game to the first grade level
     */
    @Override 
    public void decreaseGrade() {
        vocabularyList.setState(vocabularyList.getFirstGradeState());
    }
}