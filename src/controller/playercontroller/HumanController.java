package controller.playercontroller;

import static utilities.Messages.*;
import model.character.Character;
import java.util.Optional;
import java.util.stream.Collectors;
import controller.gamecontroller.Controller;
import controller.gameoptions.*;
import controller.resources.Resources;
import model.player.*;
import model.question.*;
import utilities.*;
import view.playerview.*;

/**
 * Implementation of a Human Player Controller.
 */
public class HumanController extends AbstractController implements PlayerViewObserver {

    private final PlayerView view;
    private final Controller controller;

    /**
     * Constructor.
     * @param controller 
     *              the main controller of the game
     */
    public HumanController(final Controller controller) {
        super(new PlayerBuilder().setAttempts(GameSettings.getDifficulty().getAttempts()).setCharacters(Resources.getCharacters()).build());
        Utilities.requireNonNull(controller);
        this.controller = controller;
        view = new PlayerViewImpl(this, GameSettings.getDifficulty().getAttempts(), 
                QuestionFactory.possibleQuestions(getPlayer()).stream().collect(Collectors.toSet()));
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
        final boolean answer = super.askPlayer(question);
        if (view.showQuestion(question.toString()) != answer) {
            view.showMessage(HUMAN_LIED);
        }
        return answer;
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
    public void endGame(final Status status, final Optional<Character> opponentCharacter) {
        Utilities.requireNonNull(status, opponentCharacter);
        if (status == Status.OPPONENT_QUIT) {
            view.showErrorMessage(OPPONENT_QUIT);
        } else {
            view.close(status == Status.WON ? PLAYER_WON : PLAYER_LOST + (opponentCharacter.isPresent() 
                    ? OPPONENT_CHARACTER_WAS + opponentCharacter.get().getName() : ""));
        }
    }

    /**
     * @iheritDoc
     */
    @Override
    public void select(final String name) {
        Utilities.requireNonNull(name);
        view.setEnabled(false);
        getPlayer().select(getPlayer().getRemaining().stream().filter(c -> c.getName().equals(name)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("The name does not match any Character: " + name)));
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
    public void quit() {
        controller.quit(this);
    }

    private void updateView(final boolean answer) throws InterruptedException {
        view.showMessage(answer ? YES : NO);
        view.updateAttempts(getPlayer().getRemainingAttempts());
        view.updateCharacters(getPlayer().getRemaining().stream().map(c -> c.getName()).collect(Collectors.toSet()));
        if (GameSettings.getDifficulty() != Difficulty.HARD) {
            view.updateQuestions(QuestionFactory.possibleQuestions(getPlayer()).stream().collect(Collectors.toSet()));
        }
    }

}
