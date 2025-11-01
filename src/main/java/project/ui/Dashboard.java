/**
 * Version 1.0
 * UI design for the project, for quick navigation methods are grouped into "Builder Methods", "Creation Methods", "Updater Methods", and "Helper Methods"
 * Builder is for where every element in the UI is created, Creation is for populating what was built, Updater refreshes the information and helper is self-explanatory
 **/

package project.ui;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import project.model.*;
import project.parser.TelemetryParser;

import java.util.List;
import java.util.Objects;

public class Dashboard extends Application {

    private BorderPane root;
    private ComboBox<Integer> lapSelector;
    private ComboBox<Integer> comparisonLapSelector;
    private Label selectedLapLabel;
    private LineChart<Number, Number> speedChart;
    private LineChart<Number, Number> throttleChart;
    private LineChart<Number, Number> brakePressureChart;
    private LineChart<Number, Number> currentGearChart;
    private VBox summaryPane;
    private Pane trackMapPane;  //Ignoring warning, when the change is made to parse .ibt files I believe this will need to be global
    private Session session;

    @Override
    public void start(Stage primaryStage) {
        session = TelemetryParser.parseCSV("telemetry_test.csv");

        Integer firstLapNumber = session.getLaps().keySet().stream().findFirst().orElse(null);
        Lap firstLap = firstLapNumber != null ? session.getLap(firstLapNumber) : null;
        if (firstLap == null) return;

        List<TelemetryPoint> points = firstLap.getTelemetryPoints();
        double lapDuration = points.getLast().time();

        root = new BorderPane();
        root.setTop(buildLapSelectionPane());
        root.setCenter(buildTelemetryChartsPane(lapDuration));
        root.setRight(buildTrackMapPane());

        Scene scene = new Scene(root, 1200, 1000);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/dark-theme.css")).toExternalForm());

        primaryStage.setScene(scene);
        primaryStage.setTitle("Telemetry Dashboard");
        primaryStage.show();
        populateLapSelector();
        updateChartsForLap(firstLap, null);
        updateSectorInfoPane(firstLap, null);
    }

    //Builder Methods to arrange the program how we want

    //Controls the lap selection buttons on the top
    private HBox buildLapSelectionPane() {
        lapSelector = new ComboBox<>();
        lapSelector.setPromptText("Select lap");
        lapSelector.setPrefWidth(150);
        lapSelector.setStyle("-fx-background-color: #2b2b2b; -fx-text-fill: white");

        comparisonLapSelector = new ComboBox<>();
        comparisonLapSelector.setPrefWidth(150);
        comparisonLapSelector.setStyle("-fx-background-color: #2b2b2b; -fx-text-fill: white");

        selectedLapLabel = new Label("Lap:");
        selectedLapLabel.setStyle(
                "-fx-font-weight: bold; -fx-font-size: 16; -fx-text-fill: white; -fx-background-color: #2b2b2b");

        Label lapLabel = new Label("Lap:");
        lapLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 16; -fx-text-fill: white; -fx-background-color: #2b2b2b");

        Label compareLabel = new Label("Lap:");
        compareLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 16; -fx-text-fill: white; -fx-background-color: #2b2b2b");

        HBox lapBox = new HBox(5, lapLabel, lapSelector);
        lapBox.setAlignment(Pos.CENTER_LEFT);

        HBox compareBox = new HBox(5, compareLabel, comparisonLapSelector);
        compareBox.setAlignment(Pos.CENTER_LEFT);

        lapSelector.setOnAction(e -> {
            Lap baseLap = session.getLap(lapSelector.getValue());
            Lap compareLap = comparisonLapSelector.getValue() != null ? session.getLap(comparisonLapSelector.getValue()) : null;
            double lapDuration = baseLap.getTelemetryPoints().getLast().time();
            root.setCenter(buildTelemetryChartsPane(lapDuration));
            updateChartsForLap(baseLap, compareLap);
            updateSectorInfoPane(baseLap, compareLap);
        });

        comparisonLapSelector.setOnAction(e -> {
            Lap baseLap = session.getLap(lapSelector.getValue());
            Lap compareLap = session.getLap(comparisonLapSelector.getValue());
            updateChartsForLap(baseLap, compareLap);
            updateSectorInfoPane(baseLap, compareLap);
        });

        HBox box = new HBox(20, lapBox, compareBox);
        box.setPadding(new Insets(10));
        box.setAlignment(Pos.CENTER_LEFT);
        return box;
    }

    //Controls the charts in the grid view
    private VBox buildTelemetryChartsPane(double lapDuration) {
        NumberAxis speedAxis = createTimeAxis(lapDuration);
        NumberAxis throttleAxis = createTimeAxis(lapDuration);
        NumberAxis brakePressureAxis = createTimeAxis(lapDuration);
        NumberAxis currentGearAxis = createTimeAxis(lapDuration);

        speedChart = createTelemetryChart("Speed", speedAxis);
        throttleChart = createTelemetryChart("Throttle %", throttleAxis);
        brakePressureChart = createTelemetryChart("Brake %", brakePressureAxis);
        currentGearChart = createTelemetryChart("Gear", currentGearAxis);

        VBox sectorInfoPane = new VBox(10);
        sectorInfoPane.setPadding(new Insets(10));
        sectorInfoPane.setStyle("-fx-background-color: #1e1e1e");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(10));

        grid.add(speedChart, 0, 0);
        grid.add(throttleChart, 1, 0);
        grid.add(brakePressureChart, 0, 1);
        grid.add(currentGearChart, 1, 1);
        grid.add(sectorInfoPane, 0, 2, 2, 1);

        sectorInfoPane = new VBox(10);
        sectorInfoPane.setPadding(new Insets(10));
        sectorInfoPane.setStyle("-fx-background-color: #1e1e1e");

        summaryPane = new VBox(10);
        summaryPane.setPadding(new Insets(10));

        return new VBox(10, grid, summaryPane);
    }

    //Serves as the track map for now, the .ibt files will have the track metadata and replace this
    private Pane buildTrackMapPane() {
        trackMapPane = new Pane();
        trackMapPane.setPrefSize(500, 400);
        trackMapPane.setStyle("-fx-background-color: #2b2b2b; -fx-border-color: gray");

        Label placeholder = new Label("Track Map Placeholder");
        placeholder.setStyle("fx-text-fill: gray;");
        placeholder.setLayoutX(180);
        placeholder.setLayoutY(180);

        trackMapPane.getChildren().add(placeholder);
        return trackMapPane;
    }

    private XYChart.Series<Number, Number> buildSeries(Lap lap, String metric){
        XYChart.Series<Number, Number> series = new XYChart.Series<>();
        series.setName("Lap " + lap.lapNumber());
        for (TelemetryPoint point : lap.getTelemetryPoints()){
            series.getData().add(new XYChart.Data<>(point.time(), getMetricValue(point, metric)));
        }
        return series;
    }

    //Creation Methods, filling in the data of the zones established prior

    private LineChart<Number, Number> createTelemetryChart(String title, NumberAxis xAxis) {
        NumberAxis yAxis = switch (title){
            case "Speed" -> new NumberAxis(0, 250, 20);
            case "Throttle %", "Brake %" -> new NumberAxis(0, 100, 10);
            case "Gear" -> new NumberAxis(0, 7, 1);
            default -> new NumberAxis();
        };
        yAxis.setLabel(title);

        LineChart<Number, Number> chart = new LineChart<>(xAxis, yAxis);
        chart.setTitle(title);
        chart.setCreateSymbols(false);
        chart.setAnimated(false);
        chart.setLegendVisible(false);
        chart.setPrefHeight(350);
        return chart;
    }

    private NumberAxis createTimeAxis(double lapDuration){
        double tickUnit = Math.max(1, Math.floor(lapDuration / 10));
        NumberAxis xAxis = new NumberAxis(0, lapDuration, tickUnit);
        xAxis.setLabel("Time (s)");
        xAxis.setAutoRanging(false);
        return xAxis;
    }

    private void populateLapSelector(){
        lapSelector.setItems(FXCollections.observableArrayList(session.getLaps().keySet()));
        comparisonLapSelector.setItems(FXCollections.observableArrayList(session.getLaps().keySet()));
        lapSelector.getSelectionModel().selectFirst();
        selectedLapLabel.setText("Lap: " + lapSelector.getValue());
    }

    private String formatLapTime(double seconds){
        int mins = (int) (seconds / 60);
        int secs = (int) (seconds % 60);
        int millis = (int) ((seconds - (mins * 60 + secs)) * 1000);
        return String.format("%d:%02d:%03d", mins, secs, millis);
    }

    //Updater methods that will reflect any information changes

    private void updateChartsForLap(Lap lap1, Lap lap2){
        updateChart(speedChart, lap1, lap2, "speed");
        updateChart(throttleChart, lap1, lap2, "throttle");
        updateChart(brakePressureChart, lap1, lap2, "brake");
        updateChart(currentGearChart, lap1, lap2, "gear");
    }

    private void updateChart(LineChart<Number, Number> chart, Lap lap1, Lap lap2, String metric) {
        chart.getData().clear();

        if (lap1 != null) chart.getData().add(buildSeries(lap1, metric));
        if (lap2 != null) chart.getData().add(buildSeries(lap2, metric));
    }

    private void updateSectorInfoPane(Lap lap1, Lap lap2){
        summaryPane.getChildren().clear();

        HBox lapTimeRow = getHBox(lap1, lap2);

        HBox sectorRow1 = new HBox(20);
        sectorRow1.setStyle("-fx-font-size: 14px");

        HBox sectorRow2 = new HBox(20);
        sectorRow2.setStyle("-fx-font-size: 14px");

        List<Double> sectors1 = lap1.sectorTimes();
        List<Double> sectors2 = lap2 != null ? lap2.sectorTimes() : List.of();

        int sectorCount = lap2 != null ? Math.min(sectors1.size(), sectors2.size()) : sectors1.size();

        for (int i = 0; i < sectorCount; i++) {
            double time1 = sectors1.get(i);
            double time2 = getTime2(sectors2, i, time1);

            sectorRow1.getChildren().add(getSectorLabel(time1, time2, i));
            sectorRow2.getChildren().add(getSectorLabel(time2, time1, i));
        }

        summaryPane.getChildren().setAll(lapTimeRow, sectorRow1);
        if (lap2 != null) summaryPane.getChildren().add(sectorRow2);
    }

    //Helper methods

    private static double getTime2(List<Double> sectors2, int i, double time1) {
        if (i >= sectors2.size()) return time1;

        return sectors2.get(i);
    }

    private double getMetricValue(TelemetryPoint point, String metric){
        return switch (metric){
            case "speed" -> point.speed() * 0.621371;   //Converts speed into MPH
            case "throttle" -> point.throttle();
            case "brake" -> point.brakePressure();
            case "gear" -> point.currentGear();
            default -> 0;
        };
    }

    private HBox getHBox(Lap lap1, Lap lap2) {
        Label lap1Time = new Label("Lap " + lap1.lapNumber() + ": " + formatLapTime(lap1.getLapTime()));
        Label lap2Time = lap2 != null
                ? new Label("Lap " + lap2.lapNumber() + ": " + formatLapTime(lap2.getLapTime()))
                : new Label("");

        if (lap2 != null){
            if (lap1.getLapTime() < lap2.getLapTime()){
                lap1Time.setStyle("-fx-text-fill: green;");
                lap2Time.setStyle("-fx-text-fill: red;");
            } else if (lap1.getLapTime() > lap2.getLapTime()){
                lap1Time.setStyle("-fx-text-fill: red;");
                lap2Time.setStyle("-fx-text-fill: green;");
            } else {
                lap1Time.setStyle("-fx-text-fill: white;");
                lap2Time.setStyle("-fx-text-fill: white;");
            }
        } else {
            lap1Time.setStyle("-fx-text-fill: lightgreen;");
        }

        HBox lapTimeRow = new HBox(20, lap1Time, lap2Time);
        lapTimeRow.setStyle("-fx-font-size: 16px");
        return lapTimeRow;
    }

    private static Label getSectorLabel(double timeA, double timeB, int sectorIndex){
        Label label = new Label(String.format("Sector %d: %.2f s", sectorIndex + 1, timeA));
        if (timeA < timeB) label.setStyle("-fx-text-fill: green;");
        else if (timeA > timeB) label.setStyle("-fx-text-fill: red;");
        else label.setStyle("-fx-text-fill: white;");
        return label;
    }


    public static void main(String[] args) {
        launch(args);
    }
}