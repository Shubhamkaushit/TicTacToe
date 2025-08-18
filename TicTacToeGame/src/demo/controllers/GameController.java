package demo.controllers;

import java.util.List;

import demo.models.Game;
import demo.models.GameStatus;
import demo.models.Player;

public class GameController {

    public Game createGame(int dimension, List<Player> players) throws Exception{
        // TODO Auto-generated method stub
        return Game.getBuilder().setDimension(dimension).setPlayers(players).buildGame();
    }

    public GameStatus getGameStatus(Game game) {
        // TODO Auto-generated method stub
        return game.getGameStatus();
    }

    public void displayBoard(Game game) {
        // TODO Auto-generated method stub
        game.displayBoard();
    }

    public void undo(Game game) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'undo'");
    }

    public void executeNextMove(Game game) {
        // TODO Auto-generated method stub
        game.makeNextMove();
    }

    public Player getWinner(Game game) {
        // TODO Auto-generated method stub
        return game.getWinner();
    }

}
