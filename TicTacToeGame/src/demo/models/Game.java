package demo.models;

import java.util.ArrayList;
import java.util.List;

import demo.exceptions.InvalidGameParameterException;
import demo.strategy.gamewinningstrategy.GameWinningStrategy;
import demo.strategy.gamewinningstrategy.OrderOneGameWinningStrategy;

public class Game {

    private GameBoard gameBoard;
    private List<Player> players;
    private List<Move> moves;
    private GameStatus gameStatus;
    private int nextPlayerIndex;
    private GameWinningStrategy gameWinningStrategy;
    private Player winner;

    private Game(){

    }

    public void displayBoard(){
        this.gameBoard.display();
    }

    public GameBoard getGameBoard() {
        return gameBoard;
    }

    public void setGameBoard(GameBoard gameBoard) {
        this.gameBoard = gameBoard;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public List<Move> getMoves() {
        return moves;
    }

    public void setMoves(List<Move> moves) {
        this.moves = moves;
    }

    public GameStatus getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(GameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }

    public int getNextPlayerIndex() {
        return nextPlayerIndex;
    }

    public void setNextPlayerIndex(int nextPlayerIndex) {
        this.nextPlayerIndex = nextPlayerIndex;
    }

    public GameWinningStrategy getGameWinningStrategy() {
        return gameWinningStrategy;
    }

    public void setGameWinningStrategy(GameWinningStrategy gameWinningStrategy) {
        this.gameWinningStrategy = gameWinningStrategy;
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public static GameBuilder getBuilder(){
        return new GameBuilder();
    }

    public static class GameBuilder {

        private int dimension;
        private List<Player> players;

        public GameBuilder setDimension(int dimension) {
            this.dimension = dimension;
            return this;
        }

        public GameBuilder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }

        private boolean validate() throws InvalidGameParameterException{

            if(dimension < 3){
                throw new InvalidGameParameterException("Dimension of the Game cannot be less than 3");
            }

            if(this.players.size() != dimension-1){
                throw new InvalidGameParameterException("Number of players should be 1 less than the dimension of the board");
            }

            return true;
        }

        public Game buildGame() throws InvalidGameParameterException{

            validate();
            Game game  = new Game();
            game.setGameStatus(GameStatus.IN_PROGRESS);
            game.setPlayers(players);
            game.setMoves(new ArrayList<>());
            game.setGameBoard(new GameBoard(dimension));
            game.setNextPlayerIndex(0);
            game.setGameWinningStrategy(new OrderOneGameWinningStrategy(dimension));
            
            return game;
        }
    }

    public void makeNextMove() {
        // TODO Auto-generated method stub
        Player playerToMove = players.get(nextPlayerIndex);
        System.out.println("It is "+playerToMove.getName()+"'s move");

        Move move = playerToMove.decidMove(gameBoard);

        int row = move.getCell().getRow();
        int col = move.getCell().getColumn();

        //update the board
        gameBoard.getBoard().get(row).get(col).setCellState(CellState.FILLED);
        gameBoard.getBoard().get(row).get(col).setPlayer(playerToMove);

        Move finalMove = new Move(playerToMove, gameBoard.getBoard().get(row).get(col));

        moves.add(finalMove);

        if(gameWinningStrategy.checkWinner(gameBoard, playerToMove, finalMove.getCell())){

            gameStatus = GameStatus.COMPLETED;
            winner = playerToMove;
        }

        nextPlayerIndex += 1;

        nextPlayerIndex %= players.size();
    }
}
