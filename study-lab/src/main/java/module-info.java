module ku.cs {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens ku.cs.studylab to javafx.fxml;
    exports ku.cs.studylab;
    exports ku.cs.controllers;
    opens ku.cs.controllers to javafx.fxml;

    exports ku.cs.controllers.components;
    opens ku.cs.controllers.components to javafx.fxml;

    exports ku.cs.models;
    opens ku.cs.models to javafx.base;
}