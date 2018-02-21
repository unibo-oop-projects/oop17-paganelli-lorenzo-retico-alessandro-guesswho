package Controller;

import java.util.function.BiConsumer;

/**
 */
public enum Action {

    /**
     */
	GUESS((controller,string)-> controller.tryGuess(string)),
	ASK((controller,string)-> controller.askOpponent(string));
	
	private BiConsumer<GuessWhoViewObserver,String> action;
	
	Action(BiConsumer<GuessWhoViewObserver,String> action){
		this.action = action;
	}
	
	BiConsumer<GuessWhoViewObserver,String> getAction(){
		return action;
	}
    
}
