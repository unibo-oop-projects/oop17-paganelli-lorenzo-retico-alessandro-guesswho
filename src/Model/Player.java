package Model;

import java.util.*;

public interface Player {
	
	/**
	 * Communicate to the player to start its turn
	 */
	/*
	 * Se è umano dovrà dire al controller di attivare la GUI tramite il metodo enableGUI, se è CPU bisognerà 
	 * selezionare un attributo random da passare al metodo askFor del controller
	 */
	void startTurn();
	/**
	 *Answer to the opponents question
	 * @param attribute the attribute
	 * @return true if the character has the attribute
	 */
	boolean answerTo(Attribute attribute);
	/**
	 * Update the available characters according to the answer obtained.
	 * @param bool the answer
	 * @param attribute the attribute required
	 */
	/*
	 * Dopo aver aggiornato i dati bisognerà comunicare al controller di aggiornare la GUI (con updateGUI) e successivamente
	 * dire al controller che il turno è terminato
	 */
	void answerReceived(boolean bool, Attribute attribute);
	/**
	 * Ask to the player if  the param character is its character
	 * @param character, the player's character according to the opponents
	 * @return true if the param character is the player's character
	 */
	boolean guessCharacter(Character character);
	/**
	 * Select the player character.
	 * @param character the character selected.
	 */
	void select(Character character);
	/**
	 * Ask to the player who is its character
	 * @return the character of the player
	 */
    Character getSelected();
    /**
     * Ask the available characters
     * @return the available characters
     */
    Set<Character> getAvailables();
    /**
     * Ask the available questions
     * @return the available questions
     */
    Set<String> availableQuestions();
}
