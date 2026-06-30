package game_theory.Simultaneous_game.exception;

public class OutcomesNotCalculatedException extends Exception{
    public OutcomesNotCalculatedException(){
        super("all outcomes should be calculated");
    }
}
