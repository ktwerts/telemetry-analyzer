/**
 * Version 1.0
 * Class that defines what a lap is, including sector times for each lap, a grabber to get the lap time, assign lap number and grab the telemetry points for different values
 **/

package project.model;

import java.util.ArrayList;
import java.util.List;

public record Lap(int lapNumber, List<TelemetryPoint> points) {

    public List<Double> sectorTimes(){
        List<Double> times = new ArrayList<>();
        if (points.isEmpty()) return times;

        double lastSectorStart = 0;
        int currentSector = points.getFirst().sector();

        for (TelemetryPoint point : points) {
            if (point.sector() != currentSector){
                times.add(point.time() - lastSectorStart);
                lastSectorStart = point.time();
                currentSector = point.sector();
            }
        }

        double finalTime = points.getLast().time();
        times.add(finalTime - lastSectorStart);
        return times;
    }

    public double getLapTime() {
        if (points == null || points.isEmpty()) {
            return 0.0;
        }
        double startTime = points.getFirst().time();
        double endTime = points.getLast().time();
        return endTime - startTime;
    }

    public int getLapNumber() {
        return lapNumber;
    }

    public List<TelemetryPoint> getTelemetryPoints() {
        return points;
    }

    //May implement later
    /*
     public double getMaxSpeed() {
        double maxSpeed = 0.0;
        for (TelemetryPoint point : points) {
            if (point.speed() > maxSpeed) {
                maxSpeed = point.speed();
            }
            if (points == null || points.isEmpty()) {
                return 0.0;
            }
        }
        return maxSpeed;
    }
     */
}
