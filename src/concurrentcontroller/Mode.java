package concurrentcontroller;

/** 
 * An enumeration representing possible game's modalities.
 */
enum Mode {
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

    public int getNumberOfHumans() {
        return this.numberOfHumans;
    }
}
