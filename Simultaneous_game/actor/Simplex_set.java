package game_theory.Simultaneous_game.actor;

import java.util.ArrayList;

import game_theory.Simultaneous_game.exception.OutOfRangeProbabilityException;
import game_theory.Simultaneous_game.exception.TotalOfProbabilityBiggerThanOneException;

public class Simplex_set {
    private Actor actor;
    private ArrayList<Float> probability_distribution;

    public Simplex_set(Actor actor, ArrayList<Float> probability_distribution)
            throws Exception {
        this.actor = actor;
        this.probability_distribution = probability_distribution;
        this.validation();
    }

    private void validation() throws Exception{
        int sum = 0;
        for (Float probability : probability_distribution) {
            if (probability < 0 || probability > 1){
                throw new OutOfRangeProbabilityException();
            }
            sum += probability;
        }
        if (sum > 1.1) {
            this.probability_distribution = null;
            throw new TotalOfProbabilityBiggerThanOneException();
        }

    }

    public Float get_probability_distribution(int index) {
        return this.probability_distribution.get(index);
    }

    public ArrayList<Float> probability_distribution_getter() {
        return this.probability_distribution;
    }

    public void probability_distribution_setter(ArrayList<Float> probability_distribution) throws Exception{
        this.probability_distribution = probability_distribution;
        this.validation();
    }

    public Actor actor_getter() {
        return this.actor;
    }

    public void actor_setter(Actor actor) {
        this.actor = actor;
    }
}
