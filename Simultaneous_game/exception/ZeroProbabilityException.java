package game_theory.Simultaneous_game.exception;

public class ZeroProbabilityException extends Exception {
    public ZeroProbabilityException(){
        super("probability most bigger than zero");
    }
}
