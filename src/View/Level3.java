package View;

import Model.Player;
import Controller.GameController;
import Model.Sprite;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
 
import javafx.animation.AnimationTimer;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Level3{
   
    AnimationTimer timer;
    List drop = new ArrayList();
    double mouseX;
    double mouseY;
    int gameTime;
    Sprite obj;
    GameController controller;
    GameOver main = new GameOver();
    Text time;
    Text Lives;
    Text scoreL;
    Text highscore;
    Text label;
    Timeline timeline;
    Player player;
    Image img = new Image("background.png");
    
    public void start(Stage stage) throws Exception {
        
        String path = "Game-start.wav";
        Media media = new Media(new File(path).toURI().toString());
        MediaPlayer mediaPlayer  = new MediaPlayer(media);
        mediaPlayer.play();
        player = Player.getInstance();
        controller = new GameController();
        mouseX = 0;
        mouseY = 0;
        gameTime = 0;
        player.setLives(3);
        player.setScore(0);
        Pane root1 = new Pane();
        Scene playStory3 = new Scene(root1, 1000, 600);
        
        time = new Text("Time: " + gameTime);
        time.setLayoutX(850);
        time.setLayoutY(30);
        time.setFont(Font.font("Gang Of Three",36));
        time.setFill(Color.GREEN);
        time.setStroke(Color.BLACK);
        time.setStrokeWidth(2);
        Lives = new Text("Lives Left: " + player.getLives());
        Lives.setLayoutX(750);
        Lives.setLayoutY(60);
        Lives.setFont(Font.font("Gang Of Three",36));
        Lives.setFill(Color.LIGHTGREEN);
        Lives.setStroke(Color.BLACK);
        Lives.setStrokeWidth(2);
        highscore = new Text("HighScore " + player.getHigh_3());
        highscore.setLayoutX(400);
        highscore.setLayoutY(30);
        highscore.setFont(Font.font("Gang Of Three",36));
        highscore.setFill(Color.GREEN);
        highscore.setStroke(Color.BLACK);
        highscore.setStrokeWidth(2);
        scoreL = new Text("Your Score: " + player.getScore());
        scoreL.setLayoutX(0);
        scoreL.setLayoutY(30);
        scoreL.setFont(Font.font("Gang Of Three",36));
        scoreL.setFill(Color.web("#FFFFFF"));
        scoreL.setStroke(Color.BLACK);
        scoreL.setStrokeWidth(2);
        label = new Text("NEW HIGH SCORE");
        label.setLayoutX(380);
        label.setLayoutY(60);
        label.setFont(Font.font("Gang Of Three",36));
        label.setFill(Color.web("#FF2D00"));
        label.setStroke(Color.BLACK);
        label.setStrokeWidth(2);
        label.setVisible(false);
        
        Canvas canvas = new Canvas(1000, 600);

        root1.getChildren().addAll(canvas,time,Lives,highscore,scoreL,label);

        playStory3.setOnMouseMoved(e -> {
            mouseX = e.getX();
            mouseY = e.getY();
        });
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.drawImage(img, 0, 0);
        timeline = new Timeline(new KeyFrame(Duration.millis(1000), event -> {
                
                gameTime +=1;
                obj = controller.createGameObject(1);
                drop.add(obj);
                obj = controller.createGameObject(1);
                drop.add(obj);
                if(gameTime%2==0)
                {
                    obj = controller.createGameObject(1);
                    drop.add(obj);
                }
                if(gameTime%3==0)
                {
                    obj = controller.createGameObject(1);
                    drop.add(obj);
                }
                time.setText("Time: " + gameTime);
                
            }));
        timeline.setCycleCount(1000);
        timeline.play();
        
        timer = new AnimationTimer() {
 
            @Override
            public void handle(long arg0) {
                GameUpdate(gc,stage);
                
            }
        };
        
        timer.start();
        
        stage.setScene(playStory3);
        stage.setTitle("Fruit Ninja Master - Hard");
        stage.show();
        
       }
    
        public void GameUpdate(GraphicsContext gc,Stage stage)
        {
            for(int i = 0; i < drop.size(); i++) {
                if(player.getLives() < 1)
                {
                    timer.stop();
                    timeline.stop();
                    try {
                        main.start(stage);
                    } catch (Exception ex) {
                    }
                }
                Lives.setText("Lives Left: " + player.getLives());
                scoreL.setText("Your Score: " + player.getScore());
                highscore.setText("HighScore " + player.getHigh_3());
                controller.sliceObjects(mouseX, mouseY, (Sprite)drop.get(i));
                controller.updateObjectsLocations(((Sprite)drop.get(i)));
                gc.clearRect(0, 0, 1000, 600);
                gc.drawImage(img, 0, 0);
                for(int k = 0; k < drop.size(); k++)
                {
                    ((Sprite)drop.get(k)).render(gc);
                }
                ((Sprite)drop.get(i)).render(gc);
                if(player.getHigh_3()<player.getScore())
                {
                    player.setHigh_3(player.getScore());
                    label.setVisible(true);
                }
                if(((Sprite)drop.get(i)).isSliced() && ((Sprite)drop.get(i)).hasMovedOffScreen())
                {
                    drop.remove(i);
                }
                else if(!((Sprite)drop.get(i)).isSliced() 
                        && ((Sprite)drop.get(i)).getObjectType() !="Death Bomb"
                        && ((Sprite)drop.get(i)).getObjectType() !="Bomb"
                        && ((Sprite)drop.get(i)).hasMovedOffScreen())
                {
                    player.setLives(player.getLives()-1);
                    drop.remove(i);
                }
            }
        }
}