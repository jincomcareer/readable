package cleancode.minesweeper.cell;


public class EmptyCell implements Cell {

    private static final String ENPTY_SIGN = "■";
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
    public String getSign() {
        if (cellState.isOpened()) {
            return ENPTY_SIGN;
        }
        if (cellState.isFlagged()) {

            return FLAG_SIGN;
        }
        return UNCKECKED_SIGN;    }
}
