/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.test3;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.Pane;

import java.io.*;


public class Qui3part2 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        // Create a pane to hold all shapes
        //Pane pane = new Pane();
        BorderPane manager=new BorderPane();

        MenuBar menuBar = new MenuBar();
        //pane.getChildren().addAll(menuBar, manager);
        manager.setTop(menuBar);
        Menu menuFile = new Menu("File");

        menuBar.getMenus().addAll(menuFile);

        MenuItem menuItemInfo = new MenuItem("Info");
        MenuItem menuItemCopy = new MenuItem("Copy");
        MenuItem menuItemDelete = new MenuItem("Delete");
        MenuItem menuItemExit = new MenuItem("Exit");
        menuFile.getItems().addAll(menuItemInfo, menuItemCopy, menuItemDelete, menuItemExit);
        menuItemInfo.setAccelerator(KeyCombination.keyCombination("Ctrl+I"));
        menuItemCopy.setAccelerator(KeyCombination.keyCombination("Ctrl+K"));
        menuItemDelete.setAccelerator(KeyCombination.keyCombination("Ctrl+D"));
        menuItemExit.setAccelerator(KeyCombination.keyCombination("Ctrl+E"));

        HBox fileField=new HBox(); fileField.setAlignment(Pos.CENTER);
        TextField inputField=new TextField();
        fileField.getChildren().addAll(new Label("File name: "),inputField);

        HBox buttons=new HBox();buttons.setSpacing(6); buttons.setAlignment(Pos.CENTER);
        Button btInfo=new Button("Info");
        Button btCopy=new Button("Copy");
        Button btDelete=new Button("Delete");
        buttons.getChildren().addAll(btInfo,btCopy, btDelete);

//        menuItemInfo.setAccelerator(btInfo);
        VBox centerManager=new VBox();centerManager.setSpacing(10);centerManager.setPadding(new Insets(10));
        centerManager.getChildren().addAll(fileField,buttons);
        manager.setCenter(centerManager);

        Label message=new Label("Message is shown here..."); message.setMinWidth(300);
        message.setTextFill(Color.WHITE);message.setStyle("-fx-background-color:black");
        manager.setBottom(message);

        // Create a scene and place it in the stage
        Scene scene = new Scene(manager, 300, 150);
        primaryStage.setTitle("Simple File Manager");
        primaryStage.setScene(scene);
        primaryStage.show();

        menuItemInfo.setOnAction(e -> {
            System.out.println("Info...");
            try{
                FileInputStream reader=new FileInputStream(inputField.getText());
                message.setText("File "+inputField.getText()+" has "+reader.available()+" Bytes!");
            }catch (Exception x){
                message.setText("File "+inputField.getText()+" does not exist!test");
            }

        });
        btInfo.setOnAction(e -> {
            System.out.println("Info...");
            try{
                FileInputStream reader=new FileInputStream(inputField.getText());
                message.setText("File "+inputField.getText()+" has "+reader.available()+" Bytes!");
            }catch (Exception x){
                message.setText("File "+inputField.getText()+" does not exist!test");
            }

        });
        menuItemCopy.setOnAction(e -> {
            System.out.println("Copy...");
            try{
                BufferedInputStream reader=new BufferedInputStream(new FileInputStream(inputField.getText()));
                BufferedOutputStream writer=new BufferedOutputStream(new FileOutputStream(inputField.getText()+".BAK"));
                while (reader.available()>0)
                    writer.write(reader.read());
                writer.close();
                message.setText("File "+inputField.getText()+" copied to "+inputField.getText()+".BAK");
            }catch (Exception x){
                message.setText("File "+inputField.getText()+" does not exist!test");
            }
        });
        btCopy.setOnAction(e -> {
            System.out.println("Copy...");
            try{
                BufferedInputStream reader=new BufferedInputStream(new FileInputStream(inputField.getText()));
                BufferedOutputStream writer=new BufferedOutputStream(new FileOutputStream(inputField.getText()+".BAK"));
                while (reader.available()>0)
                    writer.write(reader.read());
                writer.close();
                message.setText("File "+inputField.getText()+" copied to "+inputField.getText()+".BAK");
            }catch (Exception x){
                message.setText("File "+inputField.getText()+" does not exist!test");
            }
        });
        menuItemDelete.setOnAction(e -> {
            System.out.println("Delete...");
            try{
                File file=new File(inputField.getText());
                file.delete();
                message.setText("File "+inputField.getText()+" has been deleted!");
            }catch (Exception x){
                message.setText("File "+inputField.getText()+" does not exist!test");
            }
        });
        btDelete.setOnAction(e -> {
            System.out.println("Delete...");
            try{
                File file=new File(inputField.getText());
                file.delete();
                message.setText("File "+inputField.getText()+" has been deleted!");
            }catch (Exception x){
                message.setText("File "+inputField.getText()+" does not exist!test");
            }
        });
        menuItemExit.setOnAction(e -> System.exit(0));
    }
}
