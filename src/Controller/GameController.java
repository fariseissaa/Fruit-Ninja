/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Factory.Factory;
import Model.Player;
import Model.Sprite;
import interfaces.GameActions;
import java.io.File;
import javafx.scene.image.Image;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
public class GameController implements GameActions{

    private final String path = "swipe.wav";
    private final Media media = new Media(new File(path).toURI().toString());
    public final MediaPlayer mediaPlayer  = new MediaPlayer(media);
    private final String path2 = "extra-life.wav";
    private final Media media2 = new Media(new File(path2).toURI().toString());
    public final MediaPlayer mediaPlayer2  = new MediaPlayer(media2);
    private final String path3 = "Bomb.wav";
    private final Media media3 = new Media(new File(path3).toURI().toString());
    public final MediaPlayer mediaPlayer3  = new MediaPlayer(media3);
    
    Player player = Player.getInstance();
    Factory factory = new Factory();
    
    @Override
    public Sprite createGameObject(int behaviour) {
        return factory.createGameObject(behaviour);
    }
    
    @Override
    public void updateObjectsLocations(Sprite obj) {
            obj.setYlocation(obj.getYlocation() - obj.getInitialVelocity());
            obj.setInitialVelocity(obj.getInitialVelocity() - 0.1);
            obj.setXlocation(obj.getXlocation() + obj.getDirection());
            }
    @Override
    public void sliceObjects(double x, double y, Sprite obj) {
        
        
        if(x>obj.getXlocation() && x < (obj.getXlocation() + obj.getWidth()) && 
                y > obj.getYlocation() && y < (obj.getYlocation() + obj.getHeight()))
        {
            if(!obj.isSliced())
            {
                mediaPlayer.stop();
                mediaPlayer.play();
                switch (obj.getObjectType()) {
                    case "Avocado":
                        obj.setImage(new Image("avocado sliced.png"));
                        player.setScore(player.getScore() + 10);
                        break;
                    case "Fig":
                        obj.setImage(new Image("fig sliced.png"));
                        player.setScore(player.getScore() + 5);
                        break;
                    case "Melon":
                        obj.setImage(new Image("melon sliced.png"));
                        player.setScore(player.getScore() + 25);
                        break;
                    case "Orange":
                        obj.setImage(new Image("orange sliced.png"));
                        player.setScore(player.getScore() + 20);
                        break;
                    case "Pear":
                        obj.setImage(new Image("pear sliced.png"));
                        player.setScore(player.getScore() + 15);
                        break;
                    case "Pommegrenate":
                        obj.setImage(new Image("pommegrenate sliced.png"));
                        player.setScore(player.getScore() + 100);
                        break;
                    case "Watermelon":
                        mediaPlayer2.stop();
                        mediaPlayer2.play();
                        obj.setImage(new Image("watermelon sliced.png"));
                        player.setScore(player.getScore() + 150);
                        player.setLives(player.getLives()+1);
                        break;
                    case "Bomb":
                        mediaPlayer3.stop();
                        mediaPlayer3.play();
                        obj.setImage(null);
                        player.setLives(player.getLives()-1);
                        break;
                    case "Death Bomb":
                        obj.setImage(null);
                        player.setLives(0);
                        break;
                }
            }
            obj.setSliced(true);
        }
    }
}
