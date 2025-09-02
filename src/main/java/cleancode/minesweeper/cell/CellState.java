package cleancode.minesweeper.cell;
// 구현이 마음대로 변경 되어도 됨
// 별도의 책임 분리 -
// 부모에 있어서 직접적으로 알아야할 일들을 몰라도 됨 .
public class CellState {
    private boolean isFlagged;
    private boolean isOpened;

    private CellState(boolean isFlagged, boolean isOpened) {
        this.isFlagged = isFlagged;
        this.isOpened = isOpened;
    }

    //처음 탄생시 false
    public  static CellState initialize() {
        return new CellState(false, false);
    }


    public void flag() {
        this.isFlagged = true;
    }

    public boolean isChecked() {
        return isFlagged || isOpened;
    }


    public void open() {
        this.isOpened =true;
    }

    public boolean isOpened() {
        return isOpened;
    }


    public boolean isFlagged() {
        return isFlagged;
    }
}
