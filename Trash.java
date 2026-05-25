import greenfoot.*;

public class Trash extends Actor
{
    public Trash()
    {
        GreenfootImage img = new GreenfootImage("Trash.png");
        img.scale(65, 65);
        setImage(img);
    }

    public void act()
    {
        turn(1);
    }
}