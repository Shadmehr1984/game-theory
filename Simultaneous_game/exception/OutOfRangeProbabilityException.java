package game_theory.Simultaneous_game.exception;

public class OutOfRangeProbabilityException extends Exception {
    public OutOfRangeProbabilityException(){
        super("probability should between 0 and 1");
    }
}
