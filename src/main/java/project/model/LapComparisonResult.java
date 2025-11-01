/**
 * Version 1.0
 * Class that compares laps and will compare the time difference between sectors/laps (the delta)
 **/
package project.model;

import java.util.ArrayList;
import java.util.List;

public record LapComparisonResult(double lapTimeA, double lapTimeB, double lapTimeDelta, List<Double> sectorTimesA,
                                  List<Double> sectorTimesB) {

    public List<Double> getSectorDeltas() {
        List<Double> deltas = new ArrayList<>();
        for (int i = 0; i < sectorTimesA.size(); i++) {
            deltas.add(sectorTimesA.get(i) - sectorTimesB.get(i));
        }
        return deltas;
    }
}
