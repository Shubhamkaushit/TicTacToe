package demo;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import demo.controllers.GameController;
import demo.exceptions.InvalidGameParameterException;
import demo.models.Bot;
import demo.models.BotDifficultyLevel;
import demo.models.Game;
import demo.models.GameStatus;
import demo.models.Player;
import demo.models.PlayerType;

public class TicTacToeGame {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the dimension of the board");
        int dimension = sc.nextInt();

        System.out.println("Do you want bots in the game? y/n");
        String isBotString = sc.next();

        List<Player> players = new ArrayList<>();
        Set<Character> symbols = new HashSet<>();
        int toIterate = dimension - 1;

        if (isBotString.equals("y")) {
            toIterate -= 1;

            System.out.println("Enter the name of the Bot: ");
            String name = sc.next();

            System.out.println("Enter the symbol of the Bot: ");
            char symbol = sc.next().charAt(0);

            System.out.println("Enter the Difficulty Bot level. Easy/Medium/Hard");
            String diff = sc.next();

            symbols.add(symbol);

            if (diff.equalsIgnoreCase("easy"))
                players.add(new Bot(name, symbol, BotDifficultyLevel.EASY));
            else if (diff.equalsIgnoreCase("medium"))
                players.add(new Bot(name, symbol, BotDifficultyLevel.MEDIUM));
            else
                players.add(new Bot(name, symbol, BotDifficultyLevel.HARD));
        }

        for (int i = 0; i < toIterate; i++) {

            System.out.println("Enter the name of the player: " + (i + 1));
            String name = sc.next();

            System.out.println("Enter the symbol of the player: " + (i + 1));
            char symbol = sc.next().charAt(0);

            if (symbols.contains(symbol)) {
                i -= 1;
                throw new InvalidGameParameterException("The symbol entered has already been taken");
            }

            players.add(new Player(name, symbol, PlayerType.HUMAN));
        }

        GameController gameController = new GameController();
        Game game = gameController.createGame(
                dimension,
                players);

        while (gameController.getGameStatus(game).equals(GameStatus.IN_PROGRESS)) {

            System.out.println("This is the current state of the board");
            gameController.displayBoard(game);

            System.out.println("Do you want to undo? y/n");
            String choice = sc.next();

            if (choice.equals("y")) {
                gameController.undo(game);
            } else {
                gameController.executeNextMove(game);
            }
        }

        System.out.println("The Game has ended. The result was: ");
        if (!game.getGameStatus().equals(GameStatus.DRAW)) {
            System.out.println("The winner is " + gameController.getWinner(game).getName());
            gameController.displayBoard(game);
        }
    }
}
