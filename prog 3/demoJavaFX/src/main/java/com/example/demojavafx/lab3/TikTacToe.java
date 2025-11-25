/**
 * Noah Pouliot 2332606
 */

package com.example.demojavafx.lab3;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.*;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.*;

import java.io.IOException;

public class TikTacToe extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        GridPane grid=new GridPane();


        for(int i=0; i<3;i++)
            for(int j=0; j<3; j++){
                ImageView imageView=new ImageView();
                imageView.setFitWidth(100);
                imageView.setFitHeight(100);

                int randomizer=(int)(Math.random()*2);
                if(randomizer==0)
                    imageView.setImage(new Image("file:o.gif"));
                else
                    imageView.setImage(new Image("file:x.gif"));
                grid.add(imageView,i,j);
            }

        grid.setStyle("-fx-background-color: white; -fx-grid-lines-visible: true");

        grid.setAlignment(Pos.CENTER);

        Scene scene=new Scene(grid);

        stage.setTitle("TikTacToe!");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}