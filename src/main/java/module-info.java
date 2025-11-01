module project {
    requires javafx.controls;
    requires javafx.graphics;

    exports project.ui to javafx.graphics;
    exports project.model;
    exports project.parser;
}