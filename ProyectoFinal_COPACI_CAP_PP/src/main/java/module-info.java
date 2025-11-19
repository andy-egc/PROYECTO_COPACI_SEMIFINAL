module org.openjfx.proyectofinal_copaci_cap_pp {
    // JavaFX
    requires javafx.controls;
    requires javafx.fxml;
    
    // Java Standard
    requires java.desktop;  // Para javax.swing y java.awt
    requires java.sql;      // Para java.sql
    
    // BCrypt - biblioteca no modular
    requires jbcrypt;
    
    // ⭐⭐⭐ iText 7 - AGREGAR ESTAS LÍNEAS ⭐⭐⭐
    requires kernel;
    requires layout;
    requires io;
    
    // Exportar paquetes para FXML
    opens org.openjfx.proyectofinal_copaci_cap_pp to javafx.fxml;
    exports org.openjfx.proyectofinal_copaci_cap_pp;
    
    // Exportar modelos si los usas en TableView
    exports model;
    
    // Abrir controllers para FXML (si usas @FXML)
    opens view.javafx.controllers to javafx.fxml;
    exports view.javafx.controllers;
}