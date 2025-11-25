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
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;


public class Calendar extends Application {
    private int DAY=1;
    private int MONTH=10;
    private int YEAR=2024;

    @Override
    public void start(Stage stage) throws Exception {
        VBox pane=new VBox();
        pane.getChildren().add(calendar(DAY,MONTH,YEAR));

        HBox controls=new HBox(); controls.setSpacing(10);
        Button priorButt=new Button("Prior");
        Button nextButt=new Button("Next");
        controls.getChildren().addAll(priorButt,nextButt);
        controls.setAlignment(Pos.CENTER);
        pane.getChildren().add(controls);

        Scene scene=new Scene(pane,600,300);
        stage.setScene(scene); stage.setTitle("Calendar");
        stage.show();

        priorButt.setOnAction(e->{
            MONTH-=1;
            if(MONTH==0){
                MONTH=12;YEAR-=1;
            }

            pane.getChildren().clear();
            pane.getChildren().addAll(calendar(DAY,MONTH,YEAR),controls);
        });
        nextButt.setOnAction(e->{
            MONTH+=1;
            if(MONTH==13){
                MONTH=1;YEAR+=1;
            }
            pane.getChildren().clear();
            pane.getChildren().addAll(calendar(DAY,MONTH,YEAR),controls);
        });
    }

    public static boolean isLeapYear(int year){
        boolean isLeapYear=true;
        if(year%4==0) {
            if (year % 100 == 0) {
                if (year % 400 == 0)
                    isLeapYear = true;
                else
                    isLeapYear=false;
            }
            else
                isLeapYear=true;
        }
        else
            isLeapYear=false;
        return isLeapYear;
    }
    public static int dayOfTheWeek(int day, int month, int year){
        int sum=year%100;sum+=sum/4;sum+=day;
        switch (month){
            case 1:
                if(isLeapYear(year))
                    sum+=1;
                break;
            case 2:
                if (isLeapYear(year))
                    sum+=4;
                else
                    sum+=3;
                break;
            case 3:sum+=4;break;
            case 4:sum+=0;break;
            case 5:sum+=2;break;
            case 6:sum+=5;break;
            case 7:sum+=0;break;
            case 8:sum+=3;break;
            case 9:sum+=6;break;
            case 10:sum+=1;break;
            case 11:sum+=4;break;
            case 12:sum+=6;break;
        }
        if(year<1800)
            sum+=4;
        else if (year<1900)
            sum+=2;
        else if (year<2100 &&year>=2000)
            sum-=1;

        if(sum%7==0)
            return 7;
        return sum%7;
    }
    public static int maxDay(int month,int year){
        int maxDays=31;
        switch (month){
            case 1: maxDays=31;break;
            case 2:
                if (isLeapYear(year))
                    maxDays=29;
                else
                    maxDays=28;
                break;
            case 3:maxDays=31;break;
            case 4:maxDays=30;break;
            case 5:maxDays=31;break;
            case 6:maxDays=30;break;
            case 7:maxDays=30;break;
            case 8:maxDays=31;break;
            case 9:maxDays=30;break;
            case 10:maxDays=31;break;
            case 11:maxDays=30;break;
            case 12:maxDays=31;break;
        }
        return maxDays;
    }

    public static VBox calendar(int day,int month,int year){
        String[] months={"January","February", "March","April",
                "May", "June", "July", "August", "September","October",
                "November", "December"};
//        int day=DAY;
//        int month=MONTH;
//        int year=YEAR;
        //Finding day of the week corresponding to date above
        int dayOfTheWeek=dayOfTheWeek(day,month,year);

        GridPane calendar=new GridPane();
        calendar.setHgap(5);calendar.setAlignment(Pos.CENTER);
        calendar.add(new Label("Sunday"),0,0);
        calendar.add(new Label("Monday"),1,0);
        calendar.add(new Label("Tuesday"),2,0);
        calendar.add(new Label("Wednesday"),3,0);
        calendar.add(new Label("Thursday"),4,0);
        calendar.add(new Label("Friday"),5,0);
        calendar.add(new Label("Saturday"),6,0);

        Integer count=day;
        int start=dayOfTheWeek-1;
        for(int rows=1;rows<=6;rows++){
            for (int columns=start;columns<7;columns++){
                Label dayLabel=new Label(count.toString());
                if(count<15&&rows>4)
                    dayLabel.setTextFill(Color.GRAY);
                calendar.add(dayLabel,columns,rows);
                if(count>=maxDay(month,year)){
                    count=0;
                }
                count++;
            }
            start=0;
        }

        Integer lastDay=maxDay(month-1,year);
        for(int columns=dayOfTheWeek-2;columns>=0;columns--){
            Label dayLabel=new Label(lastDay.toString());
            dayLabel.setTextFill(Color.GRAY);
            calendar.add(dayLabel,columns,1);
            lastDay--;
        }


        VBox pane=new VBox();
        pane.setAlignment(Pos.CENTER);
        pane.getChildren().addAll(new Label(months[month-1]+", "+year),calendar);
        return pane;
    }
}
