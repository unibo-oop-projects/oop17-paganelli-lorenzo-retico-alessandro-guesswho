package utilities;
/**
 * Collects application's messages. 
 */
public final class Messages {

    /*---------------------- USED ----------------------*/

    /**
     * View messages.
     */
    /***/
    public static final String TITLE = "Guess Who?";
    /***/
    public static final String PLEASE_SELECT = "Please select your character";
    /***/
    public static final String PLAYER_WON = "Congratulations, you won!";
    /***/
    public static final String PLAYER_LOST = "You lost.. ";
    /***/
    public static final String OPPONENT_CHARACTER_WAS = "Opponent's character was ";
    /***/
    public static final String OPPONENT_QUIT = "Opponent's quit";
    /***/
    public static final String HUMAN_LIED = "You lied";
    /***/
    public static final String YES = "Yes";
    /***/
    public static final String NO = "No"; 

    /**
     * Log messages.
     */
    /***/
    public static final String HAS_SELECTED = "Has selected ";
    /***/
    public static final String EXIT = "Has left the game";
    /***/
    public static final String NULL_ARGUMENT = "Null argument";

    /**
     * Questions messages.
     */
    /***/
    public static final String QUESTION_PREFIX = "Does he/she have ";
    /***/
    public static final String CHARACTER_QUESTION_PREFIX = "Is your character ";
    /***/
    public static final String GENDER_QUESTION_PREFIX = "Is it a ";
    /***/
    public static final String QUESTION_SUFFIX = "?";

    /*---------------------- NOT USED ----------------------*/

    /**
     * A String representing an empty line.
     */
    public static final String EMPTY_LINE = "\n\n";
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
    public static final String LOSE = "You lose!" + OPPONENT_CHARACTER;
    /**
     * A String representing wrong attempt message.
     */
    public static final String DIDNT_GUESS = "You did not guess";
    /**
     * A String representing question's prefix about guessing opponent's character.
     */
    public static final String CHARACTER_QUESTION = "Is your character ";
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
