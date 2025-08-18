package demo.strategy.botplayingstrategy;

import demo.models.GameBoard;
import demo.models.Move;
import demo.models.Player;

public interface BotPlayingStrategy {

    Move decideMove(Player player, GameBoard board);
}
