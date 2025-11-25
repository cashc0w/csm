/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab5;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;


public class FunFigures extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Circle circle=new Circle(50,Color.WHITE);circle.setStroke(Color.BLACK);
        Rectangle rectangle=new Rectangle(120,50,Color.WHITE);rectangle.setStroke(Color.BLACK);
        Ellipse ellipse=new Ellipse(60,30);ellipse.setStroke(Color.BLACK);ellipse.setFill(Color.WHITE);

        HBox controls=new HBox(); controls.setSpacing(10);
        RadioButton circleButton=new RadioButton("Circle");
        RadioButton squareButton=new RadioButton("Rectangle");
        RadioButton ellipseButton=new RadioButton("Ellipse");
        ToggleGroup buttons=new ToggleGroup();
        circleButton.setToggleGroup(buttons);squareButton.setToggleGroup(buttons);ellipseButton.setToggleGroup(buttons);
        CheckBox fillCheck=new CheckBox("Fill");
        controls.getChildren().addAll(circleButton,squareButton,ellipseButton,fillCheck);
        controls.setAlignment(Pos.CENTER);

        StackPane shapes=new StackPane();

        BorderPane pane=new BorderPane(shapes);
        pane.setBottom(controls);


        Scene scene=new Scene(pane,400,220);
        stage.setScene(scene); stage.setTitle("FunShapes");
        stage.show();

        circleButton.setOnAction(e->{
            shapes.getChildren().clear();
            shapes.getChildren().add(circle);
        });
        squareButton.setOnAction(e->{
            shapes.getChildren().clear();
            shapes.getChildren().add(rectangle);
        });
        ellipseButton.setOnAction(e->{
            shapes.getChildren().clear();
            shapes.getChildren().add(ellipse);
        });
        fillCheck.setOnAction(e->{
            if(fillCheck.isSelected()){
                circle.setFill(Color.BLACK);
                rectangle.setFill(Color.BLACK);
                ellipse.setFill(Color.BLACK);
            }else{
                circle.setFill(Color.WHITE);
                rectangle.setFill(Color.WHITE);
                ellipse.setFill(Color.WHITE);
            }

        });
    }


}
