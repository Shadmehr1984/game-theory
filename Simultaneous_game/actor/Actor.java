package game_theory.Simultaneous_game.actor;

import java.util.ArrayList;
import java.util.HashMap;

public class Actor {
    private int actor_id;
    private String name;
    private ArrayList<Original_move> original_moves;
    private ArrayList<Mixed_move> mixed_moves;
    private Original_move dominanting_action;
    private ArrayList<Simplex_set> simplex_sets;
    private HashMap<Original_move, Float> original_moves_outcome;
    private HashMap<Mixed_move, Float> mixed_moves_outcome;
    private ArrayList<Original_move> best_reponses;

    public Actor(int actor_id, String name) {
        this.actor_id = actor_id;
        this.name = name;
        this.original_moves = new ArrayList<Original_move>();
        this.mixed_moves = new ArrayList<Mixed_move>();
        this.dominanting_action = null;
        this.simplex_sets = new ArrayList<Simplex_set>();
        this.original_moves_outcome = new HashMap<Original_move, Float>();
        this.mixed_moves_outcome = new HashMap<Mixed_move, Float>();
        this.best_reponses = new ArrayList<Original_move>();
    }

    public Actor(int actor_id, String name, ArrayList<Original_move> original_moves, ArrayList<Mixed_move> mixed_moves,
            ArrayList<Simplex_set> simplex_sets) {
        this.actor_id = actor_id;
        this.name = name;
        this.original_moves = original_moves;
        this.mixed_moves = mixed_moves;
        this.dominanting_action = null;
        this.simplex_sets = simplex_sets;
        this.original_moves_outcome = new HashMap<Original_move, Float>();
        this.mixed_moves_outcome = new HashMap<Mixed_move, Float>();
        this.best_reponses = new ArrayList<Original_move>();
    }

    public float calculate_action_probability(ArrayList<Integer> actors_move) {
        float probability = 1;
        for (Simplex_set simplex_set : this.simplex_sets) {
            int destination_actor_id = -1;
            // find actor_id of current simplex set
            destination_actor_id = simplex_set.actor_getter().actor_id_getter();
            // get original_move_id of that actor
            int destination_actor_original_move_id = actors_move.get(destination_actor_id);
            float destination_actor_original_move_probability = 0;
            // find that original move probability
            destination_actor_original_move_probability = simplex_set
                    .get_probability_distribution(destination_actor_original_move_id);
            probability *= destination_actor_original_move_probability;
        }
        return probability;
    }

    public void add_to_mixed_moves_outcome(Mixed_move mixed_move, float outcome){
        this.mixed_moves_outcome.put(mixed_move, outcome);
    }

    public void add_to_original_moves_outcome(Original_move original_move, float outcome) {
        this.original_moves_outcome.put(original_move, outcome);
    }

    public float get_original_move_outcome(Original_move original_move){
        return this.original_moves_outcome.get(original_move);
    }

    public void add_to_best_reponses(Original_move original_move) {
        this.best_reponses.add(original_move);
    }

    public void add_to_mixed_moves(Mixed_move mixed_move){
        this.mixed_moves.add(mixed_move);
    }

    public void add_simplex_set(Simplex_set simplex_set) {
        this.simplex_sets.add(simplex_set);
    }

    public void add_original_move(int original_move_id, String description) {
        this.original_moves.add(new Original_move(original_move_id, description));
    }

    public void add_original_move(Original_move original_move) {
        this.original_moves.add(original_move);
    }

    public Original_move get_original_move(int index) {
        return this.original_moves.get(index);
    }

    public int original_moves_size_getter() {
        return this.original_moves.size();
    }

    public ArrayList<Original_move> original_moves_getter() {
        return this.original_moves;
    }

    public void original_moves_setter(ArrayList<Original_move> original_moves) {
        this.original_moves = original_moves;
    }

    public int actor_id_getter() {
        return this.actor_id;
    }

    public void actor_id_setter(int actor_id) {
        this.actor_id = actor_id;
    }

    public String name_getter() {
        return this.name;
    }

    public void name_setter(String name) {
        this.name = name;
    }

    public Original_move dominanting_action_getter() {
        return this.dominanting_action;
    }

    public void dominanting_action_setter(Original_move dominanting_action) {
        this.dominanting_action = dominanting_action;
    }

    public ArrayList<Simplex_set> simplex_sets_getter() {
        return this.simplex_sets;
    }

    public void simplex_sets_setter(ArrayList<Simplex_set> simplex_sets) {
        this.simplex_sets = simplex_sets;
    }

    public ArrayList<Mixed_move> mixed_moves_getter() {
        return this.mixed_moves;
    }

    public void mixed_moves_setter(ArrayList<Mixed_move> mixed_moves) {
        this.mixed_moves = mixed_moves;
    }

    public ArrayList<Original_move> best_reponses_getter() {
        return this.best_reponses;
    }

    public void best_reponses_setter(ArrayList<Original_move> best_reponses) {
        this.best_reponses = best_reponses;
    }

    public HashMap<Original_move, Float> original_moves_outcome_getter() {
        return this.original_moves_outcome;
    }

    public void original_moves_outcome_setter(HashMap<Original_move, Float> original_moves_outcome) {
        this.original_moves_outcome = original_moves_outcome;
    }

    public HashMap<Mixed_move, Float> mixed_moves_outcome_getter(){
        return this.mixed_moves_outcome;
    }

    public void mixed_moves_outcome_setter(HashMap<Mixed_move, Float> mixed_moves_outcome){
        this.mixed_moves_outcome = mixed_moves_outcome;
    }
}
