/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab8;

import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.CubicCurveTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.stage.Stage;

public class FunnyCircle extends Application {
    @Override
    public void start(Stage primaryStage) {
        Pane pane=new Pane();

        Circle circle=new Circle(60); circle.setFill(Color.BLACK); circle.setStroke(Color.BLACK);
        circle.centerXProperty().bind(pane.widthProperty().divide(2));
        circle.centerYProperty().bind(pane.heightProperty().divide(2));

        Path figure=new Path(); figure.setFill(Color.WHITE);
        CubicCurveTo cubic1=new CubicCurveTo();
        cubic1.xProperty().bind(pane.widthProperty().divide(2)); cubic1.yProperty().bind(pane.heightProperty().divide(2).subtract(60));
        cubic1.controlX1Property().bind(pane.widthProperty().divide(2).subtract(45));cubic1.controlY1Property().bind(pane.heightProperty().divide(2).add(30));
        cubic1.controlX2Property().bind(pane.widthProperty().divide(2).add(45));cubic1.controlY2Property().bind(pane.heightProperty().divide(2).subtract(30));

        CubicCurveTo cubic2=new CubicCurveTo();
        cubic2.xProperty().bind(pane.widthProperty().divide(2)); cubic2.yProperty().bind(pane.heightProperty().divide(2).subtract(60));
        cubic2.controlX1Property().bind(pane.widthProperty().divide(2).add(45));cubic2.controlY1Property().bind(pane.heightProperty().divide(2).add(30));
        cubic2.controlX2Property().bind(pane.widthProperty().divide(2).subtract(45));cubic2.controlY2Property().bind(pane.heightProperty().divide(2).subtract(30));

        MoveTo start=new MoveTo();
        start.xProperty().bind(pane.widthProperty().divide(2));
        start.yProperty().bind(pane.heightProperty().divide(2).add(60));

        MoveTo start2=new MoveTo();
        start2.xProperty().bind(pane.widthProperty().divide(2));
        start2.yProperty().bind(pane.heightProperty().divide(2).add(60));

        figure.getElements().addAll(start,cubic1,start2,cubic2);


        pane.getChildren().addAll(circle,figure);

        Scene scene=new Scene(pane,290,290);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Funny Circle");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}