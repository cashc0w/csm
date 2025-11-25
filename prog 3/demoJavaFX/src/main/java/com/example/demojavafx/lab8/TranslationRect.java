/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab8;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.stage.Stage;

public class TranslationRect extends Application {
    @Override
    public void start(Stage primaryStage) {
        BorderPane pane=new BorderPane();
        Pane space=new Pane();

        HBox controls=new HBox();
        TextField xField=new TextField(); xField.setPrefColumnCount(5);
        TextField yField=new TextField(); yField.setPrefColumnCount(5);
        Button translation=new Button("Translation");
        controls.getChildren().addAll(new Label("X:"), xField,new Label("Y:"), yField, translation);
        controls.setSpacing(6); controls.setAlignment(Pos.CENTER);
        controls.setPadding(new Insets(0,0,5,0));

        Rectangle rect=new Rectangle(40,40,50,40);
        space.getChildren().add(rect);

        pane.setCenter(space);
        pane.setBottom(controls);

        Scene scene=new Scene(pane,500,300);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Funny Circle");
        primaryStage.show();

        translation.setOnAction(e->{
            rect.setX(Integer.parseInt(xField.getText()));
            rect.setY(Integer.parseInt(yField.getText()));
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}