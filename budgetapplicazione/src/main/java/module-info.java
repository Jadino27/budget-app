module com.jad.budgetapplicazione {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires com.google.gson;

    opens com.jad.budgetapplicazione to javafx.fxml;
    opens com.jad.budgetapplicazione.controller to javafx.fxml;
    opens com.jad.budgetapplicazione.model to com.google.gson;
    opens com.jad.budgetapplicazione.service to com.google.gson;

    exports com.jad.budgetapplicazione;
    exports com.jad.budgetapplicazione.controller;
}
