package project.parser;

import project.model.Session;
import project.model.Lap;
import project.model.TelemetryPoint;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;

public class TelemetryParser {
    public static Session parseCSV(String resourceName) {
        Session session = new Session();
        Map<Integer, List<TelemetryPoint>> lapMap = new LinkedHashMap<>();

        try {
            InputStream input = TelemetryParser.class.getClassLoader().getResourceAsStream(resourceName);
            if (input == null) {
                throw new IllegalArgumentException("Resource not found: " + resourceName);
            }

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(input))) {
                String line;
                boolean skipHeader = true;

                while ((line = reader.readLine()) != null) {
                    if (skipHeader) {
                        skipHeader = false;
                        continue;
                    }
                    String[] tokens = line.split(",");
                    if (tokens.length < 6) {
                        System.err.println("Skipping entry: " + line);
                        continue;
                    }

                    try {
                        int lapNumber = Integer.parseInt(tokens[0].trim());
                        TelemetryPoint point = getTelemetryPoint(tokens);
                        lapMap.computeIfAbsent(lapNumber, k -> new ArrayList<>()).add(point);
                    } catch (NumberFormatException nfe) {
                        System.err.println("Skipping entry: " + line);
                    }
                }
            }

            for (Map.Entry<Integer, List<TelemetryPoint>> entry : lapMap.entrySet()) {
                Lap lap = new Lap(entry.getKey(), entry.getValue());
                session.addLap(lap);
            }
        } catch (Exception e) {
            System.err.println("Error parsing: " + e.getMessage());
        }
        return session;
    }

    private static TelemetryPoint getTelemetryPoint(String[] tokens) {
        double time = Double.parseDouble(tokens[1].trim());
        double speed = Double.parseDouble(tokens[2].trim());
        double throttle = Double.parseDouble(tokens[3].trim());
        double brake = Double.parseDouble(tokens[4].trim());
        int gear = Integer.parseInt(tokens[5].trim());
        int sector = Integer.parseInt(tokens[6].trim());

        return new TelemetryPoint(time, speed, throttle, brake, gear, sector);
    }
}