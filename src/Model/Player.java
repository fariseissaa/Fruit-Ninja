package Model;

public class Player {
    
    private int lives;
    private int score;
    private int high_1;
    private int high_2;
    private int high_3;
    private int high_4;
    private static Player instance;
    
    private Player()
    {
        this.score = 0;
    }
    
    public static Player getInstance()
    {
        if(instance == null)
            instance = new Player();
        return instance;
    }

    public int getLives() {
        return lives;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getHigh_1() {
        return high_1;
    }

    public void setHigh_1(int high_1) {
        this.high_1 = high_1;
    }

    public int getHigh_2() {
        return high_2;
    }

    public void setHigh_2(int high_2) {
        this.high_2 = high_2;
    }

    public int getHigh_3() {
        return high_3;
    }

    public void setHigh_3(int high_3) {
        this.high_3 = high_3;
    }

    public int getHigh_4() {
        return high_4;
    }

    public void setHigh_4(int high_4) {
        this.high_4 = high_4;
    }
    
}
