package cleancode.minesweeper.tobe.io.sign;

import cleancode.minesweeper.cell.CellSnapShot;
import cleancode.minesweeper.cell.CellSnapShotStatus;

public class NumberCellSignProvider implements CellSignProvidable{
    @Override
    public String provide(CellSnapShot cellSnapShot) {
        return String.valueOf(cellSnapShot.getNearbyLandMineCount());
    }

    @Override
    public boolean supports(CellSnapShot cellSnapShot) {
        return cellSnapShot.isSameStatus(CellSnapShotStatus.NUMBER);
    }
}
