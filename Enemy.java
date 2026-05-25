import greenfoot.*;

public class Enemy extends Actor
{
    private int speed = 2;

    public Enemy()
    {
        GreenfootImage img = new GreenfootImage("Enemy.png");
        img.scale(80, 80);
        setImage(img);

        turn(Greenfoot.getRandomNumber(360));
    }

    public void act()
    {
        move(speed);

        if (isAtEdge()) {
            turn(180);
        }

        if (Greenfoot.getRandomNumber(100) < 3) {
            turn(Greenfoot.getRandomNumber(90) - 45);
        }
    }
}