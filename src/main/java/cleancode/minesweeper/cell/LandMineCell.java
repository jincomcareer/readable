package cleancode.minesweeper.cell;

public class LandMineCell implements Cell {
    private static final String LAND_MNE_SIGN = "☼";

    private boolean isLandMine;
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
            return LAND_MNE_SIGN;
        }
        if (cellState.isFlagged()) {

            return FLAG_SIGN;
        }
        return UNCKECKED_SIGN;
    }
}
