/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package View;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 *
 * @author ahmed
 */
public class FruitNinja extends Application {
    
    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Fruit Ninja Master");
        Pane p = new Pane();
        
        Text fruits = new Text("Fruit Ninja\n   Master");
        fruits.setLayoutX(110);
        fruits.setLayoutY(120);
        fruits.setFill(Color.RED);
        fruits.setFont(Font.font("Gang Of Three",85));
        fruits.setStyle("-fx-background-color: transparent;");
        fruits.setStroke(Color.BLACK);
        fruits.setStrokeWidth(3);
        
        Button level_1 = new Button("Easy");
        level_1.setLayoutX(100);
        level_1.setLayoutY(280);
        level_1.setTextFill(Color.BLUE);
        level_1.setFont(Font.font("Gang Of Three",40));
        level_1.setStyle("-fx-background-color: transparent;");
        
        Button level_2 = new Button("Medium");
        level_2.setLayoutX(225);
        level_2.setLayoutY(280);
        level_2.setTextFill(Color.BLUE);
        level_2.setFont(Font.font("Gang Of Three",40));
        level_2.setStyle("-fx-background-color: transparent;");
        
        Button level_3 = new Button("Hard");
        level_3.setLayoutX(400);
        level_3.setLayoutY(280);
        level_3.setTextFill(Color.BLUE);
        level_3.setFont(Font.font("Gang Of Three",40));
        level_3.setStyle("-fx-background-color: transparent;");
        
        Button arcade1 = new Button("Arcade");
        arcade1.setLayoutX(220);
        arcade1.setLayoutY(330);
        arcade1.setTextFill(Color.BLUE);
        arcade1.setStyle("-fx-background-color: transparent;");
        arcade1.setFont(Font.font("Gang Of Three",40));
        
        Button exit = new Button("Exit");
        exit.setLayoutX(520);
        exit.setLayoutY(350);
        exit.setTextFill(Color.BLUE);
        exit.setFont(Font.font("Gang Of Three",40));
        exit.setStyle("-fx-background-color: transparent;");
        
        Level1 level1 = new Level1();
        Level2 level2 = new Level2();
        Level3 level3 = new Level3();
        Arcade arcade = new Arcade();
        
        Scene mainMenu = new Scene(p,650, 420);
        p.getChildren().addAll(level_1,level_2,level_3,exit,fruits,arcade1);
        
        mainMenu.getStylesheets().add(getClass().getResource("back.css").toExternalForm());

        level_1.setOnAction(e -> {
            try {
                level1.start(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        level_2.setOnAction(e -> {
            try {
                level2.start(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        level_3.setOnAction(e -> {
            try {
                level3.start(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        arcade1.setOnAction(e -> {
            try {
                arcade.start(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        exit.setOnAction(e -> {
            try {
                stage.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        stage.setScene(mainMenu);
        stage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
