package cleancode.minesweeper.tobe;

import cleancode.minesweeper.cell.*;
import cleancode.minesweeper.tobe.gamelevel.GameLevel;
import cleancode.minesweeper.tobe.position.CellPosition;
import cleancode.minesweeper.tobe.position.RelativePosition;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static cleancode.minesweeper.tobe.position.RelativePosition.SURROUNDED_POSITION;

public class GameBoard {
    private final Cell[][] board;
    private final int landMineCount;

//    public GameBoard(int rowSize,int colSize) {
//        board = new Cell[rowSize][colSize];
//    }

    //런타임 시점에 뭐가 들어올지는 모르지만, 추상화된 스펙은 알고있어 게임을 유동적 실행
    // 변경에는 닫혀있고, 확장에는 닫혀있는
    public GameBoard(GameLevel gameLevel) {
        int rowSize = gameLevel.getRowSize();
        int colSize = gameLevel.getColSize();
        board = new Cell[rowSize][colSize];
        landMineCount = gameLevel.getLandMineCount();
    }

    public void flagAt(CellPosition cellPosition) {
        Cell cell = findCell(cellPosition);
        cell.flag();
    }

    public boolean isLandMineCellAt(CellPosition cellPosition) {
        return findCell(cellPosition).isLandMine();
    }
    public void openAt(CellPosition cellPosition) {
        Cell cell = findCell(cellPosition);
        cell.open();
    }


    public void openSurroundedCells(CellPosition cellPosition) {

        //부정 연산자는 메서드로 해결할 수있는냐 ?
        if (isOpenedCell(cellPosition)) {
            return;
        }
        if (isLandMineCellAt(cellPosition)) {
            return;
        }
        openAt(cellPosition);

        if (doesCellHaveLandMineCount(cellPosition)) {
            return;
        }

        List<CellPosition> surroundedPositions = calculateSurroundedPositions(cellPosition, getRowSize(), getColSize());
        surroundedPositions.forEach(this::openSurroundedCells);


    }

    private boolean canMovePosition(CellPosition cellPosition, RelativePosition relativePosition) {
        return cellPosition.canCalculatePositionBy(relativePosition);

}

    private boolean doesCellHaveLandMineCount(CellPosition cellPosition) {
        return findCell(cellPosition ).hasLandMineCount();
    }

    private boolean isOpenedCell(CellPosition cellPosition) {
        return findCell(cellPosition).isOpened();
    }

    public void initializeGame() {
        int rowSize = getRowSize();
        int colSize = getColSize();
        for (int row = 0; row < rowSize; row++) {
            for (int col = 0; col < colSize; col++) {
                board[row][col] = new EmptyCell();
            }
        }
        for (int i = 0; i < landMineCount; i++) {
            int landMineCol = new Random().nextInt(colSize);
            int landMineRow = new Random().nextInt(rowSize);
            board[landMineRow][landMineCol] = new LandMineCell();
        }
        for (int row = 0; row < rowSize; row++) {
            for (int col = 0; col < colSize; col++) {
                //부정 연산자 안 써도 되는 상황
                //부정 연산자가 제거할 수 있는 상황이 온다면 best
                //메서드 자체에 부정의 자체를 넣어ㅏ
                CellPosition cellPosition = CellPosition.of(row, col);
                if (isLandMineCellAt(cellPosition)) {
                    continue;
                }
                int count = countNearByandMines(cellPosition);
                if (count == 0) {
                    continue;
                }
                board[row][col] = new NumberCell(count);

            }
        }
    }

//    public void temp(Cell cell) {
//        //다른 cell은 예외가 터지게 되어서 이렇게 처리
//        //LSP위반함으로써 나타나는 단점
//        if (cell instanceof NumberCell) {
//            cell.updateNearByAndMineCount(0);
//        }
//
//    }

    public String getSign(CellPosition cellPosition) {
        Cell cell = findCell(cellPosition);
        return cell.getSign();
    }

    boolean isAllChecked() {

        return Arrays.stream(board)
                .flatMap(Arrays::stream) //평면화
                .allMatch(Cell::isChecked);
        // CLOSED_CELL_SIGN은 이미 상수여서 NPE가 발생 X
        //getter를 쓰고 싶을 때마다 의미있는 메소드로 구현
    }

    public boolean isInvalidCellPosition(CellPosition cellPosition) {
        int colSize = getColSize();
        int rowSize = getRowSize();
        return cellPosition.isRowIndexMoreThanOrEqual(rowSize)
                || cellPosition.isColIndexMoreThanOrEqual(colSize);
    }


    private Cell findCell(CellPosition cellPosition) {
        return board[cellPosition.getRowIndex()][cellPosition.getColIndex()];
    }

    private int countNearByandMines(CellPosition cellPosition) {
        int rowSize = getRowSize();
        int colSize = getColSize();

        long count = calculateSurroundedPositions(cellPosition, rowSize, colSize).stream()
                .filter(this::isLandMineCellAt)
                .count();
        return (int) count;
    }

    private static List<CellPosition> calculateSurroundedPositions(CellPosition cellPosition, int rowSize, int colSize) {
        return SURROUNDED_POSITION.stream()
                .filter(cellPosition::canCalculatePositionBy)
                .map(cellPosition::calculatePositionBy)
                .filter(position -> position.isRowIndexLessThan(rowSize))
                .filter(position -> position.isColIndexLessThan(colSize))
                .collect(Collectors.toList());
    }


    public int getRowSize() {
        return board.length;
    }

    public int getColSize() {
        return board[0].length;
    }



}
