package cleancode.minesweeper.cell;

public class NumberCell implements Cell {
    protected int nearbyLandMineCount;

    public NumberCell(int nearbyLandMineCount) {
        this.nearbyLandMineCount = nearbyLandMineCount;
    }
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
        return true;
    }



    @Override
    public CellSnapShot getSnapShot() {

        if (cellState.isOpened()) {
            return CellSnapShot.ofNumber(nearbyLandMineCount);
        }
        if (cellState.isFlagged()) {
            return CellSnapShot.ofFlag();
        }

        return CellSnapShot.ofUnchecked();
    }
}
