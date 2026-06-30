package game_theory.Simultaneous_game.builder;

import java.util.ArrayList;

import game_theory.Simultaneous_game.actor.Actor;
import game_theory.Simultaneous_game.actor.Mixed_move;
import game_theory.Simultaneous_game.actor.Original_move;
import game_theory.Simultaneous_game.actor.Simplex_set;
import game_theory.Simultaneous_game.exception.SomeAttributesIsNotSetException;

public class Actor_builder extends Builder{
    private int actor_id;
    private String name;
    private ArrayList<Original_move> original_moves;
    private ArrayList<Mixed_move> mixed_moves;
    private ArrayList<Simplex_set> simplex_sets;

    public Actor_builder(){
        this.actor_id = -1;
        this.name = null;
        this.original_moves = null;
        this.mixed_moves = null;
        this.simplex_sets = null;
    }

    public Actor_builder set_actor_id(int actor_id){
        this.actor_id = actor_id;
        return this;
    }

    public Actor_builder set_name(String name){
        this.name = name;
        return this;
    }

    public Actor_builder set_moves(ArrayList<Original_move> original_moves){
        this.original_moves = original_moves;
        return this;
    }

    public Actor_builder set_mixed_moves(ArrayList<Mixed_move> mixed_moves){
        this.mixed_moves = mixed_moves;
        return this;
    }

    public Actor_builder set_simplex_sets(ArrayList<Simplex_set> simplex_sets){
        this.simplex_sets = simplex_sets;
        return this;
    }

    public Actor build() throws Exception {
        if (this.actor_id == -1 || this.name == null || this.original_moves == null || this.mixed_moves == null || this.simplex_sets == null){
            throw new SomeAttributesIsNotSetException();
        }
        return new Actor(this.actor_id, this.name, this.original_moves, this.mixed_moves, this.simplex_sets);
    }
}
