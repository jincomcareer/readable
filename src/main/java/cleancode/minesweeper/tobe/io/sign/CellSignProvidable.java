package cleancode.minesweeper.tobe.io.sign;

import cleancode.minesweeper.cell.CellSnapShot;

public interface CellSignProvidable {

    String provide(CellSnapShot cellSnapShot);

    boolean supports(CellSnapShot snapShot);

}
