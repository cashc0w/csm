/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab5;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;


public class UserLogin extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        ArrayList<String> users=new ArrayList<>();
        try{
            File file=new File("users.txt");
            Scanner scanner=new Scanner(file);

            while(scanner.hasNext()){
                users.add(scanner.nextLine());
            }
        }catch(IOException ex){
            System.out.println("Users.txt not found");
        }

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

            if(users.contains(usernameInput.trim()+" "+passwordInput.trim()))
                information.setText(inputInfo+"\nThis user is verified!");
            else
                information.setText(inputInfo+"\nThis user is unverified!");
        });
    }
}
