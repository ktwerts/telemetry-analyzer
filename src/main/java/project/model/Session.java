/**
 * Version 1.0
 * Class that defines what a session is including laps and fastest lap per session
 **/

package project.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class Session {
    private final Map<Integer, Lap> laps;
    private Lap fastestLap;

    public Session() {
        this.laps = new LinkedHashMap<>();
        this.fastestLap = null;
    }

    public void addLap(Lap lap) {
        laps.put(lap.lapNumber(), lap);
        updateFastestLap(lap);
    }

    public Lap getLap(int lapNumber) {
        return laps.get(lapNumber);
    }

    public Lap getFastestLap() {
        return fastestLap;
    }

    public Map<Integer, Lap> getLaps() {
        return laps;
    }

    private void updateFastestLap(Lap newLap) {
        if (fastestLap == null || newLap.getLapTime() < fastestLap.getLapTime()) {
            fastestLap = newLap;
        }
    }
}
