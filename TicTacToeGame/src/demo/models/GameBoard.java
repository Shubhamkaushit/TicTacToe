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
}
