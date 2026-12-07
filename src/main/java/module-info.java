module org.example.prodesk {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires java.sql;
    requires javafx.graphics;
    requires jbcrypt;
    requires org.slf4j;

    opens org.example.prodesk to javafx.fxml;
    opens org.example.prodesk.auth to javafx.fxml;
    opens org.example.prodesk.projects to javafx.fxml;
    opens org.example.prodesk.profile to javafx.fxml;

    exports org.example.prodesk;
}