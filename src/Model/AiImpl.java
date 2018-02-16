package Model;

import java.util.stream.Collectors;

public class AiImpl implements Ai {
    
    private final Difficulty difficulty = Difficulty.NORMAL;
    private final Player player;
    
    public AiImpl(Player player) {
        this.player = player;
    }

    @Override
    public String generateQuestion() {
        return difficulty == Difficulty.NORMAL ? player.availableQuestions().stream()
                    .collect(Collectors.toList())
                    .get((int) ((Math.random() * 100)%player.availableQuestions().size()))
                    : null;
    }

}
