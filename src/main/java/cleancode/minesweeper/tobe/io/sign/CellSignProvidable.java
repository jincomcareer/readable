package cleancode.minesweeper.tobe.io.sign;

import cleancode.minesweeper.cell.CellSnapShot;

// cellSnapShot을 넘겨주었을 때 그에 따른 문향을 return해 주는 역할
public interface CellSignProvidable {

    String provide(CellSnapShot cellSnapShot);

    // 언떤 상태일때 유효한지를 위해
    boolean supports(CellSnapShot snapShot);

}
