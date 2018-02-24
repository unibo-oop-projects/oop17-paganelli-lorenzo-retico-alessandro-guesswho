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
        new GuessWho(Mode.SIMULATION, Difficulty.HARD);
    }

    private GuessWhoApp() {
    }

}
