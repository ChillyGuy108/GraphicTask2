module org.example.graphicstask2_2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.graphicstask2_2 to javafx.fxml;
    exports org.example.graphicstask2_2;
}