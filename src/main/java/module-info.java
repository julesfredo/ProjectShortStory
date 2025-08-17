module fx.projectshortstory {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens fx.projectshortstory to javafx.fxml;
    exports fx.projectshortstory;
}