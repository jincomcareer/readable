package cleancode.minesweeper.cell;

//상속 구조는 결합도가 높음 .
// 부모의 변경이 일어날 경우 자식도 같이 변경되는 상황
//
public interface Cell {
    //관심사가 분리되어 있음
    //cell의 일부이기에 옮김
    String FLAG_SIGN = "⚑";
    String UNCKECKED_SIGN = "□";


     void flag();

    boolean isChecked();

    boolean isLandMine();

    void open();
    boolean isOpened();

    boolean hasLandMineCount();


    //지금 셀의 상태가 뭐야?
    String getSign();
}


