package controller;

/** 
 * An enumeration representing possible game's modalities.
 */
public enum Mode {
    /**
     * Player versus computer mode.
     */
    SINGLE_PLAYER(1),
    /**
     * Player versus player mode.
     */
    MULTIPLAYER(2),
    /**
     * Computer versus computer mode.
     */
    SIMULATION(0);

    private final int numberOfHumans;

    Mode(final int numberOfHumans) { 
       this.numberOfHumans = numberOfHumans;
    }

    /**
     * @return .
     */
    public int getNumberOfHumans() {
        return this.numberOfHumans;
    }
}
