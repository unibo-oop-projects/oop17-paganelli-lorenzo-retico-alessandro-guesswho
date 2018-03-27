package utilities;
/**
 * 
 * An utility class provider of game's messages.
 *
 */
public final class Messages {
    /**
     * A String representing an empty line.
     */
    public static final String EMPTY_LINE = "\n\n";
    /**
     * A String representing player's selection message.
     */
    public static final String HAS_SELECTED = "I have selected ";
    /**
     * A String representing win message.
     */
    public static final String WIN = "Congratulations, you won!";
    /**
     * A String representing opponent's characters message.
     */
    public static final String OPPONENT_CHARACTER = "Opponent's character was ";
    /**
     * A String representing that the game is over as the opponent has finished the attempts.
     */
    public static final String OPPONENT_WRONG = "Your opponent has finished its attempts" + EMPTY_LINE + WIN + EMPTY_LINE + OPPONENT_CHARACTER;
    /**
     * A String representing lose message.
     */
    public static final String LOSE = "You lose!" + EMPTY_LINE + OPPONENT_CHARACTER;
    /**
     * A String representing wrong attempt message.
     */
    public static final String DIDNT_GUESS = "You did not guess!";
    /**
     * A String representing that the player lied.
     */
    public static final String LIAR = "You lied!";
    /**
     * A String representing question's prefix about guessing opponent's character.
     */
    public static final String CHARACTER_QUESTION = "Is your character ";
    /**
     * A String representing question's prefix about attributes.
     */
    public static final String QUESTION_PREFIX = "Does he/she have ";
    /**
     * A String representing question's suffix.
     */
    public static final String QUESTION_SUFFIX = "?";
    /**
     * A String representing question's prefix about gender.
     */
    public static final String GENDER_QUESTION_PREFIX = "Is it a ";
    /**
     * A String representing affirmative answer.
     */
    public static final String YES = "Yes";
    /**
     * A String representing negative answer.
     */
    public static final String NO = "No";

    /***/
    public static final String NULL_ARGUMENT = "null argument";
    /**
     * A string representing the game's exit.
     */
    public static final String EXIT = "has left the game";
    /**
     * A string representing the selecting message.
     */
    public static final String SELECT = "Please select your character";
    /**
     * A string representing question dialog's title.
     */
    public static final String OPPONTENT_ASK = "Opponent's question";
    /**
     * A string representing message dialog's title.
     */
    public static final String MESSAGE = "Message";
    /**
     * A string representing ok.
     */
    public static final String OK = "Ok";
    /**
     * A string representing game ending.
     */
    public static final String GAME_FINISHED = "Game finished";

    private Messages() {
    }

}
