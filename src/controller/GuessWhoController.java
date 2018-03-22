package controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;


import model.Ai;
import model.Character;
import model.Player;
import utilities.Messages;
import utilities.Resources;
import utilities.Utilities;

/***/
public class GuessWhoController implements PlayerViewObserver {

    enum Status {
        WIN, LOSE;
    }
    enum PlayerName {
        Player1, Player2
    }

    private static final Logger LOG = Logger.getAnonymousLogger();
    private static final int NUMBER_OF_PLAYERS = 2;
    private final Map<PlayerName, PlayerController> players = new HashMap<>();
    private PlayerName currentPlayer;
    private int numberOfHumansReady;
    private final int numberOfHumans;


    GuessWhoController(final Mode mode, final Difficulty difficulty) {

        Utilities.requireNonNull(mode, difficulty);
        Ai.setAbility(difficulty.getCpuAbility());
        final HandlerImpl handler = new HandlerImpl();
        numberOfHumans = mode.getNumberOfHumans();
        numberOfHumansReady = 0;
        final Set<Character> characters = Resources.demoPack();
        //final Set<Character> characters = Resources.loadCharacters();
        final Map<PlayerName, String> charactersSelected = new HashMap<>();

        for (int i = 0; i < NUMBER_OF_PLAYERS; i++) {

            final PlayerController player;
            final PlayerName playerName;

            playerName = (i == 0 ? PlayerName.Player1 : PlayerName.Player2);

            if (i < numberOfHumans) {
                player = new ControllerFactory().withView(characters, difficulty, this);
                handler.setPlayer(playerName, playerName.name() + "[Human]");
            } else {
                final String characterName = Utilities.getRandom(characters).getName();
                player = new ControllerFactory().basic(characters, difficulty);
                player.select(characterName);
                handler.setPlayer(playerName, playerName.name() + "[CPU]");
                charactersSelected.put(playerName, characterName);
            }
            players.put(playerName, player);
        }
        LOG.addHandler(handler);
        charactersSelected.entrySet().stream().forEach(e -> LOG.log(Level.INFO, Messages.HAS_SELECTED + e.getValue(), e.getKey()));
        currentPlayer = PlayerName.Player1;
        checkReady();
    }

    /**
     * @inheritDoc
     */
    @Override
    public void askOpponent(final String question) {
        Utilities.requireNonNull(question);
        LOG.log(Level.INFO, question, currentPlayer);
        final boolean answer = players.get(getOpponent()).ask(question);
        LOG.log(Level.INFO, answer ? Messages.YES : Messages.NO, getOpponent());
        players.get(currentPlayer).registerAnswer(question, answer);
        if (players.get(currentPlayer).hasWon() || players.get(currentPlayer).getRemainingAttempts() == 0) {
            endGame();
        } else {
            changeTurn();
            startTurn();
        }
    }

    private void endGame() {
      final boolean hasWon = players.get(currentPlayer).hasWon();
      players.get(currentPlayer).endGame(hasWon ? Status.WIN : Status.LOSE);
      LOG.log(Level.INFO, hasWon ? Messages.WIN : Messages.LOSE, currentPlayer);
      players.get(getOpponent()).endGame(hasWon ? Status.LOSE : Status.WIN);
      LOG.log(Level.INFO, hasWon ? Messages.LOSE : Messages.WIN, getOpponent());
      LOG.getHandlers()[0].close();
      System.exit(0);
    }

   /**
    * @inheritDoc
    */
    @Override
    public void select(final String characterName, final Player player) {
        Utilities.requireNonNull(characterName, player);
        if (numberOfHumansReady == numberOfHumans) {
            throw new IllegalStateException("All Human Players has yet selected its player");
        }
        final PlayerName playerName = players.entrySet().stream().filter(e -> e.getValue().getPlayer().equals(player)).findFirst().get().getKey();
        LOG.log(Level.INFO, Messages.HAS_SELECTED + characterName, playerName);
        numberOfHumansReady++;
        checkReady();
    }

    private void checkReady() {
        if (numberOfHumansReady == numberOfHumans) {
            startTurn();
        }
    }

    private void startTurn() {
        players.get(currentPlayer).play(this);
    }

    private void changeTurn() {
        currentPlayer = getOpponent();
    }

    private PlayerName getOpponent() {
        return currentPlayer == PlayerName.Player1 ? PlayerName.Player2 : PlayerName.Player1;
    }

}
