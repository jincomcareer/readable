package cleancode.minesweeper.tobe.io.sign;

import cleancode.minesweeper.cell.CellSnapShot;
import cleancode.minesweeper.cell.CellSnapShotStatus;

public class LandMineCellSignProvider implements CellSignProvidable{
    private static final String LAND_MNE_SIGN = "☼";

    @Override
    public String provide(CellSnapShot cellSnapShot) {
        return LAND_MNE_SIGN;
    }

    @Override
    public boolean supports(CellSnapShot cellSnapShot) {
        return cellSnapShot.isSameStatus(CellSnapShotStatus.LAND_MINE);
    }
}
