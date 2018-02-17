package Controller;

import Model.Attribute;

public interface GuessWhoViewObserver {
	/**
	 * The actual turn is finished.
	 */
	public void endTurn();
	/**
	 * The player ask to the opponent to answer to the question about the attribute.
	 * @param attribute, the attribute that the actual player want to know.
	 */
	public void askFor(Attribute attribute);
	/**
	 * The player has answered to the question.
	 * @param answer, the opponent's answer.
	 * @param attribute, the attribute the player ask about.
	 */
	public void answerReceived(Boolean answer, Attribute attribute);
	/**
	 * The player try to guess the opponent character.
	 * @param character, the character that the player think its opponent has selected.
	 */
	public void tryToGuess(Character character);
	/**
	 * Players say Controller that they have selected their character, to allow the game to start
	 */
	public void playerSelected();
	/**
	 * Controller says GUI how to change its status.
	 * @param bool, how to change the status of the GUI.
	 */
	public void enableGUI(boolean bool);
	/**
	 * Controller says GUI to show the answer to the question
	 * @param question, the question asked to the opponent
	 * @param answer, the answer to the question
	 */
	public void showAnswer(String question, boolean answer);
	/**
	 * Controller say GUI to show the question.
	 * @param attribute, the attribute the opponent ask about.
	 * @return true if the character has the attribute, false else.
	 */
	public boolean askToGUI(Attribute attribute);
	
}
