/**
 * Version 1.0
 * Main method that initially served to test out all logic before designing/implementing the UI, now that the UI exist this code doesn't do anything
 * but if needed for troubleshooting outside the UI it exists here
 **/
package project;

import project.model.*;
import project.parser.TelemetryParser;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Session session = TelemetryParser.parseCSV("telemetry_test.csv");

        Lap lap1 = session.getLap(1);
        Lap lap2 = session.getLap(2);
        Lap fastestLap = session.getFastestLap();

        LapComparisonResult result = LapAnalyzer.compareLaps(lap1, lap2);

        System.out.println("Lap 1 Time: " + formatLapTime(result.lapTimeA()));
        System.out.println("Lap 2 Time: " + formatLapTime(result.lapTimeB()));
        System.out.printf("Lap Time Delta: %s%n", formatLapTime(result.lapTimeDelta()));
        System.out.printf("Fastest Lap: Lap " + fastestLap.getLapNumber() + " " + formatLapTime(fastestLap.getLapTime()) + "%n");

        List<Double> sectorDeltas = result.getSectorDeltas();

        for (int i = 0; i < sectorDeltas.size(); i++) {
            System.out.printf("Sector %d Delta: %.3f%n", i + 1, sectorDeltas.get(i));
        }

        System.out.println("\n--- Telemetry ---");
        for (Lap lap : session.getLaps().values()) {
            System.out.println("Lap " + lap.getLapNumber());
            for (TelemetryPoint point: lap.getTelemetryPoints()){
                System.out.printf("Time: %.3f | Speed: %.2f | Throttle: %.2f | Brakes: %.2f | Gear: %d%n",
                        point.time(), point.speed(), point.throttle(), point.brakePressure(), point.currentGear());
            }
            System.out.println();
        }
    }

    public static String formatLapTime(double lapTime){
        int minutes = (int) (lapTime / 60);
        int seconds = (int) (lapTime % 60);
        int milliseconds = (int) Math.round((lapTime - (minutes * 60 + seconds)) * 1000);

        return String.format("%d:%02d:%03d", minutes, seconds, milliseconds);
    }
}
