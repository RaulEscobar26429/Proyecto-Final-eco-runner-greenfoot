import greenfoot.*;

public class RecycleItem extends Actor
{
    public RecycleItem()
    {
        GreenfootImage img = new GreenfootImage("RecycleItem.png");
        img.scale(55, 55);
        setImage(img);
    }

    public void act()
    {
        turn(2);
    }
}