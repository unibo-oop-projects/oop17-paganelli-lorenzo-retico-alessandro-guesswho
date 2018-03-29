package concurrentcontroller;

import java.lang.reflect.InvocationTargetException;
import java.util.*;
import java.util.logging.*;
import java.util.stream.IntStream;

import concurrentcontroller.playercontroller.CpuController;
import concurrentcontroller.playercontroller.HumanController;
import concurrentcontroller.playercontroller.PlayerController;
import model.question.Question;
import utilities.Utilities;

import static concurrentcontroller.playercontroller.PlayerController.Status.*;
import static utilities.Messages.*;

/***/
public class Controller implements PlayerViewObserver {

    private static final int NUMBER_OF_PLAYERS = 2;

    private static final Logger LOG = Logger.getAnonymousLogger();
    private final Mode mode;
    private final List<PlayerController> players = new ArrayList<>();
    private PlayerController current;
    private Integer numberOfHumansReady = 0;
    private int playerFinished;

    /**
     * Constructor.
     * @param mode .
     * @param difficulty .
     */
    public Controller(final Mode mode, final Difficulty difficulty) {
        Utilities.requireNonNull(mode, difficulty);
        this.mode = mode;
        LOG.addHandler(new HandlerImpl());
        IntStream.range(0, mode.getNumberOfHumans()).forEach(n -> players.add(n, new HumanController(difficulty, this)));
        IntStream.range(mode.getNumberOfHumans(), NUMBER_OF_PLAYERS).forEach(n -> { 
            players.add(n, new CpuController(difficulty, this)); 
            this.logg(players.get(n), HAS_SELECTED + players.get(n).getPlayer().getSelected().getName()); 
        });
        current = players.get(0);
        this.checkReady();
    }

    /**
     * @{inheritDoc}
     */
    @Override
    public void askOpponent(final Question question) {
            try {
                Utilities.requireNonNull(question);
                this.logg(current, question.toString());
                final boolean answer = getOpponent().ask(question);
                this.logg(getOpponent(), answer ? YES : NO);
                current.registerAnswer(question, answer);
                this.proceed();
            } catch (InvocationTargetException | InterruptedException e) {
                System.out.println(EXIT);
            }
    }

    /**
     * @{inheritDoc}
     */
    @Override
    public void guessCharacter(final String name) {
        try {
            Utilities.requireNonNull(name);
            logg(current, CHARACTER_QUESTION + name + QUESTION_SUFFIX);
            final boolean answer = getOpponent().guess(name);
            logg(getOpponent(), answer ? YES : NO);
            current.registerAnswer(name, answer);
            proceed();
        } catch (InvocationTargetException | InterruptedException e) {
            System.out.println(EXIT);
        }
    }

    /**
     * 
     *@{inheritDoc}
     *
     */
    @Override
    public void select(final PlayerController player, final String characterName) {
        Utilities.requireNonNull(player, characterName);
        player.getPlayer().select(characterName);
        logg(current.equals(player) ? current : getOpponent(), HAS_SELECTED + characterName);
        numberOfHumansReady++;
        checkReady();
    }
    /**
     * @{inheritDoc}
     */
    @Override
    public void finish() {
        playerFinished++;
        if (playerFinished == mode.getNumberOfHumans()) {
            //Thread.getAllStackTraces().entrySet().forEach(e -> e.getKey().interrupt());
            System.exit(0);
        }
    }

    /**
     * @{inheritDoc}
     */
    @Override
    public void close(final PlayerController player) {
        logg(player, EXIT);
        LOG.getHandlers()[0].close();
        finish();
        try {
            players.stream().filter(e -> !e.equals(player)).findFirst().get().endGame(OPPONENT_EXIT);
        } catch (InvocationTargetException | InterruptedException e) {
            System.out.println(e);
        }
    }

    private void checkReady() {
        if (numberOfHumansReady == mode.getNumberOfHumans()) {
            try {
                current.play();
            } catch  (InvocationTargetException | InterruptedException e) {
                System.out.println(EXIT);
            }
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
            try {
                current.play();
            } catch (InvocationTargetException | InterruptedException e) {
               System.out.println(EXIT);
            }
        }
    }

    private void endGame() {
        this.logg(current, current.checkStatus() == WON ? WIN : LOSE);
        this.logg(getOpponent(), current.checkStatus() == WON ? LOSE : WIN);
        LOG.getHandlers()[0].close();
        players.forEach(player -> {
            new Thread(() -> {
                try {
                    player.endGame(player.equals(current) ? current.checkStatus() : current.checkStatus() == WON ? LOST : WON);
                } catch (InvocationTargetException | InterruptedException e) {
                    System.out.println(EXIT);
                }
            }).start();
        });
    }

    private void logg(final PlayerController player, final String msg) {
        LOG.log(Level.INFO, msg, this.getName(player));
    }

    private String getName(final PlayerController player) {
        return (player instanceof HumanController ? "[Human]" : "[Cpu]") + "Player " + players.indexOf(player);
    }

}
