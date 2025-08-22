package cleancode.minesweeper.tobe.io.sign;

import cleancode.minesweeper.cell.Cell;
import cleancode.minesweeper.cell.CellSnapShot;
import cleancode.minesweeper.cell.CellSnapShotStatus;

public class FlagCellSignProvider implements CellSignProvidable {
    private static final String FLAG_SIGN = "⚑";

    @Override
    public String provide(CellSnapShot cellSnapShot) {
        return FLAG_SIGN;
    }

    @Override
    public boolean supports(CellSnapShot cellSnapShot) {
        return cellSnapShot.isSameStatus(CellSnapShotStatus.FLAG);
    }
}
