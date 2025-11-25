/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab4;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Ex1 extends Application {
    private TextField textField1;
    private TextField textField2;
    private TextField resultField;

    @Override
    public void start(Stage primaryStage) {
        GridPane pane = new GridPane();
        pane.setPadding(new Insets(30, 50, 30, 50));
        pane.setHgap(10);
        pane.setVgap(10);

        textField1 = new TextField();
        textField2 = new TextField();
        resultField = new TextField();


        resultField.setEditable(false);

        Button add = new Button("Add");

        pane.add(new Label("Number 1:"), 0, 0);
        pane.add(new Label("Number 2:"), 0, 1);
        pane.add(new Label("Result:"), 0, 2);
        pane.add(textField1, 1, 0);
        pane.add(textField2, 1, 1);
        pane.add(resultField, 1, 2);
        pane.add(add, 1, 3);


        Scene scene = new Scene(pane);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Ex1");
        primaryStage.show();

//        buttonCLick addHandler = new buttonCLick();
//        add.setOnAction(addHandler);

//        add.setOnAction(new EventHandler<ActionEvent>() {
//            @Override
//            public void handle(ActionEvent actionEvent) {
//                try {
//                    double num1 = Double.parseDouble(textField1.getText());
//                    double num2 = Double.parseDouble(textField2.getText());
//                    double result = num1 + num2;
//                    resultField.setText(String.valueOf(result));
//                } catch (NumberFormatException ex) {
//                    resultField.setText("Invalid input");
//                }
//            }
//        });


        add.setOnAction(e -> {
            try {
                double num1 = Double.parseDouble(textField1.getText());
                double num2 = Double.parseDouble(textField2.getText());
                double result = num1 + num2;
                resultField.setText(String.valueOf(result));
            } catch (NumberFormatException ex) {
                resultField.setText("Invalid input");
            }
        });

    }
    public static void main(String[] args) {
        launch(args);
    }

//    class buttonCLick implements EventHandler<ActionEvent> {
//        public void handle(ActionEvent e) {
//            try {
//                double num1 = Double.parseDouble(textField1.getText());
//                double num2 = Double.parseDouble(textField2.getText());
//                double result = num1 + num2;
//                resultField.setText(String.valueOf(result));
//            } catch (NumberFormatException ex) {
//                resultField.setText("Invalid input");
//            }
//        }
//    }
}
