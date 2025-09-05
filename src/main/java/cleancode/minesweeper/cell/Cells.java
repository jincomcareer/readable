package cleancode.minesweeper.cell;

import cleancode.minesweeper.tobe.position.CellPosition;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//일급 컬렉션 - 필드가 1개
// 재활용성도 있음
public class Cells {
    private final List<Cell> cells;

    public Cells(List<Cell> cells) {
        this.cells = cells;
    }

    public static Cells of(List<Cell> cells) {
        return new Cells(cells);
    }

    public static Cells from(Cell[][] cells) {
        List<Cell> cellList = Arrays.stream(cells)
                .flatMap(c -> Arrays.stream(c))
                .collect(Collectors.toList());
        return of(cellList);

    }

    public boolean isAllChecked() {
        return cells.stream()
                .allMatch(Cell::isChecked);
    }

}
