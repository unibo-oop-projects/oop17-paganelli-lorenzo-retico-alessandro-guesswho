package View;

/**
 * La GUI dovrà avere due campi per i bottoni: uno per quelli che sono ancora attivabili/disattivabili e un altro
 * dove si manterranno tutti i bottoni. In alternativa si può creare un set di Pair<Buttons,Boolean> dove boolean
 * indica se il bottone deve cambiare stato o meno (in seguito al metodo enableAllButtons).
 * Ricordarsi di disabilitare tutti i bottoni dopo aver fatto una domanda! 
 * @author alessandroretico
 *
 */
public interface GuessWhoView {
	/**
	 * Update the GUI
	 */
	void update();
	/**
	 * Allows to change remaining buttons state
	 * @param bool true to enable, false to disable
	 */
	void enableAllButtons(boolean bool);
	/**
	 * Show the question that the opponents ask for
	 * @param string the question
	 */
	/*
	 * Una volta risposto alla domanda, si chiamerà la funzione del controller checkGUIAnswer per controllare se 
	 * la risposta è corretta
	 */
	void showQuestion(String string);
	/**
	 * Show the answer to your question
	 * @param string the question you asked
	 * @param bool the answer of the opponents
	 */
	void showAnswer(String string, Boolean bool);
	/**
	 * Say to the player that its answer was wrong
	 * @param string the question you asked
	 * @param bool your answer
	 */
	/*
	 * Una volta cliccato sull OK si invia la risposta corretta al controller tramite answerReceived
	 */
	void wrongAnswer(String string, Boolean bool);
}