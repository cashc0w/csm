/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab3;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class StickMan extends Application {
    @Override
    public void start(Stage primaryStage) {
        Pane pane=new Pane();
        Line topLine=new Line(90,40,210,40);
        Line hangerLine= new Line(210,40,210,70);
        Line pole=new Line(90,40, 90,240);
        Circle head=new Circle(210,85,15,Color.BLACK);
        head.setFill(Color.WHITE);
        head.setStroke(Color.BLACK);
        Line body=new Line(210,100,210,160);
        Line leg1=new Line(210,160,180,185);
        Line leg2=new Line(210,160,240,185);
        Line arm1=new Line(210,130,180,105);
        Line arm2=new Line(210,130,240,105);
        Ellipse base=new Ellipse();
        base.setRadiusX(40);
        base.setRadiusY(15);
        base.setCenterX(90);
        base.setCenterY(240);
        base.setFill(Color.WHITE);
        base.setStroke(Color.BLACK);
        Rectangle baseHider=new Rectangle(50,240,80,20);
        baseHider.setFill(Color.WHITE);

        pane.getChildren().addAll(topLine,hangerLine, pole, head,body,leg1,leg2,arm1, arm2,base,baseHider);

        Scene scene=new Scene(pane,290,260);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Hangman");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}