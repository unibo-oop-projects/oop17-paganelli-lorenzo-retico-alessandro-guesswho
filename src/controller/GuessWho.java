package controller;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import utilities.Messages;
import utilities.Pair;
import utilities.Resources;
import utilities.Utilities;
import view.PlayerView;
import view.PlayerViewImpl;
import model.ai.Ai;
import model.attribute.AttributeFactory;
import model.character.Character;
import model.player.Player;
import model.player.PlayerImpl;
import model.question.Question;
/**
 * 
 * PlayerViewObserver's implementation.
 *
 */
public class GuessWho implements PlayerViewObserver {

    private static final Logger LOG = Logger.getAnonymousLogger();
    private static final int NUMBER_OF_PLAYERS = 2;
    private Player player1;
    private final Iterator<Pair<Player, Optional<PlayerView>>> rounds;
    private Pair<Player, Optional<PlayerView>> currentPlayer;
    private int numberOfHumansReady;
    private final int numberOfHumans;


    GuessWho(final Mode mode, final Difficulty difficulty) {
        Utilities.requireNonNull(mode, difficulty);
        Ai.setAbility(difficulty.getCpuAbility());
        LOG.addHandler(new HandlerImpl());
        numberOfHumans = mode.getNumberOfHumans();
        numberOfHumansReady = 0;
        final Set<Character> characters = Resources.demoPack();
        //final Set<Character> characters = Resources.loadCharacters();
        final List<Pair<Player, Optional<PlayerView>>> players = IntStream.range(0, NUMBER_OF_PLAYERS).
              <Pair<Player, Optional<PlayerView>>>mapToObj(n -> {
                  final Player player = new PlayerImpl(characters, difficulty.getAttempts());
                  if (player1 == null) {
                      player1 = player;
                  }
                  return new Pair<>(player, n + 1 > numberOfHumans ? Optional.empty() : Optional.of(new PlayerViewImpl(difficulty, this, player))); 
                  }).collect(Collectors.toList());
        players.stream().filter(p -> !p.getY().isPresent()).forEach(p -> {
            final String character = Utilities.getRandom(p.getX().getAvailables()).getName();
            p.getX().select(character);
            LOG.log(Level.INFO, Messages.HAS_SELECTED + character, getPlayerLabel(p));
        });
        rounds = Stream.iterate(0, n -> (n + 1) % (NUMBER_OF_PLAYERS)).map(n -> players.get(n)).iterator();
        currentPlayer = rounds.next();
        checkReady();
    }
    /**
     * @inheritDoc
     */
    @Override
    public void askOpponent(final String question) {
        Utilities.requireNonNull(question);
        actionGUI(currentPlayer, view -> view.setEnabled(false));
        final Pair<Player, Optional<PlayerView>> opponent = rounds.next();
        final boolean answer = this.askPlayer(opponent, question);
        actionGUI(currentPlayer, view -> view.showMessage(question.concat(Messages.EMPTY_LINE + (answer ? Messages.YES : Messages.NO)))); 
        currentPlayer.getX().filter(AttributeFactory.fromQuestion(question), answer);
        actionGUI(currentPlayer, view -> view.update());
        LOG.log(Level.INFO, question, getPlayerLabel(currentPlayer));
        LOG.log(Level.INFO, answer ? Messages.YES : Messages.NO, getPlayerLabel(opponent));
        changeTurn(opponent);
        startTurn();
    }
    /**
     * @inheritDoc
     */
    @Override
    public void tryToGuess(final String character) {
        Utilities.requireNonNull(character);
        actionGUI(currentPlayer, view -> view.setEnabled(false));
        final Pair<Player, Optional<PlayerView>> opponent = rounds.next();
        final boolean answer = this.hasGuessed(opponent, character);
        currentPlayer.getX().decreaseAttempts();
        LOG.log(Level.INFO, Messages.CHARACTER_QUESTION + character + Messages.QUESTION_SUFFIX, getPlayerLabel(currentPlayer));
        LOG.log(Level.INFO, answer ? Messages.YES : Messages.NO, getPlayerLabel(opponent));
        if (currentPlayer.getX().getRemainingAttempts() == 0 || answer) {
            gameFinished(opponent, answer);
        } else {
            actionGUI(currentPlayer, view -> view.showMessage(Messages.DIDNT_GUESS));
            currentPlayer.getX().remove(character);
            actionGUI(currentPlayer, view -> view.update());
            changeTurn(opponent);
            startTurn();
        }
    }
    /**
     * @inheritDoc
     */
    @Override
    public synchronized void hasSelected(final String character, final Player player) {
       Utilities.requireNonNull(character, player);
       if (numberOfHumansReady == numberOfHumans) {
           throw new IllegalStateException("All Human Players has yet selected its player");
       }
       numberOfHumansReady++;
       LOG.log(Level.INFO, Messages.HAS_SELECTED + character, (player.equals(player1) ? "1" : "2").concat("[HumanPlayer]"));
       checkReady();
    }

    private void checkReady() {
        if (numberOfHumansReady == numberOfHumans) {
            startTurn();
        }
    }

    private void changeTurn(final Pair<Player, Optional<PlayerView>> nextPlayer) {
        currentPlayer = nextPlayer;
    }

    private void startTurn() {
        if (currentPlayer.getY().isPresent()) {
            currentPlayer.getY().get().setEnabled(true);
        } else {
            cpuAction();
        }
     }

    private void cpuAction() {
        Ai.nextMove(currentPlayer.getX()).accept(this);
    }

    private void gameFinished(final Pair<Player, Optional<PlayerView>> opponent, final boolean answer) {
        final String currentPlayerMessage = answer ? Messages.WIN : Messages.LOSE + playerCharacter(opponent);
        final String opponentMessage = (answer ? Messages.LOSE : Messages.OPPONENT_WRONG).concat(playerCharacter(currentPlayer));
        actionGUI(currentPlayer, view -> view.gameFinished(currentPlayerMessage));
        LOG.log(Level.INFO, currentPlayerMessage, getPlayerLabel(currentPlayer));
        actionGUI(opponent, view -> view.gameFinished(opponentMessage));
        LOG.log(Level.INFO, opponentMessage, getPlayerLabel(opponent));
        LOG.getHandlers()[0].close();
        System.exit(0);
    }

    private boolean hasGuessed(final Pair<Player, Optional<PlayerView>> player, final String character) {
        final boolean answer = player.getX().getSelected().getName().equals(character);
        actionGUI(player, view -> checkAnswer(player, view.showQuestion(Messages.CHARACTER_QUESTION + character + Messages.QUESTION_SUFFIX), answer));
        return answer;
    }

    private boolean askPlayer(final Pair<Player, Optional<PlayerView>> player, final String question) {
        final boolean answer = player.getX().getSelected().has(AttributeFactory.fromQuestion(question));
        actionGUI(player, view -> checkAnswer(player, view.showQuestion(question), answer));
        return answer;
    }

    private void checkAnswer(final Pair<Player, Optional<PlayerView>> player, final boolean playerAnswer, final boolean rightAnswer) {
        if (playerAnswer != rightAnswer) {
           player.getY().get().showMessage(Messages.LIAR);
        }
    }

    private void actionGUI(final Pair<Player, Optional<PlayerView>> player, final Consumer<PlayerView> consumer) {
        player.getY().ifPresent(view -> consumer.accept(view));
    }

    private String playerCharacter(final Pair<Player, Optional<PlayerView>> player) {
        return player.getX().getSelected().getName();
    }

    private String getPlayerLabel(final Pair<Player, Optional<PlayerView>> player) {
      final String number = player1.equals(player.getX()) ? "1" : "2";
      return number + (player.getY().isPresent() ? "[HumanPlayer]" : "[CPU]");
    }
    @Override
    public void askOpponent(Question question) {
        // TODO Auto-generated method stub
        
    }

}
