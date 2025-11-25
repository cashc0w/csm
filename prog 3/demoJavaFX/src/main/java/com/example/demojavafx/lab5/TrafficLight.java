/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab5;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;


public class TrafficLight extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        BorderPane pane=new BorderPane();
        HBox controls=new HBox();

        RadioButton redButton=new RadioButton("Red");
        RadioButton yellowButton=new RadioButton("Yellow");
        RadioButton greenButton=new RadioButton("Green");
        ToggleGroup buttons=new ToggleGroup();
        redButton.setToggleGroup(buttons);yellowButton.setToggleGroup(buttons);greenButton.setToggleGroup(buttons);
        controls.getChildren().addAll(redButton,yellowButton,greenButton);
        controls.setAlignment(Pos.CENTER);
        pane.setBottom(controls);


        VBox lightV=new VBox();
        Circle redLight=new Circle(18,Color.WHITE);redLight.setStroke(Color.BLACK);
        Circle yellowLight=new Circle(18,Color.WHITE);yellowLight.setStroke(Color.BLACK);
        Circle greenLight=new Circle(18,Color.WHITE);greenLight.setStroke(Color.BLACK);
        lightV.getChildren().addAll(redLight,yellowLight,greenLight); lightV.alignmentProperty();
        lightV.setMaxHeight(120);lightV.setMaxWidth(40);
        String cssLayout = "-fx-border-color: black;\n" +
                "-fx-border-insets: 1;\n" +
                "-fx-border-width: 2;\n" ;
        lightV.setStyle(cssLayout);
        pane.setCenter(lightV);
        Scene scene=new Scene(pane,200,200);
        stage.setScene(scene); stage.setTitle("Traffic Light");
        stage.show();

        redButton.setOnAction(e->{
            redLight.setFill(Color.RED);
            yellowLight.setFill(Color.WHITE);
            greenLight.setFill(Color.WHITE);
        });
        yellowButton.setOnAction(e->{
            redLight.setFill(Color.WHITE);
            greenLight.setFill(Color.WHITE);
            yellowLight.setFill(Color.YELLOW);
        });
        greenButton.setOnAction(e->{
            redLight.setFill(Color.WHITE);
            greenLight.setFill(Color.GREEN);
            yellowLight.setFill(Color.WHITE);
        });
    }


}
