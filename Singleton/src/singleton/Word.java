/**
 * Represents one vocabulary flash card
 * 
 * @author Muhammad Yaqub
 */
public class Word {
    private String word;
    private String type;
    private String definition;
    private String sentence;

    /**
     * Creates a vocabulary word and its flash card information
     * 
     * @param word the vocabulary word
     * @param type the part of speech
     * @param definition the definition of the word
     * @param sentence an example sentence using the word
     */
    public Word(String word, String type, String definition, String sentence) {
        this.word = word;
        this.type = type;
        this.definition = definition;
        this.sentence = sentence;
    }
    /**
     * Returns the front side of this flash card
     * 
     * @return the formatted front of the flash card
     */
    public String getFlashCardFront() {
        String cyan = "\u001B[36m";
        String reset = "\u001B[0m";
        String wordLine = " Word: " + word.toUpperCase();
        int width = wordLine.length() + 10;

        String result = cyan + "+" + "-".repeat(width) + "+\n";
        result += cyan +"|" + reset + " Word: " + cyan + word.toUpperCase() + reset + " ".repeat(width - wordLine.length()) + cyan + "|\n";
        result += cyan + "|" + " ".repeat(width) + "|\n";
        result += cyan + "|" + " ".repeat(width) + "|\n";
        result += cyan + "+" + "-".repeat(width) + "+" + reset;

        return result;
    }

    /**
     * Returns the back side of this flash card
     * 
     * @return the formatted back of the flash card
     */
    public String getFlashCardBack() {
        String cyan = "\u001B[36m";
        String purple = "\u001B[35m";
        String reset = "\u001B[0m";

        String wordLine = " Word: " + word.toUpperCase();
        String typeLine = " Part of Speech: " + type;
        String definitionLine = " Definition: " + definition;
        String exampleLine = " Example: " + sentence;

        int width = Math.max(Math.max(wordLine.length(), typeLine.length()), Math.max(definitionLine.length(), exampleLine.length())) + 10;
        String result = cyan + "+" + "-".repeat(width) + "+\n";

        result += cyan + "|" + reset + " Word: " + cyan + word.toUpperCase() + reset + " ".repeat(width - wordLine.length()) + cyan + "|\n";
        result += cyan + "|" + reset + " Part of Speech: " + cyan + type + reset + " ".repeat(width - typeLine.length()) + cyan + "|\n";
        result += cyan + "|" + reset + " Definition: " + purple + definition + reset + " ".repeat(width - definitionLine.length()) + cyan + "|\n";
        result += cyan + "|" + reset + " Example: " + purple + sentence + reset + " ".repeat(width - exampleLine.length()) + cyan + "|\n";
        result += cyan + "+" + "-".repeat(width) + "+" + reset;

        return result;
    }
}