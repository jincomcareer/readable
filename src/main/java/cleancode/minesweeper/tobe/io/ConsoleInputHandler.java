package cleancode.minesweeper.tobe.io;

import cleancode.minesweeper.cell.Cell;
import cleancode.minesweeper.tobe.BoardIndexConvert;
import cleancode.minesweeper.tobe.position.CellPosition;
import cleancode.minesweeper.user.UserAction;

import java.util.Scanner;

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
