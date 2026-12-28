package Model;

import interfaces.GameObject;
import java.util.Random;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Sprite implements GameObject{
    private Image image;
    private double Xlocation;
    private double Ylocation;
    private double width;
    private double height;
    private String ObjectType;
    private double InitialVelocity;
    private double direction;
    private boolean sliced;
    Random r1=new Random();
    Random r2=new Random();
    
    
    public Sprite() {
        this.Xlocation = 0;
        this.Ylocation = 0;
        this.InitialVelocity = 10;
        this.direction = (Math.random()-Math.random())*6;
        this.image = new Image("fig.png");
        this.height = image.getHeight();
        this.width = image.getWidth();
    }

    public double getDirection() {
        return direction;
    }
    
    public void render(GraphicsContext gc){
        gc.drawImage(image, Xlocation, Ylocation);
    }
    
    public void setWidth(Image img) {
        this.width = img.getWidth();
    }

    public void setHeight(Image img) {
        this.height = img.getHeight();
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
    
    public void setImage(Image image) {
        this.image = image;
    }
       
    @Override
     public String getObjectType() {
        return ObjectType;
    }

    @Override
    public double getXlocation() {
        return Xlocation;
    }

    @Override
    public double getYlocation() {
        return Ylocation;
    }
    
    @Override
    public double getInitialVelocity() {
        return InitialVelocity;
    }

    @Override
    public Boolean isSliced() {
        return sliced;
    }

    public void setSliced(boolean sliced) {
        this.sliced = sliced;
    }

    @Override
    public Boolean hasMovedOffScreen() {
        if(Ylocation > 601 || Xlocation <1 || Xlocation >1000)
            return true;
        return false;
    }

    public void setXlocation(double Xlocation) {
        this.Xlocation = Xlocation;
    }

    public void setYlocation(double Ylocation) {
        this.Ylocation = Ylocation;
    }

    public void setObjectType(String ObjectType) {
        this.ObjectType = ObjectType;
    }

    public void setInitialVelocity(double InitialVelocity) {
        this.InitialVelocity = InitialVelocity;
    }

}
