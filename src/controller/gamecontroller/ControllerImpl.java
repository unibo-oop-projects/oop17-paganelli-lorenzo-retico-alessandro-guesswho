package controller.gamecontroller;

import static utilities.Messages.*;
import java.util.*;
import java.util.logging.*;
import java.util.stream.IntStream;

import controller.gameoptions.Difficulty;
import controller.gameoptions.Modality;
import controller.playercontroller.*;
import controller.playercontroller.PlayerController.Status;
import controller.resources.*;
import model.question.Question;
import utilities.Utilities;
import view.StartingView;
import view.playerview.ViewPosition;

/**
 * Controller implementation.
 */
public class ControllerImpl implements Controller {

    private static final int NUMBER_OF_PLAYERS = 2;

    private static final Logger LOG = Logger.getAnonymousLogger();
    private final List<PlayerController> players = new ArrayList<>();
    private PlayerController current;
    private int numberOfPlayersReady;
    private int numberOfPlayersFinish;

    /**
     * Constructor.
     * @throws LoadingException 
     *              in case of error during character loading.
     * @param modality 
     *              the game's modality.
     * @param difficulty 
     *              the game's difficulty.
     */
    public ControllerImpl(final Modality modality, final Difficulty difficulty) throws LoadingException {
        Utilities.requireNonNull(modality, difficulty);
        LOG.addHandler(new HandlerImpl());
        Resources.load();
        ViewPosition.createPositions(modality);
        IntStream.range(0, NUMBER_OF_PLAYERS).forEach(n -> players.add(n, n < modality.getNumberOfHumans() 
                ? new HumanController(difficulty, this) : new CpuController(difficulty, this)));
        current = Utilities.getRandom(players);
        this.checkReady();
    }

    /**
     * @inheritDoc
     */
    @Override
    public void selected(final PlayerController player, final String characterName) {
        Utilities.requireNonNull(player, characterName);
        this.logg(player, HAS_SELECTED + characterName);
        numberOfPlayersReady++;
        this.checkReady();
    }

    /**
     * @inheritDoc
     */
    @Override
    public void askOpponent(final Question question) {
        try {
            Utilities.requireNonNull(question);
            this.logg(current, question.toString());
            final boolean answer = getOpponent().askPlayer(question);
            this.logg(getOpponent(), answer ? YES : NO);
            current.registerAnswer(question, answer);
            this.endTurn(current.getStatus());
        } catch (InterruptedException e) {
        }
    }

    /**
     * @inheritDoc
     */
    @Override
    public void guessOpponentCharacter(final String name) {
        try {
            Utilities.requireNonNull(name);
            this.logg(current, CHARACTER_QUESTION_PREFIX + name + QUESTION_SUFFIX);
            final boolean answer = getOpponent().guessPlayerCharacter(name);
            this.logg(getOpponent(), answer ? YES : NO);
            current.registerAnswer(name, answer);
            this.endTurn(current.getStatus());
        } catch (InterruptedException e) {
        }
    }

    /**
     * @inheritDoc
     */
    @Override
    public void quitGame(final PlayerController player) {
        Utilities.requireNonNull(player);
        this.logg(player.equals(current) ? current : getOpponent(), EXIT);
        (player.equals(current) ? getOpponent() : current).endGame(Status.OPPONENT_QUIT, 
                Optional.empty());
        LOG.getHandlers()[0].close();
    }
    /**
     * @inheritDoc
     */
    @Override
    public void finishedGame() {
        numberOfPlayersFinish++;
        if (numberOfPlayersFinish == NUMBER_OF_PLAYERS) {
            new StartingView();
        }
    }

    private void endTurn(final Status status) {
        if (status != Status.PLAYING) {
            final Status opponentStatus = status == Status.WON ? Status.LOST : Status.WON;
            this.logg(current, status.name().toLowerCase(Locale.ITALIAN));
            this.logg(getOpponent(), opponentStatus.name().toLowerCase(Locale.ITALIAN));
            current.endGame(status, Optional.of(getOpponent().getSelected()));
            getOpponent().endGame(opponentStatus, Optional.of(current.getSelected()));
            LOG.getHandlers()[0].close();
        } else {
            current = getOpponent();
            current.play();
        }
    }

    private void logg(final PlayerController player, final String msg) {
        LOG.log(Level.INFO, msg, this.getName(player));
    }

    private String getName(final PlayerController player) {
        return (player instanceof HumanController ? "[Human]" : "[Cpu]") + "Player " 
                + (players.indexOf(player) == -1 ? players.size() : players.indexOf(player));
    }

    private void checkReady() {
        if (numberOfPlayersReady == NUMBER_OF_PLAYERS && players.size() == NUMBER_OF_PLAYERS) {
            current.play();
        }
    } 

    private PlayerController getOpponent() {
        return players.get((players.indexOf(current) + 1) % NUMBER_OF_PLAYERS);
    }

}
