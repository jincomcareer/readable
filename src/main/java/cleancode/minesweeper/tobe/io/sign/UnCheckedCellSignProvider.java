package cleancode.minesweeper.tobe.io.sign;

import cleancode.minesweeper.cell.CellSnapShot;
import cleancode.minesweeper.cell.CellSnapShotStatus;

public class UnCheckedCellSignProvider implements CellSignProvidable{

    private static final String UNCHECKED_SIGN = "□";

    @Override
    public String provide(CellSnapShot cellSnapShot) {
        return UNCHECKED_SIGN;
    }

    @Override
    public boolean supports(CellSnapShot cellSnapShot) {
        return cellSnapShot.isSameStatus(CellSnapShotStatus.UNCHECKED);
    }
}
