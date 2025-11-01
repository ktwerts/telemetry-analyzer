/**
 * Version 1.0
 * Class that for now creates three equal sectors based off of fake data, when .ibt parsing is implemented it will pull the sector metadata from the track
 **/
package project.model;

import java.util.List;
import java.util.ArrayList;

public class SectorAnalyzer {
    //Placeholder until I implement parsing .ibt files for sector metadata
    /*
    public static List<Integer> generateSectorBoundaries(Lap lap, int sectorCount){
        int totalPoints = lap.getTelemetryPoints().size();
        int sectorSize = totalPoints / sectorCount;

        List<Integer> sectorBoundaries = new ArrayList<>();
        for (int i = 0; i <= sectorCount; i++){
            sectorBoundaries.add(Math.min(i * sectorSize, totalPoints));
        }

        if (sectorBoundaries.getLast() != totalPoints){
            sectorBoundaries.set(sectorBoundaries.size() - 1, totalPoints);
        }
        return sectorBoundaries;
    }

     */

    public static List<Double> getEqualSectorTimes(Lap lap, int numberOfSectors) {
        List<TelemetryPoint> points = lap.points();
        int totalPoints = points.size();

        List<Double> sectorTimes = new ArrayList<>();
        int sectorSize = totalPoints / numberOfSectors;

        for (int i = 0; i < sectorSize; i++) {
            int startIndex = i * sectorSize;
            int endIndex = (i == numberOfSectors - 1) ? (totalPoints - 1) : (startIndex + sectorSize);

            double startTime = points.get(startIndex).time();
            double endTime = points.get(endIndex).time();
            sectorTimes.add(endTime - startTime);
        }

        return sectorTimes;
    }

}
