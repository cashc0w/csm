/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab4;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class CircleColorChange extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Circle circle=new Circle(50);
        circle.setFill(Color.RED);
        Pane pane=new StackPane();
        pane.setPadding(new Insets(40));
        pane.getChildren().add(circle);

        circle.setOnMousePressed(e ->{
            circle.setFill(Color.GREEN);
                }
        );
        circle.setOnMouseReleased(e ->{
                    circle.setFill(Color.RED);
                }
        );
        Scene scene=new Scene(pane);
        stage.setScene(scene);
        stage.setTitle("CircleFun");
        stage.show();
    }

    public static void main(String[] args){launch();}
}
