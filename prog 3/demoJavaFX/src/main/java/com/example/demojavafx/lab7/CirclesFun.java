/**
 * Noah Pouliot 2332606
 */

package com.example.demojavafx.lab7;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class CirclesFun  extends Application {

    @Override
    public void start(Stage primaryStage) {

        Pane root = new Pane();

        // Create rectangles for the panes
        Rectangle pane1 = new Rectangle(10, 20, 60, 160);
        pane1.getStyleClass().addAll("black-border", "white-fill");
        Rectangle pane2 = new Rectangle(110, 20, 60, 160);
        pane2.getStyleClass().add("white-fill");
        Rectangle pane3 = new Rectangle(210, 20, 60, 160);
        pane3.getStyleClass().add("white-fill");
        Rectangle pane4 = new Rectangle(310, 20, 60, 160);
        pane4.getStyleClass().addAll("black-border", "white-fill");


        // Create circles with different styles
        Circle circle1 = new Circle(40, 90, 30);
        circle1.getStyleClass().add("white-fill-black-stroke");
        Circle circle2 = new Circle(140, 90, 30);
        circle2.getStyleClass().add("red-fill-blue-stroke");
        Circle circle3 = new Circle(240, 90, 30);
        circle3.setId("red-stroke-green-fill");
        circle3.getStyleClass().add("red-stroke-green-fill");
        Circle circle4 = new Circle(340, 90, 30);
        circle4.getStyleClass().add("black-fill-black-stroke");

        // Add shapes to the pane
        root.getChildren().addAll(pane1, circle1, pane2, circle2, pane3, circle3, pane4, circle4);

        Scene scene = new Scene(root, 400, 300);
        scene.getStylesheets().add("file:circles.css");

        primaryStage.setTitle("Fun Circles in CSS");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
