package game_theory.Simultaneous_game.actor;

public class Original_move extends Move{
    private int original_move_id;
    private String description;

    public Original_move(int original_move_id, String description){
        this.original_move_id = original_move_id;
        this.description = description;
    }

    public void original_move_id_setter(int move_id){
        this.original_move_id = move_id;
    }

    public void description_setter(String description){
        this.description = description;
    }

    public int original_move_id_getter(){
        return this.original_move_id;
    }

    public String description_getter(){
        return this.description;
    }
}
