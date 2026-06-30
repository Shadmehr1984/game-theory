package game_theory.Simultaneous_game.exception;

public class SomeDestinationActorsDontHaveSimplexSet extends Exception {
    public SomeDestinationActorsDontHaveSimplexSet(){
        super("actor should have simplex set for all other actors");
    }
}
