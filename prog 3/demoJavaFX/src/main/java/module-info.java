module com.example.demojavafx {
    requires javafx.controls;
    requires javafx.graphics;
    requires javafx.fxml;
    requires java.desktop;
    requires java.sql;


    opens com.example.demojavafx to javafx.fxml;
    exports com.example.demojavafx;
    exports com.example.demojavafx.lab3;
    opens com.example.demojavafx.lab3 to javafx.fxml;
    exports com.example.demojavafx.lab4;
    opens com.example.demojavafx.lab4 to javafx.fxml;
    exports com.example.demojavafx.test2;
    opens com.example.demojavafx.test2 to javafx.fxml;
    exports com.example.demojavafx.lab5;
    opens com.example.demojavafx.lab5 to javafx.fxml;
    exports com.example.demojavafx.lab6;
    opens com.example.demojavafx.lab6 to javafx.fxml;
    exports com.example.demojavafx.lab7;
    opens com.example.demojavafx.lab7 to javafx.fxml;
    exports com.example.demojavafx.lab8;
    opens com.example.demojavafx.lab8 to javafx.fxml;
    exports com.example.demojavafx.test3;
    opens com.example.demojavafx.test3 to javafx.fxml;
    exports com.example.demojavafx.lab9;
    opens com.example.demojavafx.lab9 to javafx.fxml;
    exports com.example.demojavafx.lab10;
    opens com.example.demojavafx.lab10 to javafx.fxml;
}