package demo.strategy.gamewinningstrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import demo.models.Cell;
import demo.models.GameBoard;
import demo.models.Player;

public class OrderOneGameWinningStrategy implements GameWinningStrategy {

    // Maps for Rows
    private List<HashMap<Character, Integer>> rowSymbolCounts = new ArrayList<>();
    // Maps for Cols
    private List<HashMap<Character, Integer>> colSymbolCounts = new ArrayList<>();
    // Left to Right Diagonal Map
    private Map<Character, Integer> topLeftDiagonalSymbolCounts = new HashMap<>();
    // Top Right Diagonal Map
    private Map<Character, Integer> topRightDiagonalSymbolCounts = new HashMap<>();

    public OrderOneGameWinningStrategy(int dimension) {
        for (int i = 0; i < dimension; i++) {
            rowSymbolCounts.add(new HashMap<>());
            colSymbolCounts.add(new HashMap<>());
        }
    }

    private boolean isTopLeftDiagonal(int row, int col) {
        return row == col;
    }

    private boolean isTopRightDiagonal(int row, int col, int dimension) {
        return row + col == dimension - 1;
    }

    @Override
    public boolean checkWinner(GameBoard board, Player player, Cell moveCell) {
        // TODO Auto-generated method stub
        char symbol = player.getSymbol();
        int row = moveCell.getRow();
        int col = moveCell.getColumn();
        int dimension = board.getBoard().size();

        if (!rowSymbolCounts.get(row).containsKey(symbol)) {
            rowSymbolCounts.get(row).put(symbol, 0);
        }

        rowSymbolCounts.get(row).put(symbol, rowSymbolCounts.get(row).get(symbol) + 1);

        if (!colSymbolCounts.get(col).containsKey(symbol)) {
            colSymbolCounts.get(col).put(symbol, 0);
        }

        colSymbolCounts.get(col).put(symbol, colSymbolCounts.get(col).get(symbol) + 1);

        if (isTopLeftDiagonal(row, col)) {
            if (!topLeftDiagonalSymbolCounts.containsKey(symbol)) {
                topLeftDiagonalSymbolCounts.put(symbol, 0);
            }

            topLeftDiagonalSymbolCounts.put(symbol, topLeftDiagonalSymbolCounts.get(symbol) + 1);
        }

        if (isTopRightDiagonal(row, col, dimension)) {
            if (!topRightDiagonalSymbolCounts.containsKey(symbol)) {
                topRightDiagonalSymbolCounts.put(symbol, 0);
            }

            topRightDiagonalSymbolCounts.put(symbol, topRightDiagonalSymbolCounts.get(symbol) + 1);
        }

        if (rowSymbolCounts.get(row).get(symbol) == dimension)
            return true;
        if (colSymbolCounts.get(col).get(symbol) == dimension)
            return true;

        if (isTopLeftDiagonal(row, col) && topLeftDiagonalSymbolCounts.get(symbol) == dimension) {
            return true;
        }

        if (isTopRightDiagonal(row, col, dimension) && topRightDiagonalSymbolCounts.get(symbol) == dimension) {
            return true;
        }

        return false;
    }

}
