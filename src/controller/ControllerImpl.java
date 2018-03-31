package controller;

import static utilities.Messages.*;
import java.util.*;
import java.util.logging.*;
import java.util.stream.IntStream;
import controller.playercontroller.*;
import controller.playercontroller.PlayerController.Status;
import model.question.Question;
import utilities.Utilities;
import utilities.resources.LoadCharacterException;
import utilities.resources.Resources;
import view.StartingView;

/***/
public class ControllerImpl implements Controller {

    private static final int NUMBER_OF_PLAYERS = 2;

    private static final Logger LOG = Logger.getAnonymousLogger();
    private final List<PlayerController> players = new ArrayList<>();
    private PlayerController current;
    private Integer numberOfPlayersReady = 0;

    /**
     * @param mode .
     * @param difficulty .
     * @throws LoadCharacterException .
     */
    public ControllerImpl(final Modality mode, final Difficulty difficulty) throws LoadCharacterException {
        Utilities.requireNonNull(mode, difficulty);
        LOG.addHandler(new HandlerImpl());
        Resources.loadResource();
        IntStream.range(0, NUMBER_OF_PLAYERS).forEach(n -> players.add(n, n < mode.getNumberOfHumans() 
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
        new StartingView();
    }

    private void endTurn(final Status status) {
        if (status != Status.PLAYING) {
            this.logg(current, status.name().toLowerCase(Locale.ITALIAN));
            /*---------- PER ASPETTARE CHE ENTRAMBI SIANO USCITI ----------*/
            //Deccommenta:
            //SwingUtilities.invokeLater(() -> current.endGame(status));
            //e commenta:
            current.endGame(status, Optional.of(getOpponent().getSelected()));
            //+ nel metodo "close" della view setta il boolean modal di DialogFactory.showMessageDialog() a "true"
            getOpponent().endGame(status == Status.WON ? Status.LOST : Status.WON, Optional.of(current.getSelected()));
            LOG.getHandlers()[0].close();
            //new StartingView();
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
