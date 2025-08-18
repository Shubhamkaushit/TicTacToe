package demo.models;

import java.util.Scanner;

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

    public Move decidMove(GameBoard board){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the row in which you want to make the move");
        int row = sc.nextInt();
        System.out.println("Enter the col in which you want to make the move");
        int col = sc.nextInt();

        return new Move(this, new Cell(row, col));
    }
    
}
