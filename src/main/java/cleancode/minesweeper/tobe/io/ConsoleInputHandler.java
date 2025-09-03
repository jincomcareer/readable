package cleancode.minesweeper.tobe.io;

import cleancode.minesweeper.cell.Cell;
import cleancode.minesweeper.tobe.BoardIndexConvert;
import cleancode.minesweeper.tobe.position.CellPosition;
import cleancode.minesweeper.user.UserAction;

import java.util.Scanner;

// DIP
// 콘솔이냐 웹이냐에 따라 달라짐 - 출력 로직이 다름
// 문제 : 출력이 변경되는데 직접적으로 변경 = 확장성이 낮음
// 해결 :  interface(고수준) 변경하여 고수준으로 변경함으로써 확장성을 가지게 함 
public class ConsoleInputHandler implements InputHandler {

    public static final Scanner SCANNER = new Scanner(System.in);
    public final BoardIndexConvert boardIndexConvert = new BoardIndexConvert();


    @Override
    public UserAction getUserActionFromUser() {
        String userInput = SCANNER.nextLine();
        if("1".equals(userInput)){
            return UserAction.OPEN;
        }
        if("2".equals(userInput)){
            return UserAction.FLAG;
        }
        return UserAction.UNKNOWN;
    }

    @Override
    public CellPosition getCellPositionFromUser() {
        String userInput = SCANNER.nextLine();
        int colIndex = boardIndexConvert.getSelectedColIndex(userInput);
        int rowIndex = boardIndexConvert.getSelectedRowIndex(userInput);
        return CellPosition.of(rowIndex, colIndex);
    }

}
