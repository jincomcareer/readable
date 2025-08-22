package cleancode.minesweeper.cell;

import java.util.Objects;

import static cleancode.minesweeper.cell.CellSnapShotStatus.*;

public class CellSnapShot {
    private final CellSnapShotStatus status;
    private final int  nearbyLandMineCount;

    public CellSnapShot(CellSnapShotStatus status, int nearbyLandMineCount) {
        this.status = status;
        this.nearbyLandMineCount = nearbyLandMineCount;
    }

    public static CellSnapShot of(CellSnapShotStatus status, int nearbyLandMineCount) {
        return new CellSnapShot(status, nearbyLandMineCount);
    }
    public boolean isSameStatus(CellSnapShotStatus cellSnapShotStatus) {
        return this.status == cellSnapShotStatus;
    }
    public static CellSnapShot ofEmpty() {
        return of(EMPTY, 0);
    }


    public static CellSnapShot ofFlag() {
        return of(FLAG, 0);
    }

    public static CellSnapShot ofLandMine() {
        return of(LAND_MINE, 0);
    }

    public static CellSnapShot ofNumber(int nearbyLandMineCount) {
        return of(NUMBER, nearbyLandMineCount);
    }

    public static CellSnapShot ofUnchecked() {
        return of(UNCHECKED, 0);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CellSnapShot snapShot = (CellSnapShot) o;
        return nearbyLandMineCount == snapShot.nearbyLandMineCount && status == snapShot.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, nearbyLandMineCount);
    }

    public CellSnapShotStatus getStatus() {
        return status;
    }

    public int getNearbyLandMineCount() {
        return nearbyLandMineCount;
    }


}
