package concurrentcontroller.playercontroller;

import java.lang.reflect.InvocationTargetException;

import concurrentcontroller.PlayerViewObserver;
import model.player.Player;
import model.question.Question;
import utilities.Utilities;

/***/
abstract class AbstractPlayerController implements PlayerController {

    private final PlayerViewObserver controller;
    private final Player player;
    private boolean hasGuessed;


    AbstractPlayerController(final Player player, final PlayerViewObserver controller) {
        Utilities.requireNonNull(player, controller);
        this.player = player;
        this.controller = controller;
    }

    @Override
    public abstract void play() throws InvocationTargetException, InterruptedException;

    @Override
    public boolean ask(final Question question) throws InvocationTargetException, InterruptedException {
        Utilities.requireNonNull(question);
        return player.getSelected().has(question.toAttribute());
    }

    @Override
    public boolean guess(final String name) throws InvocationTargetException, InterruptedException {
        Utilities.requireNonNull(name);
        return player.getSelected().getName().equals(name);
    }

    @Override
    public void registerAnswer(final Question question, final boolean answer) throws InvocationTargetException, InterruptedException {
        Utilities.requireNonNull(question, answer);
        player.filter(question.toAttribute(), answer);
    }

    @Override
    public void registerAnswer(final String name, final boolean answer) throws InvocationTargetException, InterruptedException {
        Utilities.requireNonNull(name, answer);
        if (!answer) {
            player.remove(name);
        } else {
            hasGuessed = true;
        }
    }

    @Override
    public Status checkStatus() {
        return hasGuessed ? Status.WON : (player.getRemainingAttempts() == 0 ? Status.LOST : Status.PLAYING);
    }

    @Override
    public void endGame(final Status status) throws InvocationTargetException, InterruptedException {
    }

    public Player getPlayer() {
        return player;
    }

    protected PlayerViewObserver getController() {
        return controller;
    }

}
