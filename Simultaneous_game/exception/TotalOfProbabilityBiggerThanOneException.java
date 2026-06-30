package game_theory.Simultaneous_game.exception;

public class TotalOfProbabilityBiggerThanOneException extends Exception{
    public TotalOfProbabilityBiggerThanOneException(){
        super("totality of probability distribution should equals 1");
    }
}
