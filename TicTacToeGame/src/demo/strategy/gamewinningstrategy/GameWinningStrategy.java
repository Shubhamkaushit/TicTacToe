package demo.strategy.gamewinningstrategy;

import demo.models.Cell;
import demo.models.GameBoard;
import demo.models.Player;

public interface GameWinningStrategy {

    boolean checkWinner(GameBoard board, Player player, Cell moveCell);
}
