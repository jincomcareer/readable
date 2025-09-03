package cleancode.minesweeper.cell;


// abstract를 사용하여 조합으로 변경
public class EmptyCell implements Cell {

    private final CellState cellState = CellState.initialize();

    @Override
    public void flag() {
        cellState.flag();
    }

    @Override
    public boolean isChecked() {
        return cellState.isChecked();
    }

    @Override
    public boolean isLandMine() {
        return false;
    }

    @Override
    public void open() {
        cellState.open();
    }

    @Override
    public boolean isOpened() {
        return cellState.isOpened();
    }

    @Override
    public boolean hasLandMineCount() {
        return false;
    }


    @Override
    public CellSnapShot getSnapShot() {
        if (cellState.isOpened()) {
            return CellSnapShot.ofEmpty();
        }
        if (cellState.isFlagged()) {
            return CellSnapShot.ofFlag();
        }

        return CellSnapShot.ofUnchecked();
    }
}
