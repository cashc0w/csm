/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.test2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import javax.swing.text.StyledEditorKit;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class part2 extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        BorderPane pane=new BorderPane();
        pane.setPadding(new Insets(20,60,20,60));
        String givenText="";
        try{
            File file=new File("myFile.txt");
            Scanner scanner=new Scanner(file);
            givenText= scanner.nextLine();//finding the text in the file
        }catch (Exception ex){
            System.out.println("myFile.txt not found");
        }
        //System.out.println(givenText);

        Label text=new Label(givenText);//creating the text using the found text
        text.setFont(Font.font("Arial", FontWeight.NORMAL, FontPosture.REGULAR,20));
        text.setAlignment(Pos.CENTER);
        pane.setCenter(text);

        HBox controls=new HBox();
        ImageView increase=new ImageView();
        increase.setImage(new Image("file:Inc.jpg"));increase.setFitWidth(25);increase.setFitHeight(25);
        ImageView decrease=new ImageView();
        decrease.setImage(new Image("file:Dec.jpg"));decrease.setFitWidth(25);decrease.setFitHeight(25);
        ImageView bold=new ImageView();
        bold.setImage(new Image("file:Bld.jpg"));bold.setFitWidth(25);bold.setFitHeight(25);
        ImageView col=new ImageView();
        col.setFitWidth(25);col.setFitHeight(25);col.setImage(new Image("file:Col.jpg"));
        controls.getChildren().addAll(increase,decrease,bold,col);
        controls.setAlignment(Pos.CENTER);controls.setPadding(new Insets(20,20,30,0));
        pane.setBottom(controls);



        increase.setOnMouseClicked(e->{
            FontWeight fontWeight=text.getFont().getStyle().contains("Bold") ? FontWeight.BOLD:FontWeight.NORMAL;
            text.setFont(Font.font(text.getFont().getFamily(),fontWeight,text.getFont().getSize()+1));
        });
        decrease.setOnMouseClicked(e->{
            FontWeight fontWeight=text.getFont().getStyle().contains("Bold") ? FontWeight.BOLD:FontWeight.NORMAL;
            text.setFont(Font.font(text.getFont().getFamily(),fontWeight,text.getFont().getSize()-1));
        });
        bold.setOnMouseClicked(e->{
            text.setFont(Font.font(text.getFont().getFamily(),FontWeight.BOLD, text.getFont().getSize()));
        });
        col.setOnMouseClicked(e->{
            text.setTextFill(Color.BLUE);

        });

        Scene scene=new Scene(pane);
        stage.setScene(scene);
        stage.setTitle("TextFormater");
        stage.show();
    }

    public static void main(String[] args){launch();}

}
