package project.model;

/**
 * Version 1.0
 * Defines the different variables that the telemetry app will read and serve as our object
 **/
public record TelemetryPoint(double time, double speed, double throttle,
                             double brakePressure, int currentGear, int sector) {
}