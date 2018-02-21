package Controller;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Stream;


import Model.Character;
import Model.Player;
import Model.PlayerImpl;
import View.GuessWhoView;
import View.GuessWhoViewImpl;

public enum Mode {
	
	PVSCOM(PlayerType.HUMAN, PlayerType.CPU),
	PVSP(PlayerType.HUMAN,PlayerType.HUMAN),
	COMVSCOM(PlayerType.CPU,PlayerType.CPU);
	
	PlayerType player1;
	PlayerType player2;
	
	private Mode(PlayerType player1, PlayerType player2) { 
		this.player1 = player1;
		this.player2 = player2;
	}

	public Iterator<Pair<Player,Optional<GuessWhoView>>> getIterator(GuessWhoViewObserver observer, Stage stage){
		Set<Character> characters = Resources.loadCharacters();
		Pair<Player,Optional<GuessWhoView>> p1 = createPlayer(player1,stage,observer,this,characters);
		Pair<Player,Optional<GuessWhoView>> p2 = createPlayer(player2,stage,observer,this,characters);
		return Stream.iterate(p1, p -> p.equals(p1) ? p2 : p1).iterator();
	}
	
	public void execute(GuessWhoViewObserver observer) {
		player1.getConsumer().ifPresent(consumer -> consumer.accept(observer));
		player2.getConsumer().ifPresent(consumer -> consumer.accept(observer));
	}
	
	private static Pair<Player,Optional<GuessWhoView>> createPlayer(PlayerType playerType,Stage stage,GuessWhoViewObserver observer,Mode mode,Set<Character>characters) {
				boolean isHuman = (playerType == PlayerType.HUMAN);
				final Player player = new PlayerImpl(characters,stage.getAttempts());
				if(!isHuman) {
					player.select(random(characters).getName());
				}
				return new Pair<>(player, isHuman ? Optional.of(new GuessWhoViewImpl(mode,observer)) : Optional.empty());
			}

			private static Character random(Set<Character> characters) {
				List<Character> list = new LinkedList<>(characters);
				Collections.shuffle(list);
				return list.get(0);
			}
	
	private enum PlayerType{
		
			HUMAN(Optional.empty()),
			CPU(Optional.of(observer-> observer.playerSelected()));
		
			Optional<Consumer<GuessWhoViewObserver>> consumer;
			
			private PlayerType(Optional<Consumer<GuessWhoViewObserver>> consumer) {
				this.consumer = consumer;
			}

			private Optional<Consumer<GuessWhoViewObserver>> getConsumer(){
				return this.consumer;
			}
			
		}
	
}
