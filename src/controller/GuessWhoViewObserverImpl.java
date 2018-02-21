package controller;


import java.util.Iterator;
import java.util.Optional;
import java.util.function.Consumer;

import utilities.Messages;
import view.GuessWhoView;
import model.Player;
import model.Ai;
import utilities.Attributes;

/**
 * GuessWhoViewObserv implementation.
 */
public class GuessWhoViewObserverImpl implements GuessWhoViewObserver {

    private final Iterator<Pair<Player, Optional<GuessWhoView>>> turn;
    private Pair<Player, Optional<GuessWhoView>> currentPlayer;
    private boolean ready;
    /**
     * GuessWhoViewObserverImpl's constructor.
     * @param mode the game's mode
     * @param stage the game's stage
     */
    public GuessWhoViewObserverImpl(final Mode mode, final Stage stage) {
        Ai.setDifficulty(stage.getDifficulty());
        this.turn = mode.getIterator(this, stage);
        currentPlayer = turn.next();
        mode.execute(this);
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public void playerSelected() {
        if (ready) {
            startTurn();
        } else {
            ready = true;
        }
     }
    /**
     * {@inheritDoc}
     */
    @Override
    public void askOpponent(final String question) {
        actionGUI(currentPlayer, view -> view.setEnabled(false));
        final Pair<Player, Optional<GuessWhoView>> opponent = turn.next();
        final boolean answer = this.askPlayer(opponent, question);
        actionGUI(currentPlayer, view -> view.showMessage(question.concat(Messages.EMPTY_LINE + (answer ? Messages.YES : Messages.NO)))); 
        currentPlayer.getX().filter(Attributes.fromQuestion(question), answer);
        actionGUI(currentPlayer, view -> view.update());
        changeTurn(opponent);
        startTurn();
    }
    /**
     * @{inheritDocs}
     */
    @Override
    public void tryGuess(final String character) {
        final Pair<Player, Optional<GuessWhoView>> opponent = turn.next();
        final boolean answer = this.hasGuessed(opponent, character);
        currentPlayer.getX().decreaseAttempts();
        if (currentPlayer.getX().getRemainingAttempts() == 0 || answer) {
            gameFinished(opponent, answer);
        } else {
            actionGUI(currentPlayer, view -> view.showMessage(Messages.DIDNT_GUESS));
            currentPlayer.getX().remove(character);
            actionGUI(currentPlayer, view -> view.update());
            changeTurn(opponent);
            startTurn();
        }
    }

    private void changeTurn(final Pair<Player, Optional<GuessWhoView>> nextPlayer) {
        currentPlayer = nextPlayer;
    }

    private void startTurn() {
        if (currentPlayer.getY().isPresent()) {
            currentPlayer.getY().get().setEnabled(true);
        } else {
            cpuAction();
        }
     }

    private void cpuAction() {
        final Pair<Action, String> action = Ai.play(currentPlayer.getX());
        action.getX().getAction().accept(this, action.getY());
    }

    private void gameFinished(final Pair<Player, Optional<GuessWhoView>> opponent, final boolean answer) {
        actionGUI(currentPlayer, view -> view.showMessage(answer ? Messages.WIN : Messages.LOSE + playerCharacter(opponent)));
        actionGUI(opponent, view -> view.showMessage((answer ? Messages.LOSE : Messages.OPPONENT_WRONG).concat(playerCharacter(currentPlayer))));
    }

    private boolean hasGuessed(final Pair<Player, Optional<GuessWhoView>> player, final String character) {
        final boolean answer = player.getX().getSelected().getName().equals(character);
        actionGUI(player, view -> checkAnswer(view.showQuestion(Messages.CHARACTER_QUESTION + character + Messages.QUESTION_SUFFIX), answer));
        return answer;
    }

    private boolean askPlayer(final Pair<Player, Optional<GuessWhoView>> player, final String question) {
        final boolean answer = player.getX().getSelected().has(Attributes.fromQuestion(question));
        actionGUI(player, view -> checkAnswer(view.showQuestion(question), answer));
        return answer;
    }

    private void checkAnswer(final boolean playerAnswer, final boolean rightAnswer) {
        if (playerAnswer != rightAnswer) {
            currentPlayer.getY().get().showMessage(Messages.LIAR);
        }
    }

    private void actionGUI(final Pair<Player, Optional<GuessWhoView>> player, final Consumer<GuessWhoView> consumer) {
        player.getY().ifPresent(view -> consumer.accept(view));
    }

    private String playerCharacter(final Pair<Player, Optional<GuessWhoView>> player) {
        return player.getX().getSelected().getName();
    }

}
