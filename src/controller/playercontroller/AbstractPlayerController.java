package controller.playercontroller;

import controller.PlayerViewObserver;
import model.player.Player;
import model.question.Question;
import utilities.Utilities;

/***/
abstract class AbstractPlayerController implements PlayerController {

    private final Player player;
    private boolean hasGuessed;

    AbstractPlayerController(final Player player) {
        Utilities.requireNonNull(player);
        this.player = player;
    }

    @Override
    public abstract void play(PlayerViewObserver controller);

    @Override
    public boolean ask(final Question question) {
        Utilities.requireNonNull(question);
        return player.getSelected().has(question.toAttribute());
    }

    @Override
    public boolean guess(final String name) {
        Utilities.requireNonNull(name);
        return player.getSelected().getName().equals(name);
    }

    @Override
    public void registerAnswer(final Question question, final boolean answer) {
        Utilities.requireNonNull(question, answer);
        player.filter(question.toAttribute(), answer);
    }

    @Override
    public void registerAnswer(final String name, final boolean answer) {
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
    public void endGame(final Status status) {
    }

    public Player getPlayer() {
        return player;
    }

}
