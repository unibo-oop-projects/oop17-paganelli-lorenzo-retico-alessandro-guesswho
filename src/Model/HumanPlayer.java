package Model;

import java.util.*;
import Controller.GuessWhoViewObserver;

public class HumanPlayer extends AbstractPlayer {
    
    private final GuessWhoViewObserver controller;
    
    public HumanPlayer(Set<Character> characters, GuessWhoViewObserver controller) {
        super(characters);
        this.controller = Objects.requireNonNull(controller);
    }

    @Override
    public void startTurn() {
        controller.enableGUI(true);
    }

    @Override
    public boolean answerTo(Attribute attribute) {
        return controller.askToGUI(attribute);
    }

    @Override
    public void answerReceived(boolean bool, Attribute attribute) {
        super.answerReceived(bool, attribute);
        controller.enableGUI(false);
        controller.endTurn();
    }

}
