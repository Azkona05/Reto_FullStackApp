module eus.tartanga.pearlmarket {
    // JavaFX
    requires javafx.controls;
    requires javafx.fxml;

    // Hibernate y JDBC (MySQL y PostgreSQL)
    requires jakarta.persistence;
    requires org.hibernate.orm.core;
    requires java.sql;
    requires java.naming;

    // JavaFX tiene que poder arrancar la aplicación
    exports eus.tartanga.pearlmarket to javafx.graphics;
    exports eus.tartanga.pearlmarket.util to javafx.graphics;

    // Los FXML acceden a los controladores y a los componentes propios
    opens eus.tartanga.pearlmarket.controller to javafx.fxml;
    opens eus.tartanga.pearlmarket.vistas to javafx.fxml;

    // Hibernate accede a las entidades
    opens eus.tartanga.pearlmarket.modelo to org.hibernate.orm.core;
}
