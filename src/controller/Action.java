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
        GUESS((controller, string) -> controller.tryGuess(string)),
        /**
         * Ask action.
         */
        ASK((controller, string) -> controller.askOpponent(string));

        private final BiConsumer<PayerViewObserver, String> action;

        Action(final BiConsumer<PayerViewObserver, String> action) {
            this.action = action;
        }
        /**
         * Obtain the action.
         * @return a BiConsumer, representing the action
         */
        public BiConsumer<PayerViewObserver, String> getAction() {
            return action;
        }

}
