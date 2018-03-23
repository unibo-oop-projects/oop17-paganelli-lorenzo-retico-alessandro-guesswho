package controller;

import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.IntStream;
import controller.playercontroller.*;
import model.player.Player;
import model.question.Question;
import utilities.Utilities;
import static controller.playercontroller.PlayerController.Status.*;
import static utilities.Messages.*;

/***/
public class Controller {

    private static final int NUMBER_OF_PLAYERS = 2;

    private static final Logger LOG = Logger.getAnonymousLogger();
    private final Mode mode;
    private final List<PlayerController> players = new ArrayList<>();
    private PlayerController current;
    private Integer numberOfHumansReady;

    /**
     * @param mode .
     * @param difficulty .
     */
    public Controller(final Mode mode, final Difficulty difficulty) {
        Utilities.requireNonNull(mode, difficulty);
        this.mode = mode;
        LOG.addHandler(new HandlerImpl());
        IntStream.range(0, mode.getNumberOfHumans()).forEach(n -> players.add(n, new HumanController(difficulty, this)));
        IntStream.range(mode.getNumberOfHumans(), NUMBER_OF_PLAYERS).forEach(n -> { 
            players.add(n, new CpuController(difficulty)); 
            this.logg(HAS_SELECTED + players.get(n).getPlayer().getSelected()); 
        });
        current = players.get(0);
    }

    /**
     * @param question .
     */
    public void askOpponent(final Question question) {
        final boolean answer = getOpponent().ask(question);
        current.registerAnswer(question, answer);
        this.checkEndGame();
        this.changeTurn();
        this.startTurn();
    }

    /**
     * @param name .
     */
    public void guessCharacter(final String name) {
        final boolean answer = getOpponent().guess(name);
        current.registerAnswer(name, answer);
        this.checkEndGame();
        this.changeTurn();
        this.startTurn();
    }

    /**
     * @param player .
     * @param characterName .
     */
    public void select(final Player player, final String characterName) {
        player.select(characterName);
        numberOfHumansReady++;
        this.checkReady();
    }

    private void checkReady() {
        if (numberOfHumansReady == mode.getNumberOfHumans()) {
            this.startTurn();
        }
    } 

    private PlayerController getOpponent() {
        return players.get((players.indexOf(current) + 1) % NUMBER_OF_PLAYERS);
    }

    private void checkEndGame() {
        if (current.checkStatus() != PLAYING) {
            players.forEach(player -> player.endGame(player.equals(current) ? current.checkStatus() 
                    : (current.checkStatus() == WON ? LOST : WON)));
        }
    }

    private void changeTurn() {
        current = getOpponent();
    }

    private void startTurn() {
        current.play(this);
    }

    private String getName(final PlayerController player) {
        return (player instanceof HumanController ? "[HumanPlayer]" : "[CpuPlayer]") + players.indexOf(player);
    }

    private void logg(final String msg) {
        LOG.log(Level.INFO, msg, this.getName(current));
    }
}
