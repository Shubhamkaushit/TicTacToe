package demo.models;

import java.util.ArrayList;
import java.util.List;

public class GameBoard {

    private List<List<Cell>> board;
    private int dimension;

    public GameBoard(int dimension) {

        this.board = new ArrayList<>();

        for(int i = 0; i < dimension; i++){
            this.board.add(new ArrayList<>());
            for(int j = 0; j < dimension; j++){
                this.board.get(i).add(new Cell(i, j));
            }
        }
    }

    public List<List<Cell>> getBoard() {
        return board;
    }

    public void setBoard(List<List<Cell>> board) {
        this.board = board;
    }

    public void display() {
        // TODO Auto-generated method stub
        System.out.println();
        for(int i = 0; i < board.size(); i++){
            for(int j = 0; j < board.get(i).size(); j++){
                if(board.get(i).get(j).getCellState().equals(CellState.EMPTY)){
                    System.out.printf("|   |");
                }
                else{
                    char sym = board.get(i).get(j).getPlayer().getSymbol();
                    System.out.printf("| "+sym+" |");
                }
            }
            System.out.println();
        }
    }
}
