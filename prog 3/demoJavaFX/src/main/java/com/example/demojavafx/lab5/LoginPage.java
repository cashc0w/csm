/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab5;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;


public class LoginPage extends Application {

    @Override
    public void start(Stage stage) throws Exception {


        Label title=new Label("Enter your Username and Password:");
        title.setAlignment(Pos.CENTER);

        HBox userH=new HBox();
        userH.setAlignment(Pos.CENTER);
        TextField userField=new TextField();
        userH.getChildren().addAll(new Label("Username:\t"),userField);

        HBox passwordH=new HBox();
        passwordH.setAlignment(Pos.CENTER);
        PasswordField passwordField=new PasswordField();
        passwordH.getChildren().addAll(new Label("Password:  \t"),passwordField);


        Button login=new Button("Login");

        Label information=new Label();

        VBox box=new VBox();
        box.setSpacing(10);
        box.setAlignment(Pos.CENTER);
        box.getChildren().addAll(title,userH,passwordH,login,information);

//        pane.
//        pane.getChildren().add(box);
        Scene scene=new Scene(box,500,300);
        stage.setTitle("login page");
        stage.setScene(scene);stage.show();

        login.setOnAction(e->{
            String usernameInput=userField.getText();
            String passwordInput=passwordField.getText();
            String inputInfo="UserName="+usernameInput+", Password="+passwordInput;
            if(usernameInput.equals("JohnSmith") && passwordInput.equals("Montreal$2023"))
                information.setText(inputInfo+"\nThis user is verified!");
            else
                information.setText(inputInfo+"\nThis user is unverified!");
        });
    }


}
