/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab4;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.IOException;

public class Ex2 extends Application {
    public TextField textField1= new TextField();;
    public TextField textField2= new TextField();;
    public TextField resultField= new TextField();;


    @Override
    public void start(Stage stage) throws IOException {
        textField1.setPrefColumnCount(3);
        textField2.setPrefColumnCount(3);
        resultField.setPrefColumnCount(3);

        Label num1=new Label("Number 1:");
        Label num2=new Label("Number 3:");
        Label res=new Label("Result:");

        FlowPane pane=new FlowPane();

        pane.setPadding(new Insets(30,50,30,50));
        pane.setHgap(10);
        pane.setVgap(10);
        pane.getChildren().addAll(num1,textField1,num2,textField2,res,resultField);

        BorderPane  bigPane=new BorderPane();


        Button add=new Button("Add");
        Button subtract=new Button("Subtract");
        Button multiply=new Button("Multiply");
        Button divide=new Button("Divide");
        Button power=new Button("Power");
        HBox controls=new HBox(add,subtract,multiply,divide,power);
        controls.setSpacing(10);
        controls.setAlignment(Pos.CENTER);
        bigPane.setCenter(pane);
        bigPane.setBottom(controls);

        add.setOnAction(e -> {
            try {
                double number1 = Double.parseDouble(textField1.getText());
                double number2 = Double.parseDouble(textField2.getText());
                double result = number1 + number2;
                resultField.setText(String.valueOf(result));
            } catch (NumberFormatException ex) {
                resultField.setText("Invalid input");
            }
        });
        subtract.setOnAction(e -> {
            try {
                double number1 = Double.parseDouble(textField1.getText());
                double number2 = Double.parseDouble(textField2.getText());
                double result = number1 - number2;
                resultField.setText(String.valueOf(result));
            } catch (NumberFormatException ex) {
                resultField.setText("Invalid input");
            }
        });
        multiply.setOnAction(e -> {
            try {
                double number1 = Double.parseDouble(textField1.getText());
                double number2 = Double.parseDouble(textField2.getText());
                double result = number1 * number2;
                resultField.setText(String.valueOf(result));
            } catch (NumberFormatException ex) {
                resultField.setText("Invalid input");
            }
        });
        divide.setOnAction(e -> {
            try {
                double number1 = Double.parseDouble(textField1.getText());
                double number2 = Double.parseDouble(textField2.getText());
                double result = number1 / number2;
                resultField.setText(String.valueOf(result));
            } catch (NumberFormatException ex) {
                resultField.setText("Invalid input");
            }
        });
        power.setOnAction(e -> {
            try {
                double number1 = Double.parseDouble(textField1.getText());
                double number2 = Double.parseDouble(textField2.getText());
                double result = Math.pow(number1,number2);
                resultField.setText(String.valueOf(result));
            } catch (NumberFormatException ex) {
                resultField.setText("Invalid input");
            }
        });

        Scene scene=new Scene(bigPane);
        stage.setTitle("Calculator");
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }
}
