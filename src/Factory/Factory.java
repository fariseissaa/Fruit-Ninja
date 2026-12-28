package Factory;

import Model.Sprite;
import java.util.Random;
import javafx.scene.image.Image;

public class Factory {
    
    public Sprite createGameObject(int behviour) {
        Sprite obj = new Sprite();
        obj.setYlocation(600);
        Random rand = new Random();
        double f = (rand.nextInt(700)+150);
        if(behviour==1)
        {
            int x = rand.nextInt(7);
            int y = rand.nextInt(2);
            if(x == 0)
            {
                obj.setObjectType("Avocado");
                obj.setXlocation(f);
                obj.setImage(new Image("avocado.png"));
            }
            else if(x == 1)
            {
                obj.setObjectType("Orange");
                obj.setXlocation(f);
                obj.setImage(new Image("orange.png"));
            }
            else if(x == 2)
            {
                obj.setObjectType("Melon");
                obj.setXlocation(f);
                obj.setImage(new Image("melon.png"));
            }
            else if(x == 3)
            {
                obj.setObjectType("Pear");
                obj.setXlocation(f);
                obj.setImage(new Image("pear.png"));
            }
            else if(x == 4)
            {
                obj.setObjectType("Watermelon");
                obj.setXlocation(f);
                obj.setImage(new Image("watermelon.png"));
            }
            else if(x == 5)
            {
                obj.setObjectType("Pommegrenate");
                obj.setXlocation(f);
                obj.setImage(new Image("pommegrenate.png"));
            }
            else if(x == 6 && y == 0)
            {
                obj.setObjectType("Bomb");
                obj.setXlocation(f);
                obj.setImage(new Image("bomb.png"));
            }
            else if(x == 6 && y == 1)
            {
                obj.setObjectType("Death Bomb");
                obj.setXlocation(f);
                obj.setImage(new Image("death bomb.png"));
            }
        }
        else
        {
            int x = rand.nextInt(6);
            if(x == 0)
            {
                obj.setObjectType("Avocado");
                obj.setXlocation(f);
                obj.setImage(new Image("avocado.png"));
            }
            else if(x == 1)
            {
                obj.setObjectType("Orange");
                obj.setXlocation(f);
                obj.setImage(new Image("orange.png"));
            }
            else if(x == 2)
            {
                obj.setObjectType("Melon");
                obj.setXlocation(f);
                obj.setImage(new Image("melon.png"));
            }
            else if(x == 3)
            {
                obj.setObjectType("Pear");
                obj.setXlocation(f);
                obj.setImage(new Image("pear.png"));
            }
            else if(x == 4)
            {
                obj.setObjectType("Watermelon");
                obj.setXlocation(f);
                obj.setImage(new Image("watermelon.png"));
            }
            else if(x == 5)
            {
                obj.setObjectType("Pommegrenate");
                obj.setXlocation(f);
                obj.setImage(new Image("pommegrenate.png"));
            }
        }
        return obj;
    }
}
