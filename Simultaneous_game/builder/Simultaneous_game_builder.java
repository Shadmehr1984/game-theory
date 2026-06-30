package game_theory.Simultaneous_game.builder;

import java.util.ArrayList;
import java.util.HashMap;

import game_theory.Simultaneous_game.actor.*;
import game_theory.Simultaneous_game.exception.SomeAttributesIsNotSetException;
import game_theory.Simultaneous_game.Simultaneous_game;

public class Simultaneous_game_builder extends Builder{
    private int I;
    private String description;
    private ArrayList<Actor> actors;
    private HashMap<String, ArrayList<Integer>> output;
    private ArrayList<String> actions;

    public Simultaneous_game_builder(){
        this.I = 0;
        this.description = null;
        this.actors = null;
        this.output = null;
        this.actions = null;
    }

    public Simultaneous_game_builder set_I(int I){
        this.I = I;
        return this;
    }

    public Simultaneous_game_builder set_description(String description){
        this.description = description;
        return this;
    }

    public Simultaneous_game_builder set_actors(ArrayList<Actor> actors){
        this.actors = actors;
        return this;
    }

    public Simultaneous_game_builder set_output(HashMap<String, ArrayList<Integer>> output){
        this.output = output;
        return this;
    }

    public Simultaneous_game_builder set_actions(ArrayList<String> actions){
        this.actions = actions;
        return this;
    }

    public Simultaneous_game build() throws Exception{
        if (this.I == 0 || this.description == null || this.actors == null || this.output == null || this.actions == null){
            throw new SomeAttributesIsNotSetException();
        }
        return new Simultaneous_game(this.I, this.description, this.actors, this.output, this.actions);
    }
}
