package demo.factories;

import demo.models.BotDifficultyLevel;
import demo.strategy.botplayingstrategy.BotPlayingStrategy;
import demo.strategy.botplayingstrategy.EasyBotStrategy;

public class BotPlayingStrategyFactory {

    public static BotPlayingStrategy getStrategyForDifficultyLevel(BotDifficultyLevel botDifficultyLevel){

        //switch case
        return new EasyBotStrategy();
    }
}
