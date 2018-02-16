package Model;

import java.util.*;
import java.util.stream.Collectors;
import Controller.GuessWhoViewObserver;
import Utilities.Attributes;

public class CpuPlayer extends AbstractPlayer {

    private final GuessWhoViewObserver controller;
    private final Ai ai;
    
    public CpuPlayer(Set<Character> characters, GuessWhoViewObserver controller, Ai ai) {
        super(characters);
        this.controller = Objects.requireNonNull(controller);
        this.ai = Objects.requireNonNull(ai);
        super.select(characters.stream().collect(Collectors.toList())
                .get((int) (Math.random() * 100)%characters.size()));
    }

    @Override
    public void startTurn() {
        controller.askFor(Attributes.fromQuestion(ai.generateQuestion()));
    }

    @Override
    public boolean answerTo(Attribute attribute) {
        return super.getSelected().has(attribute);
    }

    @Override
    public void answerReceived(boolean bool, Attribute attribute) {
        super.answerReceived(bool, attribute);
        controller.endTurn();
    }

}
