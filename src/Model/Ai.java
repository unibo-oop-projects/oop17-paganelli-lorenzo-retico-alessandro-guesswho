package Model;

public interface Ai {
    
    public enum Difficulty {
        NORMAL, MASTER;
    }
    
    String generateQuestion();

}
