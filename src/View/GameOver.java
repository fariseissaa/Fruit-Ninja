package View;

import Model.Player;
import java.io.File;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class GameOver{
    
    public void start(Stage stage) throws Exception {
        
        String path = "Game-over.wav";
        Media media = new Media(new File(path).toURI().toString());
        MediaPlayer mediaPlayer  = new MediaPlayer(media);
        mediaPlayer.play();
        Player player =Player.getInstance();
        stage.setTitle("Fruit Ninja Master");
        Pane p = new Pane();
                
        Text fruits = new Text("GAME OVER");
        fruits.setLayoutX(110);
        fruits.setLayoutY(120);
        fruits.setFill(Color.RED);
        fruits.setFont(Font.font("Gang Of Three",85));
        fruits.setStyle("-fx-background-color: transparent;");
        fruits.setStroke(Color.BLACK);
        fruits.setStrokeWidth(3);
        
        Text score = new Text("Score\n  "+player.getScore());
        score.setLayoutX(280);
        score.setLayoutY(200);
        score.setFill(Color.RED);
        score.setFont(Font.font("Gang Of Three",30));
        score.setStyle("-fx-background-color: transparent;");
        score.setStroke(Color.BLACK);
        score.setStrokeWidth(2);
        
        Button newgame = new Button("  Try\nAgain");
        newgame.setLayoutX(230);
        newgame.setLayoutY(280);
        newgame.setTextFill(Color.BLUE);
        newgame.setFont(Font.font("Gang Of Three",40));
        newgame.setStyle("-fx-background-color: transparent;");
        
        Button exit = new Button("Exit");
        exit.setLayoutX(520);
        exit.setLayoutY(350);
        exit.setTextFill(Color.BLUE);
        exit.setFont(Font.font("Gang Of Three",40));
        exit.setStyle("-fx-background-color: transparent;");
        
        FruitNinja main = new FruitNinja();
        
        Scene mainMenu = new Scene(p,650, 420);
        p.getChildren().addAll(fruits,score,newgame,exit);
        
        mainMenu.getStylesheets().add(getClass().getResource("back.css").toExternalForm());

        newgame.setOnAction(e -> {
            try {
                main.start(stage);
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
}