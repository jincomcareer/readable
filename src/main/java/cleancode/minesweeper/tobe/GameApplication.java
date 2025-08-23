package cleancode.minesweeper.tobe;

import cleancode.minesweeper.tobe.config.GameConfig;
import cleancode.minesweeper.tobe.config.GameConfigBuilder;
import cleancode.minesweeper.tobe.gamelevel.Beginner;
import cleancode.minesweeper.tobe.io.ConsoleInputHandler;
import cleancode.minesweeper.tobe.io.ConsoleOutputHandler;

//메서드를 추상화하여 동등화
//실무에선 점진적 리펙토링
public class GameApplication {

    public static void main(String[] args) {
        //게임 난이도를 동적으로 선택
        GameConfig gameConfig = new GameConfig(
                new Beginner(),
                new ConsoleInputHandler(),
                new ConsoleOutputHandler()
        );

        Minesweeper minesweeper = new Minesweeper(gameConfig); // 게임레벨이 유동적으로 들어와도 인터페이스로 진행
        minesweeper.initialize();
        minesweeper.run();
    }

}
