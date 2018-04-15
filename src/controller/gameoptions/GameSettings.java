package controller.gameoptions;



import utilities.Utilities;

/**
 * A class representing the game's settings.
 */
public final class GameSettings {

    private static Modality modality;
    private static Pack pack;
    private static Difficulty difficulty;

    private GameSettings() {
    }
    /**
     * Get game's modality.
     * @return the game's Modality
     */
    public static Modality getModality() {
        return modality;
    }
    /**
     * Set game's modality.
     * @param modality
     *                  the game's modality.
     */
    public static void setModality(final Modality modality) {
        Utilities.requireNonNull(modality);
        GameSettings.modality = modality;
    }
    /**
     * Get game's pack.
     * @return the game's Pack
     */
    public static Pack getPack() {
        return pack;
    }
    /**
     * Set game's modality.
     * @param pack
     *                  the game's pack.
     */
    public static void setPack(final Pack pack) {
        Utilities.requireNonNull(pack);
        GameSettings.pack = pack;
    }
    /**
     * Get game's difficulty.
     * @return the game's Difficulty
     */
    public static Difficulty getDifficulty() {
        return difficulty;
    }
    /**
     * Set game's difficulty.
     * @param difficulty
     *                          the game's difficulty.
     */
    public static void setDifficulty(final Difficulty difficulty) {
       Utilities.requireNonNull(difficulty);
       GameSettings.difficulty = difficulty;
   }
}
