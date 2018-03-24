package controller;

import java.util.*;
import java.util.logging.*;
import java.util.stream.IntStream;
import controller.playercontroller.*;
import model.player.Player;
import model.question.Question;
import utilities.Utilities;
import static controller.playercontroller.PlayerController.Status.*;
import static utilities.Messages.*;

/***/
public class Controller implements PlayerViewObserver {

    private static final int NUMBER_OF_PLAYERS = 2;

    private static final Logger LOG = Logger.getAnonymousLogger();
    private final Mode mode;
    private final List<PlayerController> players = new ArrayList<>();
    private PlayerController current;
    private Integer numberOfHumansReady = 0;

    /**
     * @param mode .
     * @param difficulty .
     */
    public Controller(final Mode mode, final Difficulty difficulty) {
        Utilities.requireNonNull(mode, difficulty);
        this.mode = mode;
        LOG.addHandler(new HandlerImpl2());
        IntStream.range(0, mode.getNumberOfHumans()).forEach(n -> players.add(n, new HumanController(difficulty, this)));
        IntStream.range(mode.getNumberOfHumans(), NUMBER_OF_PLAYERS).forEach(n -> { 
            players.add(n, new CpuController(difficulty)); 
            this.logg(players.get(n), HAS_SELECTED + players.get(n).getPlayer().getSelected().getName()); 
        });
        current = players.get(0);
        this.checkReady();
    }

    /**
     * @param question .
     */
    public void askOpponent(final Question question) {
        Utilities.requireNonNull(question);
        this.logg(current, question.toString());
        final boolean answer = getOpponent().ask(question);
        this.logg(getOpponent(), answer ? YES : NO);
        current.registerAnswer(question, answer);
        this.proceed();
    }

    /**
     * @param name .
     */
    public void guessCharacter(final String name) {
        Utilities.requireNonNull(name);
        this.logg(current, CHARACTER_QUESTION + name + QUESTION_SUFFIX);
        final boolean answer = getOpponent().guess(name);
        this.logg(getOpponent(), answer ? YES : NO);
        current.registerAnswer(name, answer);
        this.proceed();
    }

    /**
     * @param player .
     * @param characterName .
     */
    public void select(final Player player, final String characterName) {
        Utilities.requireNonNull(player, characterName);
        player.select(characterName);
        this.logg(current.getPlayer().equals(player) ? current : getOpponent(), HAS_SELECTED + characterName);
        numberOfHumansReady++;
        this.checkReady();
    }

    private void checkReady() {
        if (numberOfHumansReady == mode.getNumberOfHumans()) {
            current.play(this);
        }
    } 

    private PlayerController getOpponent() {
        return players.get((players.indexOf(current) + 1) % NUMBER_OF_PLAYERS);
    }

    private void proceed() {
        if (current.checkStatus() != PLAYING) {
            this.endGame();
        } else {
            current = getOpponent();
            current.play(this);
        }
    }

    private void endGame() {
        players.forEach(player -> 
        player.endGame(player.equals(current) ? current.checkStatus() : current.checkStatus() == WON ? LOST : WON));
        this.logg(current, current.checkStatus() == WON ? WIN : LOSE);
        LOG.getHandlers()[0].close();
    }

    private void logg(final PlayerController player, final String msg) {
        LOG.log(Level.INFO, msg, this.getName(player));
    }

    private String getName(final PlayerController player) {
        return (player instanceof HumanController ? "[Human]" : "[Cpu]") + "Player " + players.indexOf(player);
    }

}
