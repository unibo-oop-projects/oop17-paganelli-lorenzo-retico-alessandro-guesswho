package controller.playercontroller;

import static utilities.Messages.*;
import model.character.Character;
import java.util.Optional;
import java.util.stream.Collectors;

import controller.gamecontroller.Controller;
import controller.gameoptions.Difficulty;
import controller.resources.Resources;
import model.player.*;
import model.question.Question;
import utilities.*;
import view.playerview.PlayerView;
import view.playerview.PlayerViewImpl;
import view.playerview.PlayerViewObserver;

/**
 * Implementation of a Human Player Controller.
 */
public class HumanController extends AbstractController implements PlayerController, PlayerViewObserver {

    private final PlayerView view;
    private final Difficulty difficulty;
    private final Controller controller;

    /**
     * Constructor.
     * @param difficulty 
     *              the game's difficulty
     * @param controller 
     *              the main controller of the game
     */
    public HumanController(final Difficulty difficulty, final Controller controller) {
        super(new PlayerBuilderImpl().setAttempts(difficulty.getAttempts()).setCharacters(Resources.getCharacters()).build());
        Utilities.requireNonNull(difficulty, controller);
        this.difficulty = difficulty;
        this.controller = controller;
        view = new PlayerViewImpl(this, difficulty.getAttempts(), getPlayer().availableQuestions().stream().collect(Collectors.toSet()));
        //view.updateQuestions(getPlayer().availableQuestions().stream().collect(Collectors.toSet()));
    }

    /**
     * @iheritDoc
     */
    @Override
    public void play() {
        view.setEnabled(true);
    }

    /**
     * @iheritDoc
     */
    @Override
    public boolean askPlayer(final Question question) throws InterruptedException {
        Utilities.requireNonNull(question);
        if (view.showQuestion(question.toString()) != super.askPlayer(question)) {
            view.showMessage(HUMAN_LIED);
        }
        return super.askPlayer(question);
    }

    /**
     * @iheritDoc
     */
    @Override
    public boolean guessPlayerCharacter(final String name) throws InterruptedException {
        Utilities.requireNonNull(name);
        if (view.showQuestion(CHARACTER_QUESTION_PREFIX + name + QUESTION_SUFFIX) != super.guessPlayerCharacter(name)) {
            view.showMessage(HUMAN_LIED);
        }
        return super.guessPlayerCharacter(name);
    }

    /**
     * @iheritDoc
     */
    @Override
    public void registerAnswer(final Question question, final boolean answer) throws InterruptedException {
        super.registerAnswer(question, answer);
        this.updateView(answer);
    }

    /**
     * @iheritDoc
     */
    @Override
    public void registerAnswer(final String name, final boolean answer) throws InterruptedException {
        super.registerAnswer(name, answer);
        if (!answer) {
            view.decreaseAttempts();
        }
        this.updateView(answer);
    }

    /**
     * @iheritDoc
     */
    @Override
    public void endGame(final Status status, final Optional<Character> opponentCharacter) {
        Utilities.requireNonNull(status, opponentCharacter);
        if (status == Status.OPPONENT_QUIT) {
            view.showErrorMessage(OPPONENT_QUIT);
        } else {
            view.close(status == Status.WON ? PLAYER_WON : PLAYER_LOST 
                    + (opponentCharacter.isPresent() ? OPPONENT_CHARACTER_WAS + opponentCharacter.get().getName() : ""));
        }
    }

    /**
     * @iheritDoc
     */
    @Override
    public void select(final String name) {
        Utilities.requireNonNull(name);
        view.setEnabled(false);
        getPlayer().select(name);
        controller.selected(this, name);
    }

    /**
     * @iheritDoc
     */
    @Override
    public void askOpponent(final Question question) {
        Utilities.requireNonNull(question);
        view.setEnabled(false);
        controller.askOpponent(question);
    }

    /**
     * @iheritDoc
     */
    @Override
    public void guessOpponentCharacter(final String name) {
        Utilities.requireNonNull(name);
        view.setEnabled(false);
        controller.guessOpponentCharacter(name);
    }

    /**
     * @iheritDoc
     */
    @Override
    public void exit() {
        controller.endGame(this);
    }

    private void updateView(final boolean answer) throws InterruptedException {
        view.showMessage(answer ? YES : NO);
        view.updateCharacters(getPlayer().getAvailables());
        if (difficulty != Difficulty.HARD) {
            view.updateQuestions(getPlayer().availableQuestions().stream().collect(Collectors.toSet()));
        }
    }

}
