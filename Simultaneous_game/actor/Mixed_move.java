package game_theory.Simultaneous_game.actor;

import java.util.HashMap;

import game_theory.Simultaneous_game.exception.OutOfRangeProbabilityException;
import game_theory.Simultaneous_game.exception.TotalOfProbabilityBiggerThanOneException;
import game_theory.Simultaneous_game.exception.ZeroProbabilityException;

public class Mixed_move extends Move{
    private String description;
    private HashMap<Original_move, Float> probability_distribution;

    public Mixed_move(String description, HashMap<Original_move, Float> probability_distribution) throws Exception {
        this.description = description;
        this.probability_distribution = probability_distribution;
        this.validation();
    }

    private void validation() throws Exception {
        int sum = 0;
        for (Float probability : this.probability_distribution.values()) {
            if (probability == 0) {
                throw new ZeroProbabilityException();
            }
            if (probability < 0 || probability > 1) {
                throw new OutOfRangeProbabilityException();
            }
            sum += probability;
        }
        if (sum > 1.1) {
            this.probability_distribution = null;
            throw new TotalOfProbabilityBiggerThanOneException();
        }
    }

    public float get_original_move_probability(Original_move original_move){
        return this.probability_distribution.get(original_move);
    }

    public String description_getter() {
        return this.description;
    }

    public void description_setter(String description) {
        this.description = description;
    }

    public HashMap<Original_move, Float> probability_distribution_getter() {
        return probability_distribution;
    }

    public void probability_distribution_setter(HashMap<Original_move, Float> probability_distribution) throws Exception {
        this.probability_distribution = probability_distribution;
        this.validation();
    }
}
