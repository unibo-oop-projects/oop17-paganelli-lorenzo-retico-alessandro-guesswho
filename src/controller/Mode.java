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
import model.TestModel;
import utilities.Pair;
import view.PlayerView;
/**
 * 
 * An enumeration representing possible game's mode.
 *
 */
enum Mode {
    /**
     * Player versus computer mode.
     */
    SINGLE_PLAYER(PlayerType.HUMAN, PlayerType.CPU),
    /**
     * Player versus player mode.
     */
    MULTIPLAYER(PlayerType.HUMAN, PlayerType.HUMAN),
    /**
     * Computer versus computer mode.
     */
    SIMULATION(PlayerType.CPU, PlayerType.CPU);

    private final PlayerType player1;
    private final PlayerType player2;

    Mode(final PlayerType player1, final PlayerType player2) { 
        this.player1 = player1;
        this.player2 = player2;
    }
    /**
     * Gets the infinite iterator of pairs of Player and Optional<PlayerView>.
     * @param observer the observer that require the iterator
     * @param difficulty the game's stage
     * @return an infinite iterator of pairs of Player and Optional<PlayerView>
     */
    public Iterator<Pair<Player, Optional<PlayerView>>> getIterator(final PlayerViewObserver observer, final Difficulty difficulty) {
        final Set<Character> characters = TestModel.demoPack(); //Resources.loadCharacters();
        final Pair<Player, Optional<PlayerView>> p1 = createPlayer(player1, difficulty, observer, characters);
        final Pair<Player, Optional<PlayerView>> p2 = createPlayer(player2, difficulty, observer, characters);
        return Stream.iterate(p1, p -> p.equals(p1) ? p2 : p1).iterator();
    }
    /**
     * Performs an action for each observer's player.
     * @param observer the observer on which perform the relative action
     */
    public void execute(final PlayerViewObserver observer) {
            player1.getConsumer().ifPresent(consumer -> consumer.accept(observer));
            player2.getConsumer().ifPresent(consumer -> consumer.accept(observer));
    }

    private static Pair<Player, Optional<PlayerView>> createPlayer(final PlayerType playerType, final Difficulty difficulty, final PlayerViewObserver observer, final Set<Character> characters) {
        final boolean isHuman = (playerType == PlayerType.HUMAN);
        final Player player = new PlayerImpl(characters, difficulty.getAttempts());
        if (!isHuman) {
            player.select(random(characters).getName());
        }
        return new Pair<>(player, isHuman ? null : Optional.empty()); //Optional.of(new PlayerViewImpl())
    }

    private static Character random(final Set<Character> characters) {
        final List<Character> list = new LinkedList<>(characters);
        Collections.shuffle(list);
        return list.get(0);
    }

    private enum PlayerType {
        HUMAN(Optional.empty()),
        CPU(Optional.of(observer -> observer.playerSelected()));

        private final Optional<Consumer<PlayerViewObserver>> consumer;
        PlayerType(final Optional<Consumer<PlayerViewObserver>> consumer) {
            this.consumer = consumer;
        }

        private Optional<Consumer<PlayerViewObserver>> getConsumer() {
            return this.consumer;
        }
    }
}
