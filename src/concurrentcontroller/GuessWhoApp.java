package concurrentcontroller;

/**
 * 
 * Starter class.
 *
 */
public final class GuessWhoApp {
    /**
     * Allows to start application.
     * @param args ignored
     */
    public static void main(final String[] args) {
        new Controller(Mode.MULTIPLAYER, Difficulty.NORMAL);
    }

    private GuessWhoApp() {
    }

}
