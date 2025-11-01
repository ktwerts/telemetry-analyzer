/**
 * Version 1.0
 * Class that compares two laps to each other
 **/
package project.model;

import java.util.List;

public class LapAnalyzer {

    public static LapComparisonResult compareLaps(Lap lapA, Lap lapB){
        double lapTimeA = lapA.getLapTime();
        double lapTimeB = lapB.getLapTime();
        double lapTimeDelta = lapTimeB - lapTimeA;

        List<Double> sectorTimesA = SectorAnalyzer.getEqualSectorTimes(lapA, 3);
        List<Double> sectorTimesB = SectorAnalyzer.getEqualSectorTimes(lapB, 3);

        return new LapComparisonResult(lapTimeA, lapTimeB, lapTimeDelta, sectorTimesA, sectorTimesB);
    }
}
