package org.example.graphicstask2_2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        EllipseDrawer ellipseDrawer = new EllipseDrawer(400, 300);
        ellipseDrawer.drawEllipse(200, 150, 200, 100, javafx.scene.paint.Color.RED);
        ellipseDrawer.drawEllipse(100, 100, 80, 120, javafx.scene.paint.Color.BLUE);
        ellipseDrawer.drawEllipse(300, 200, 150, 150, javafx.scene.paint.Color.GREEN);

        StackPane root = new StackPane();
        root.getChildren().add(ellipseDrawer.getCanvas());

        Scene scene = new Scene(root, 400, 300);
        stage.setTitle("Ellipse Drawing Demo");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}