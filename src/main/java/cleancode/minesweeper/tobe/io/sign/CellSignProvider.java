package cleancode.minesweeper.tobe.io.sign;

import cleancode.minesweeper.cell.CellSnapShot;
import cleancode.minesweeper.cell.CellSnapShotStatus;

import java.util.Arrays;
import java.util.Optional;


public enum CellSignProvider implements CellSignProvidable {

    EMPTY(CellSnapShotStatus.EMPTY) {
        @Override
        public String provide(CellSnapShot cellSnapShot) {
            return EMPTY_SIGN;
        }
    },
    FLAG(CellSnapShotStatus.FLAG) {
        @Override
        public String provide(CellSnapShot cellSnapShot) {
            return FLAG_SIGN;
        }
    },
    LAND_MINE(CellSnapShotStatus.LAND_MINE) {
        @Override
        public String provide(CellSnapShot cellSnapShot) {
            return LAND_MNE_SIGN;
        }
    }, NUMBER(CellSnapShotStatus.NUMBER){
        @Override
        public String provide(CellSnapShot cellSnapShot) {
            return String.valueOf(cellSnapShot.getNearbyLandMineCount());
        }
    },
    UNCHECKED(CellSnapShotStatus.UNCHECKED) {
        @Override
        public String provide(CellSnapShot cellSnapShot) {
            return UNCHECKED_SIGN;
        }
    };

    private static final String EMPTY_SIGN = "■";
    private static final String FLAG_SIGN = "⚑";
    private static final String LAND_MNE_SIGN = "☼";
    private static final String UNCHECKED_SIGN = "□";

    private final CellSnapShotStatus status;
    CellSignProvider(CellSnapShotStatus status) {
        this.status = status;
    }

    @Override
    public boolean supports(CellSnapShot cellSnapShot) {
        return cellSnapShot.isSameStatus(status);
    }

    public static String findCellSignFrom(CellSnapShot cellSnapShot) {
        CellSignProvider cellSignProvider = findBy(cellSnapShot);
        return cellSignProvider.provide(cellSnapShot);
    }
    private static CellSignProvider findBy(CellSnapShot cellSnapShot) {
        return Arrays.stream(values())
                .filter(provider -> provider.supports(cellSnapShot))
                .findFirst().orElseThrow(() -> new IllegalArgumentException("확인할 수 없는 셀입니다."));
    }
}
