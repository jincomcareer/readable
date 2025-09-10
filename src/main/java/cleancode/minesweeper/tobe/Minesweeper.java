package cleancode.minesweeper.tobe;

import cleancode.minesweeper.game.GameInitializable;
import cleancode.minesweeper.game.GameRunnable;
import cleancode.minesweeper.tobe.config.GameConfig;
import cleancode.minesweeper.tobe.io.InputHandler;
import cleancode.minesweeper.tobe.io.OutputHandler;
import cleancode.minesweeper.tobe.position.CellPosition;
import cleancode.minesweeper.user.UserAction;

//모든 게임로직 여기다 둠
//입출력 로직 분리
public class Minesweeper implements GameInitializable, GameRunnable {
    //공백라인 : 후손에게 이런 의미 구간으로 읽어라

    //상수에 사이즈 고정 으로 확장에 닫혀 있는 상황 -인터페이스로 활용
    //난이도가 조정될 때마다 인터페이스의 구현체로 변경된 난이도로 구현
    private static final int BOARD_ROW_SIZE = 8;
    private static final int BOARD_COL_SIZE = 10;
    private final GameBoard gameBoard;
    private final BoardIndexConvert boardIndexConvert = new BoardIndexConvert();

    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;

    private GameStatus gameStatus;


    //입출력과 관련된 로직은 여기서 관리

    public Minesweeper(GameConfig gameConfig) {
        gameBoard = new GameBoard(gameConfig.getGameLevel());
        this.inputHandler = gameConfig.getInputHandler();
        this.outputHandler = gameConfig.getOutputHandler();
        gameStatus = GameStatus.IN_PROGRESS; //초기화
    }

    @Override
    public void initialize() {
        gameBoard.initializeGame();
        gameStatus = GameStatus.IN_PROGRESS;
        
    }

    @Override
    public void run() {
        outputHandler.showGameStartComments();
        while (gameBoard.isInProgress())  {
            try {
                outputHandler.showBoard(gameBoard);


                CellPosition cellInput = getCellInputFromUser();
                UserAction userAction = getUserActionInputFromUser();

                actOnCell(cellInput, userAction);
            } catch (GameException e) {
                outputHandler.showExceptionMessage(e);
                //consoleOutputHandler.printExceptionMessage(e.getMessage());
            } catch (Exception e) {
                //예외상황에 대한 ㅇ
                outputHandler.showSimpleMessage("프로그램에 문제 생김");
            }
        }
        outputHandler.showBoard(gameBoard);

        if (gameBoard.isWinStatus()) {
            outputHandler.showGameWinningComment();
        }
        if (gameBoard.isLoseStatus()) {
            outputHandler.showGameLosingComment();
        }
    }

    private void actOnCell(CellPosition cellPosition, UserAction userAction) {
        //한줄이여도 추상화 함
        //의미가 더 중요

        if (doesUserChooseToPlantFlag(userAction)) {
            gameBoard.flagAt(cellPosition);
            return;
        }

        if (doesUserChooseToOpenCell(userAction)) {
            gameBoard.openAt(cellPosition);

            return;
        }
        throw new GameException("잘못된 번호를 선택하셨습니다.");

    }



    private boolean doesUserChooseToOpenCell(UserAction userAction) {
        return userAction == UserAction.OPEN;
    }

    private boolean doesUserChooseToPlantFlag(UserAction userAction) {
        return userAction == UserAction.FLAG;
    }


    private UserAction getUserActionInputFromUser() {
        outputHandler.showCommentForUserAction();
        return inputHandler.getUserActionFromUser();
    }

    private CellPosition getCellInputFromUser() {
        outputHandler.showCommentForSelectingCell();
        CellPosition cellPosition = inputHandler.getCellPositionFromUser();
        if (gameBoard.isInvalidCellPosition(cellPosition)) {
            throw new GameException("잘못된 좌표를 선택하셨습니다.");
        }

        return cellPosition;
    }

    private boolean doesUserLoseTheGame() {
        return gameStatus == GameStatus.LOSE;
    }

    private boolean doesUserWinTheGame() {
        return gameStatus == GameStatus.WIN;
    }




    //리펙토링 현명하게 하기
    // 복제 ->하나씩 바꾸면서 -> 메소드2-> 리펙토링 완료 -> 메소드 변수 수정하여 사용


    //alt +f8 디버그 : 실제 값 어떻게 됨?








}

