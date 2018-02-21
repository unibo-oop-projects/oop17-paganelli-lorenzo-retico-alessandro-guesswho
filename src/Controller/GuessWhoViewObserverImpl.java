package Controller;

import static utilities.Messages.*;

import java.util.Iterator;
import java.util.Optional;
import java.util.function.Consumer;

import View.GuessWhoView;
import model.*;
import utilities.Attributes;


public class GuessWhoViewObserverImpl implements GuessWhoViewObserver {

	final private Iterator<Pair<Player, Optional<GuessWhoView>>> turn;
    private Pair<Player, Optional<GuessWhoView>> currentPlayer;
    volatile private boolean ready = false;
    

    public GuessWhoViewObserverImpl(Mode mode, Stage stage) {
    		Ai.setDifficulty(stage.getDifficulty());
    		this.turn = mode.getIterator(this, stage);
    		currentPlayer = turn.next();
    		mode.execute(this);
    }
    
	@Override
	public void playerSelected() {
		if(ready) {
			startTurn();
		} else {
			ready = true;
		}
	}
	
	@Override
	public void askOpponent(String question) {
		actionGUI(currentPlayer,view -> view.setEnabled(false));
        Pair<Player, Optional<GuessWhoView>> opponent = turn.next();
        boolean answer = this.askPlayer(opponent, question);
        actionGUI(currentPlayer,view -> view.showMessage(question.concat(EMPTY_LINE + (answer ? YES:NO)))); 
        currentPlayer.getX().filter(Attributes.fromQuestion(question), answer);
        actionGUI(currentPlayer,view -> view.update());
        changeTurn(opponent);
        startTurn();

	}

	@Override
	public void tryGuess(String character) {
		Pair<Player, Optional<GuessWhoView>> opponent = turn.next();
		boolean answer = this.hasGuessed(opponent, character);
		currentPlayer.getX().decreaseAttempts();
		if(currentPlayer.getX().getRemainingAttempts() == 0 || answer) {
			gameFinished(opponent,answer);
		} else {
			actionGUI(currentPlayer, view -> view.showMessage(DIDNT_GUESS));
			currentPlayer.getX().remove(character);
			actionGUI(currentPlayer,view -> view.update());
			changeTurn(opponent);
			startTurn();
		}
	}

	 private void changeTurn(Pair<Player, Optional<GuessWhoView>> nextPlayer) {
			currentPlayer = nextPlayer;
		}
	 
	private void startTurn() {
		if(currentPlayer.getY().isPresent()) {
			currentPlayer.getY().get().setEnabled(true);
	     }  else {
	        	 cpuAction();
	     }
	}
		
	private void cpuAction() {
		Pair<Action,String> action = Ai.play(currentPlayer.getX());
		action.getX().getAction().accept(this, action.getY());
	}

	private void gameFinished(Pair<Player, Optional<GuessWhoView>> opponent, boolean answer) {
		System.out.println("finished");
		actionGUI(currentPlayer,view -> view.showMessage(answer ? WIN : LOSE + playerCharacter(opponent)));
		actionGUI(opponent,view -> view.showMessage((answer ? LOSE : OPPONENT_WRONG).concat(playerCharacter(currentPlayer))));
		System.exit(0);
	}

	private boolean hasGuessed(Pair<Player, Optional<GuessWhoView>> player, String character) {
		boolean answer = player.getX().getSelected().getName().equals(character);
		actionGUI(player, view -> checkAnswer(view.showQuestion(CHARACTER_QUESTION + character + QUESTION_SUFFIX),answer));
		return answer;
	}

	private boolean askPlayer(Pair<Player, Optional<GuessWhoView>> player, String question) {
		boolean answer = player.getX().getSelected().has(Attributes.fromQuestion(question));
	    actionGUI(player, view -> checkAnswer(view.showQuestion(question),answer));
	    return answer;
	}

	private void checkAnswer(boolean playerAnswer, boolean rightAnswer) {
		if(playerAnswer != rightAnswer) {
			currentPlayer.getY().get().showMessage(LIAR);
		}
	}
	    
	private void actionGUI(Pair<Player,Optional<GuessWhoView>> player, Consumer<GuessWhoView> consumer) {
		player.getY().ifPresent(view -> consumer.accept(view));
	}
		
	private String playerCharacter(Pair<Player,Optional<GuessWhoView>> player){
		return player.getX().getSelected().getName();
	}

}
