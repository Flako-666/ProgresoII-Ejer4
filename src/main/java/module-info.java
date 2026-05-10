module com.studyflow.progresoiiejeriv {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.studyflow.progresoiiejeriv to javafx.fxml;
    exports com.studyflow.progresoiiejeriv;
}