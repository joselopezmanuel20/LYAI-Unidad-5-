module com.memesystems.analizadorsintetico {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens com.memesystems.analizadorsintetico to javafx.fxml;
    exports com.memesystems.analizadorsintetico;
}