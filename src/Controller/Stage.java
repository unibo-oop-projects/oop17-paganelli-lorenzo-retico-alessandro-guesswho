package Controller;

import static model.Ai.Difficulty.*;

import model.Ai.Difficulty;

public enum Stage {
	NORMAL(EASY,3),
	MASTER(HARD,1);
	
	final private Difficulty difficulty;
	final private int attempts;
	
	private Stage(Difficulty difficulty, int attempts) {
		this.difficulty = difficulty;
		this.attempts = attempts;
	}
	
	Difficulty getDifficulty() {
		return difficulty;
	}
	
	int getAttempts() {
		return attempts;
	}
}
