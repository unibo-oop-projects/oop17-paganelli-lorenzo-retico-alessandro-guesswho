package controller.playercontroller;

import controller.*;
import model.player.*;
import model.question.Question;
import utilities.*;
import view.PlayerView;
import view.PlayerViewImpl;
import static utilities.Messages.*;

/**
 * 
 */
public class HumanController extends AbstractPlayerController implements PlayerController {

    private final PlayerView view;

    /**
     * @param diff .
     * @param controller .
     */
    public HumanController(final Difficulty diff, final PlayerViewObserver controller) {
        this(diff, new PlayerBuilderImpl().setAttempts(diff.getAttempts()).setCharacters(Resources.demoPack()).build(), 
                controller);
    }

    HumanController(final Difficulty diff, final Player player, final PlayerViewObserver controller) {
        super(player);
        view = new PlayerViewImpl(diff, controller, player);
        view.showMessage("please select your character");
    }

    /**
     * @inheritDoc
     */
    @Override
    public void play(final PlayerViewObserver controller) {
        view.setEnabled(true);
    }

    /**
     * @inheritDoc
     */
    @Override
    public boolean ask(final Question question) {
        if (view.showQuestion(question.toString()) != super.ask(question)) {
            view.showMessage(LIAR);
        }
        return super.ask(question);
    }

    /**
     * @param name .
     * @return .
     */
    public boolean guess(final String name) {
        if (view.showQuestion(CHARACTER_QUESTION + name + QUESTION_SUFFIX) != super.guess(name)) {
            view.showMessage(LIAR);
        }
        return super.guess(name);
    }

    /**
     * @param question . 
     * @param answer .
     */
    public void registerAnswer(final Question question, final boolean answer) {
        super.registerAnswer(question, answer);
        this.registerView(answer);
    }

    /**
     * @param name .
     * @param answer .
     */
    public void registerAnswer(final String name, final boolean answer) {
        super.registerAnswer(name, answer);
        this.registerView(answer);
    }

    /**
     * @param status .
     */
    public void endGame(final Status status) {
        view.showMessage(status.toString());
    }

    private void registerView(final boolean answer) {
        view.showMessage(answer ? "yes" : "no");
        view.update();
        view.setEnabled(false);
    }

}
