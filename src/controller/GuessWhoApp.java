package controller;

/**
 * 
 * Starter class.
 *
 */
public final class GuessWhoApp {
    /**
     * Allows to start application.
     * @param args the arguments to pass to application
     */
    public static void main(final String[] args) {
        new GuessWho(Mode.SIMULATION, Difficulty.HARD);
    }

    private GuessWhoApp() {

    }

}
