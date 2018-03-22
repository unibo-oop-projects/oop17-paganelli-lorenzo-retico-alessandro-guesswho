package controller;

import static utilities.Messages.*;
import model.*;
import view.PlayerView;
import view.PlayerViewImpl;
import java.util.Set;
import controller.GuessWhoController.Status;
import model.Character;
import utilities.Utilities;

/***/
public final class ControllerFactory {

    /**
     * @param characters .
     * @param difficulty .
     * @return .
     */
    public PlayerController basic(final Set<Character> characters, final Difficulty difficulty) {
        return new BasicPlayerController(new PlayerImpl(characters, difficulty.getAttempts()));
    }

    /**
     * @param characters .
     * @param difficulty .
     * @param controller .
     * @return .
     */
    public PlayerController withView(final Set<Character> characters, final Difficulty difficulty, final GuessWhoController controller) {
        return new BasicPlayerController(new PlayerImpl(characters, difficulty.getAttempts())) {

            private final PlayerView view = new PlayerViewImpl(difficulty, controller, super.getPlayer());
            @Override
            public void play(final GuessWhoController controller) {
                view.setEnabled(true);
            }
            @Override
            public boolean ask(final String question) {
                if (view.showQuestion(question) != super.ask(question)) {
                    view.showMessage(LIAR);
                }
                return super.ask(question);
            }
            @Override
            public void registerAnswer(final String question, final boolean answer) {
                super.registerAnswer(question, answer);
                view.showMessage(question.concat(EMPTY_LINE + (answer ? YES : NO)));
                view.update();
            }
            @Override
            public void endGame(final Status status) {
                view.gameFinished("you " + status.name());
            }
        };
    }

    static class BasicPlayerController implements PlayerController {

        private final Player player;
        private boolean hasGuessed;

       BasicPlayerController(final Player p) {
            Utilities.requireNonNull(p);
            player = p;
        }
        @Override
        public Player getPlayer() {
            return player;
        }
        @Override
        public void play(final GuessWhoController controller) {
            Utilities.requireNonNull(controller);
            Ai.nextMove(player).accept(controller);
        }
        @Override
        public void select(final String name) {
            player.select(name);
        }
        @Override
        public boolean ask(final String question) {
            Utilities.requireNonNull(question);
            return question.contains(CHARACTER_QUESTION) 
                    ? player.getSelected().getName().equals(this.nameFromQuestion(question))
                    : player.getSelected().has(Attributes.fromQuestion(question));
        }
        @Override
        public void registerAnswer(final String question, final boolean answer) {
            Utilities.requireNonNull(question, answer);
            if (question.contains(QUESTION_PREFIX) || question.contains(GENDER_QUESTION_PREFIX)) {
                player.filter(Attributes.fromQuestion(question), answer);
            } else if (!answer) {
                player.decreaseAttempts();
                player.remove(this.nameFromQuestion(question));
            } else {
                hasGuessed = true;
            }
        }
        @Override
        public boolean hasWon() {
            return hasGuessed; //|| player.getAvailables().size() == 1;
        }
        @Override
        public void endGame(final Status status) {
        }

        @Override
        public int getRemainingAttempts() {
            return player.getRemainingAttempts();
        }

        private String nameFromQuestion(final String question) {
            return question.replace(CHARACTER_QUESTION, "").replace(QUESTION_SUFFIX, "");
        }
    }

}
