package controller;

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
        new ControllerImpl(Mode.MULTIPLAYER, Difficulty.HARD);
    }

    private GuessWhoApp() {
    }

}
