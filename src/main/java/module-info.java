module com.andreea.online_library {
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
    requires java.desktop;

    opens com.andreea.online_library.repository to javafx.fxml;
    exports com.andreea.online_library.repository;
    opens com.andreea.online_library.connection to java.sql;
    exports com.andreea.online_library.connection;
}