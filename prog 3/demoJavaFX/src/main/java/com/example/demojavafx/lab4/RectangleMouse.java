/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab4;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class RectangleMouse extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Rectangle rectangle = new Rectangle();
        rectangle.setX(80);
        rectangle.setY(50);
        rectangle.setWidth(100);
        rectangle.setHeight(30);
        rectangle.setFill(Color.WHITE);
        rectangle.setStroke(Color.BLACK);

        Label text = new Label("Move the mouse!");
        text.relocate(100, 25);
        //text.setAlignment(80,40);
        Pane pane = new Pane();
        pane.setMinWidth(400);
        pane.setMinHeight(300);
        //pane.setPadding(new Insets(40));
        pane.getChildren().addAll(rectangle, text);


        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.setTitle("RectangleMosue");
        stage.show();
        scene.setOnMouseMoved(e -> {
            if (rectangle.contains(e.getX(), e.getY())) {
                text.setText("Mouse is in rectangle");
            }else
                text.setText("Mouse is outside of rectangle");
        });
    }

    public static void main(String[] args) {
        launch();
    }
}
