package demo.models;

public class Player {

    private String name;
    private char symbol;
    private PlayerType ptype;

    public Player (String name, char symbol, PlayerType pType){

        this.name = name;
        this.symbol = symbol;
        this.ptype = pType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public char getSymbol() {
        return symbol;
    }

    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

    public PlayerType getPtype() {
        return ptype;
    }

    public void setPtype(PlayerType ptype) {
        this.ptype = ptype;
    }

    
}
