package cleancode.minesweeper.tobe.config;

import cleancode.minesweeper.tobe.gamelevel.Beginner;
import cleancode.minesweeper.tobe.io.ConsoleOutputHandler;
import cleancode.minesweeper.tobe.io.InputHandler;

public class GameConfigBuilder {
    private Beginner gameConfig;
    private InputHandler inputHandler;
    private ConsoleOutputHandler outputHandler;

    public GameConfigBuilder setGameConfig(Beginner gameConfig) {
        this.gameConfig = gameConfig;
        return this;
    }

    public GameConfigBuilder setInputHandler(InputHandler inputHandler) {
        this.inputHandler = inputHandler;
        return this;
    }

    public GameConfigBuilder setOutputHandler(ConsoleOutputHandler outputHandler) {
        this.outputHandler = outputHandler;
        return this;
    }


}