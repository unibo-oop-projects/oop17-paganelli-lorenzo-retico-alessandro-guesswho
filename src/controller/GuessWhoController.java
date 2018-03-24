package controller;

import java.util.*;
import java.util.logging.*;
import static controller.playercontroller.PlayerController.Status.*;
import controller.playercontroller.*;
import model.player.Player;
import model.question.Question;
import utilities.*;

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
        final HandlerImpl handler = new HandlerImpl();
        numberOfHumans = mode.getNumberOfHumans();
        numberOfHumansReady = 0;
        final Map<PlayerName, String> charactersSelected = new HashMap<>();

        for (int i = 0; i < NUMBER_OF_PLAYERS; i++) {

            final PlayerController player;
            final PlayerName playerName;

            playerName = (i == 0 ? PlayerName.Player1 : PlayerName.Player2);

            if (i < numberOfHumans) {
                player = new HumanController(difficulty, this);
                handler.setPlayer(playerName, playerName.name() + "[Human]");
            } else {
                player = new CpuController(difficulty);
                handler.setPlayer(playerName, playerName.name() + "[CPU]");
                charactersSelected.put(playerName, player.getPlayer().getSelected().getName());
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
    public void askOpponent(final Question question) {
        Utilities.requireNonNull(question);
        LOG.log(Level.INFO, question.toString(), currentPlayer);
        final boolean answer = players.get(getOpponent()).ask(question);
        LOG.log(Level.INFO, answer ? Messages.YES : Messages.NO, getOpponent());
        players.get(currentPlayer).registerAnswer(question, answer);
        if (players.get(currentPlayer).checkStatus() != PLAYING) {
            endGame();
        } else {
            changeTurn();
            startTurn();
        }
    }

    /**
     * @inheritDoc
     */
    @Override
    public void guessCharacter(final String name) {
        Utilities.requireNonNull(name);
        LOG.log(Level.INFO, Messages.CHARACTER_QUESTION + name + Messages.QUESTION_SUFFIX, currentPlayer);
        final boolean answer = players.get(getOpponent()).guess(name);
        LOG.log(Level.INFO, answer ? Messages.YES : Messages.NO, getOpponent());
        players.get(currentPlayer).registerAnswer(name, answer);
        if (players.get(currentPlayer).checkStatus() != PLAYING) {
            endGame();
        } else {
            changeTurn();
            startTurn();
        }
    }

   /**
    * @inheritDoc
    */
    @Override
    public void select(final Player player, final String characterName) {
        Utilities.requireNonNull(characterName, player);
        if (numberOfHumansReady == numberOfHumans) {
            throw new IllegalStateException("All Human Players has yet selected its player");
        }
        player.select(characterName);
        final PlayerName playerName = players.entrySet().stream().filter(e -> e.getValue().getPlayer().equals(player)).findFirst().get().getKey();
        LOG.log(Level.INFO, Messages.HAS_SELECTED + characterName, playerName);
        numberOfHumansReady++;
        checkReady();
    }

    private void endGame() {
        final boolean hasWon = players.get(currentPlayer).checkStatus() == WON;
        players.get(currentPlayer).endGame(hasWon ? WON : LOST);
        LOG.log(Level.INFO, hasWon ? Messages.WIN : Messages.LOSE, currentPlayer);
        players.get(getOpponent()).endGame(hasWon ? LOST : WON);
        LOG.log(Level.INFO, hasWon ? Messages.LOSE : Messages.WIN, getOpponent());
        LOG.getHandlers()[0].close();
        System.exit(0);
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
