package Model;

import java.util.Set;

public class AbstractPlayer implements Player {

    @Override
    public void startTurn() {
        // TODO Auto-generated method stub

    }

    @Override
    public boolean answerTo(Attribute attribute) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public void answerReceived(boolean bool, Attribute attribute) {
        // TODO Auto-generated method stub

    }

    @Override
    public boolean guessCharacter(Character character) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public void select(Character character) {
        // TODO Auto-generated method stub

    }

    @Override
    public Character getSelected() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Set<Character> getAvailables() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Set<String> availableQuestions() {
        // TODO Auto-generated method stub
        return null;
    }

}
