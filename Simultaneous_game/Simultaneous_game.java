package game_theory.Simultaneous_game;

import game_theory.Simultaneous_game.actor.*;
import game_theory.Simultaneous_game.exception.OutcomesNotCalculatedException;
import game_theory.Simultaneous_game.exception.SomeDestinationActorsDontHaveSimplexSet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Simultaneous_game {
    private int I;
    private String description;
    private ArrayList<Actor> actors;
    private HashMap<String, ArrayList<Integer>> output;
    private ArrayList<String> actions;

    public Simultaneous_game(int I, String description) {
        this.I = I;
        this.description = description;
        this.actors = new ArrayList<Actor>();
        this.output = new HashMap<String, ArrayList<Integer>>();
        this.actions = new ArrayList<String>();
    }

    public Simultaneous_game(int I, String description, ArrayList<Actor> actors,
            HashMap<String, ArrayList<Integer>> output, ArrayList<String> actions) throws Exception {
        this.I = I;
        this.description = description;
        this.actors = actors;
        this.output = output;
        this.actions = actions;
        this.calculate_dominanting_action();
        this.calculate_outcomes_for_all_actors();
        this.find_all_actor_best_reponses();
        this.calculate_all_actors_mixed_move_outcomes();
    }

    public Simultaneous_game() throws Exception {
        Scanner input = new Scanner(System.in);

        System.out.println("lets start a simultaneous game");

        System.out.println("enter how many actors game has:");
        this.I = input.nextInt();

        System.out.println("write a description for game:");
        this.description = input.next();

        System.out.println("create actors and their moves");
        this.actors = new ArrayList<Actor>();
        this.create_actors_and_moves(input);

        System.out.println("create output function");
        this.output = new HashMap<String, ArrayList<Integer>>();
        this.actions = new ArrayList<String>();
        this.create_output_function(input);

        System.out.println("create simplex sets for actors");
        this.create_simplex_sets_for_all_actors(input);

        // calculate actors dominanting action
        this.calculate_dominanting_action();
        System.out.println("dominanting actions calculated");

        // calculate outcomes
        this.calculate_outcomes_for_all_actors();
        System.out.println("all outcomes calculated");

        // find best reponses
        this.find_all_actor_best_reponses();
        System.out.println("all best reponses was found");

        // calculate mixed move outcomes
        this.calculate_all_actors_mixed_move_outcomes();
        System.out.println("all mixed move outcome calculated");

        input.close();
    }

    private void calculate_all_actors_mixed_move_outcomes() throws OutcomesNotCalculatedException {
        for (Actor actor : this.actors) {
            this.calculate_actor_mixed_moves_outcome(actor);
        }
    }

    private void calculate_actor_mixed_moves_outcome(Actor actor) throws OutcomesNotCalculatedException {
        // before calculating mixed move outcome all original move outcomes must be
        // calculated
        if (actor.original_moves_outcome_getter().size() == 0) {
            throw new OutcomesNotCalculatedException();
        }
        float mixed_move_outcome;
        for (Mixed_move mixed_move : actor.mixed_moves_getter()) {
            mixed_move_outcome = 0;
            for (Original_move original_move : mixed_move.probability_distribution_getter().keySet()) {
                float original_move_probability = mixed_move.get_original_move_probability(original_move);
                float original_move_outcome = actor.get_original_move_outcome(original_move);
                mixed_move_outcome += original_move_outcome * original_move_probability;
            }
            actor.add_to_mixed_moves_outcome(mixed_move, mixed_move_outcome);
        }
    }

    private void find_all_actor_best_reponses() {
        for (Actor actor : this.actors) {
            this.find_actor_best_reponses(actor);
        }
    }

    private void find_actor_best_reponses(Actor actor) {
        float max_outcome = -1;
        ArrayList<Original_move> best_reponses = new ArrayList<Original_move>();
        HashMap<Original_move, Float> actor_outcomes = actor.original_moves_outcome_getter();
        for (Original_move original_move : actor.original_moves_getter()) {
            if (max_outcome == actor_outcomes.get(original_move)) {
                best_reponses.add(original_move);
            } else if (max_outcome < actor_outcomes.get(original_move)) {
                best_reponses.clear();
                best_reponses.add(original_move);
                max_outcome = actor_outcomes.get(original_move);
            }
        }
        actor.best_reponses_setter(best_reponses);
    }

    private void calculate_outcomes_for_all_actors() throws SomeDestinationActorsDontHaveSimplexSet {
        // calculate all actors outcomes
        for (Actor actor : this.actors) {
            this.calculate_actor_all_outcomes(actor);
        }
    }

    private void calculate_actor_all_outcomes(Actor actor) throws SomeDestinationActorsDontHaveSimplexSet {
        // calculate all outcomes for every actor's original move and set it
        for (Original_move original_move : actor.original_moves_getter()) {
            float original_move_outcome = this.actor_original_move_outcome(actor, original_move);
            actor.add_to_original_moves_outcome(original_move, original_move_outcome);
        }
    }

    private float actor_original_move_outcome(Actor actor, Original_move original_move)
            throws SomeDestinationActorsDontHaveSimplexSet {
        // all destination actors must has a simplex set
        if (actor.simplex_sets_getter().size() < this.I - 1) {
            throw new SomeDestinationActorsDontHaveSimplexSet();
        }

        // extract all actions contains our actor original move
        ArrayList<String> action_contains_our_move = new ArrayList<String>();
        for (String action : this.actions) {
            if (action.contains("A" + actor.actor_id_getter() + "M" + original_move.original_move_id_getter())) {
                action_contains_our_move.add(action);
            }
        }
        // calculate every action probability
        float outcome = 0;
        for (String action : action_contains_our_move) {
            // find original_move_ids of actors
            ArrayList<Integer> actors_move = this.key_interpreter(action);
            // calculate probability of action
            float probability = actor.calculate_action_probability(actors_move);
            // calculate outcome
            int actor_id = actor.actor_id_getter();
            int action_output = this.output.get(action).get(actor_id);
            outcome += probability * action_output;
        }

        return outcome;
    }

    private void create_simplex_sets_for_all_actors(Scanner input) throws Exception {
        // print all actors details
        for (Actor actor : this.actors) {
            System.out.println("actor_" + actor.actor_id_getter() + " with name " + actor.name_getter());
        }
        System.out.println();
        // create simplex set for actors
        for (Actor actor : this.actors) {
            this.create_actor_simplex_sets(actor, input);
        }
    }

    private void create_actor_simplex_sets(Actor actor, Scanner input) throws Exception {
        ArrayList<Simplex_set> simplex_sets = new ArrayList<Simplex_set>();
        // create a simplex set per each actor
        for (Actor destination_actor : this.actors) {
            if (destination_actor.equals(actor)) {
                continue;
            }
            // print every move details
            for (Original_move move : destination_actor.original_moves_getter()) {
                System.out.println("move_" + move.original_move_id_getter() + ":" + move.description_getter());
            }
            // set a probability for every destination actor moves
            ArrayList<Float> probability_distribution = new ArrayList<Float>();
            for (Original_move move : destination_actor.original_moves_getter()) {
                System.out.println("enter a probability for move_" + move.original_move_id_getter());
                float probability = input.nextFloat();
                probability_distribution.add(probability);
            }
            Simplex_set simplex_set = new Simplex_set(destination_actor, probability_distribution);
            simplex_sets.add(simplex_set);
            probability_distribution = null;

        }

        actor.simplex_sets_setter(simplex_sets);
    }

    public void add_simplex_set(Actor actor, ArrayList<Simplex_set> simplex_sets) {
        actor.simplex_sets_setter(simplex_sets);
    }

    private void calculate_actor_dominanting_action(Actor actor) {
        ArrayList<ArrayList<Integer>> moves_points = new ArrayList<ArrayList<Integer>>();

        // find every move point for each action
        for (int move_id = 0; move_id < actor.original_moves_size_getter(); move_id++) {
            ArrayList<Integer> move_points = new ArrayList<Integer>();
            for (String action : this.actions) {
                // if a action contains our actors special move, we keep it in move_points
                // ArrayList
                if (action.contains("A" + actor.actor_id_getter() + "M" + move_id)) {
                    move_points.add(this.output.get(action).get(actor.actor_id_getter()));
                }
            }
            moves_points.add(move_points);
        }

        // compare moves points
        ArrayList<Integer> best_move = new ArrayList<Integer>();
        best_move.add(0);
        int max_point = moves_points.get(0).get(0);
        for (int i = 0; i < actor.original_moves_size_getter() - 1; i++) {
            if (max_point == moves_points.get(i + 1).get(0)) {
                best_move.add(i + 1);
            } else if (max_point < moves_points.get(i + 1).get(0)) {
                best_move.clear();
                best_move.add(i + 1);
                max_point = moves_points.get(i + 1).get(0);
            }
        }

        int actions_per_move = moves_points.get(0).size();
        ArrayList<Integer> temp_best_move = new ArrayList<Integer>();
        int temp_max_point;
        for (int i = 1; i < actions_per_move; i++) {
            temp_best_move.add(0);
            temp_max_point = moves_points.get(0).get(i);
            for (int j = 0; j < actor.original_moves_size_getter() - 1; j++) {
                if (temp_max_point == moves_points.get(j + 1).get(i)) {
                    temp_best_move.add(j + 1);
                } else if (temp_max_point < moves_points.get(j + 1).get(i)) {
                    temp_best_move.clear();
                    temp_best_move.add(j + 1);
                    temp_max_point = moves_points.get(j + 1).get(i);
                }
            }
            // compare best moves and temp best move
            for (int index = 0; index < best_move.size(); index++) {
                if (!temp_best_move.contains(best_move.get(index))) {
                    best_move.remove(index);
                }
            }
            if (best_move.size() == 0) {
                return;
            }
        }

        // add best move
        if (best_move.size() == 1) {
            actor.dominanting_action_setter(actor.get_original_move((best_move.getFirst())));
        }
    }

    private void calculate_dominanting_action() {
        for (int index = 0; index < this.actors.size(); index++) {
            calculate_actor_dominanting_action(this.actors.get(index));
        }
    }

    private ArrayList<Integer> key_interpreter(String key) {
        // find in key every actor use witch move
        ArrayList<Integer> actor_move = new ArrayList<Integer>();

        for (int i = 0; i < this.actors.size(); i++) {
            actor_move.add(Integer.parseInt("" + key.charAt(i * 5 + 3)));
        }

        return actor_move;
    }

    private void create_actors_and_moves(Scanner input) {
        // create moves for every actor
        for (int actor_id = 0; actor_id < this.I; actor_id++) {
            System.out.println("set name for actor_" + actor_id + ":");
            String actor_name = input.next();
            this.actors.add(new Actor(actor_id, actor_name));

            System.out.println("how many moves actor_" + actor_id + " have?");
            int move_count = input.nextInt();
            // create move
            for (int move_id = 0; move_id < move_count; move_id++) {
                System.out.println("set description for actor_" + actor_id + " move_" + move_id + ":");
                String move_description = input.next();
                this.actors.getLast().add_original_move(move_id, move_description);
            }
        }
    }

    private void create_output_function(Scanner input) {
        for (int i = 0; i < this.actors.getFirst().original_moves_size_getter(); i++) {
            sub_create_output_function(input, "", 0, i);
        }
    }

    private void sub_create_output_function(Scanner input, String key, int actor_id, int move_id) {
        if (actor_id == this.actors.getLast().actor_id_getter()) {
            key = new String(key + "A" + actor_id + "M" + move_id);
            // add key to actions
            this.actions.add(key);
            // set output for key
            System.out.println("write output for " + key + ":");
            ArrayList<Integer> result = new ArrayList<Integer>();
            for (int i = 0; i < this.actors.size(); i++) {
                System.out.println("A" + i + " result:");
                int actor_result = input.nextInt();
                result.add(actor_result);
            }
            this.output.put(key, result);
            return;
        }
        key = new String(key + "A" + actor_id + "M" + move_id + "-");
        for (int i = 0; i < this.actors.get(actor_id + 1).original_moves_size_getter(); i++) {
            sub_create_output_function(input, key, actor_id + 1, i);
        }
    }

    public void add_actor(Actor actor) {
        if (this.actors.size() == this.I) {
            throw new IndexOutOfBoundsException("max actors size");
        }
        this.actors.add(actor);
    }

    public void add_output(String key, ArrayList<Integer> value) {
        this.output.put(key, value);
    }

    public ArrayList<Integer> get_output(String key) {
        return this.output.get(key);
    }

    public Actor get_actor(int index) {
        return this.actors.get(index);
    }

    public int I_getter() {
        return this.I;
    }

    public String description_getter() {
        return this.description;
    }

    public ArrayList<Actor> actors_getter() {
        return this.actors;
    }

    public HashMap<String, ArrayList<Integer>> output_getter() {
        return this.output;
    }

    public void description_setter(String description) {
        this.description = description;
    }

    public void actors_setter(ArrayList<Actor> actors) {
        this.actors = actors;
    }

    public void output_setter(HashMap<String, ArrayList<Integer>> output) {
        this.output = output;
    }
}
