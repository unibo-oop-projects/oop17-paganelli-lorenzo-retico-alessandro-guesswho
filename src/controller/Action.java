package controller;

import java.util.function.BiConsumer;
/**
 * 
 * An enumeration representing possible player's action.
 *
 */
public enum Action {
        /**
         * Guess action.
         */
        GUESS((controller, string) -> controller.tryToGuess(string)),
        /**
         * Ask action.
         */
        ASK((controller, string) -> controller.askOpponent(string));

        private final BiConsumer<PlayerViewObserver, String> action;

        Action(final BiConsumer<PlayerViewObserver, String> action) {
            this.action = action;
        }
        /**
         * Obtain the action.
         * @return a BiConsumer, representing the action
         */
        public BiConsumer<PlayerViewObserver, String> getAction() {
            return action;
        }

}
