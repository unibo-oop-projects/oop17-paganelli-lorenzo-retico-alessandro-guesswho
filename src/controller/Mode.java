package controller;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Stream;

import model.Character;
import model.Player;
import model.PlayerImpl;
import utilities.Pair;
import utilities.Resources;
import view.GuessWhoView;
import view.GuessWhoViewImpl;
/**
 * 
 * An enumeration representing possible game's mode.
 *
 */
enum Mode {
    /**
     * Player versus computer mode.
     */
    PVSCOM(PlayerType.HUMAN, PlayerType.CPU),
    /**
     * Player versus player mode.
     */
    PVSP(PlayerType.HUMAN, PlayerType.HUMAN),
    /**
     * Computer versus computer mode.
     */
    COMVSCOM(PlayerType.CPU, PlayerType.CPU);

    private final PlayerType player1;
    private final PlayerType player2;

    Mode(final PlayerType player1, final PlayerType player2) { 
        this.player1 = player1;
        this.player2 = player2;
    }
    /**
     * Gets the infinite iterator of pairs of Player and Optional<GuessWhoView>.
     * @param observer the observer that require the iterator
     * @param stage the game's stage
     * @return an infinite iterator of pairs of Player and Optional<GuessWhoView>
     */
    public Iterator<Pair<Player, Optional<GuessWhoView>>> getIterator(final GuessWhoViewObserver observer, final Stage stage) {
        final Set<Character> characters = Resources.loadCharacters();
        final Pair<Player, Optional<GuessWhoView>> p1 = createPlayer(player1, stage, observer, characters);
        final Pair<Player, Optional<GuessWhoView>> p2 = createPlayer(player2, stage, observer, characters);
        return Stream.iterate(p1, p -> p.equals(p1) ? p2 : p1).iterator();
    }
    /**
     * Performs an action for each observer's player.
     * @param observer the observer on which perform the relative action
     */
    public void execute(final GuessWhoViewObserver observer) {
            player1.getConsumer().ifPresent(consumer -> consumer.accept(observer));
            player2.getConsumer().ifPresent(consumer -> consumer.accept(observer));
    }

    private static Pair<Player, Optional<GuessWhoView>> createPlayer(final PlayerType playerType, final Stage stage, final GuessWhoViewObserver observer, final Set<Character> characters) {
        final boolean isHuman = (playerType == PlayerType.HUMAN);
        final Player player = new PlayerImpl(characters, stage.getAttempts());
        if (!isHuman) {
            player.select(random(characters).getName());
        }
        return new Pair<>(player, isHuman ? Optional.of(new GuessWhoViewImpl(stage, observer)) : Optional.empty());
    }

    private static Character random(final Set<Character> characters) {
        final List<Character> list = new LinkedList<>(characters);
        Collections.shuffle(list);
        return list.get(0);
    }

    private enum PlayerType {
        HUMAN(Optional.empty()),
        CPU(Optional.of(observer -> observer.playerSelected()));

        private final Optional<Consumer<GuessWhoViewObserver>> consumer;
        PlayerType(final Optional<Consumer<GuessWhoViewObserver>> consumer) {
            this.consumer = consumer;
        }

        private Optional<Consumer<GuessWhoViewObserver>> getConsumer() {
            return this.consumer;
        }
    }
}
