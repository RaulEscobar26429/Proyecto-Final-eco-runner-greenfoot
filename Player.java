import greenfoot.*;

public class Player extends Actor
{
    private int speed = 4;
    private int cooldown = 0;

    public Player()
    {
        GreenfootImage img = new GreenfootImage("Player.png");
        img.scale(70, 70);
        setImage(img);
    }

    public void act()
    {
        movePlayer();
        collectRecycleItem();
        touchTrash();
        touchEnemy();

        if (cooldown > 0) {
            cooldown--;
        }
    }

    private void movePlayer()
    {
        if (Greenfoot.isKeyDown("up")) {
            setLocation(getX(), getY() - speed);
        }

        if (Greenfoot.isKeyDown("down")) {
            setLocation(getX(), getY() + speed);
        }

        if (Greenfoot.isKeyDown("left")) {
            setLocation(getX() - speed, getY());
        }

        if (Greenfoot.isKeyDown("right")) {
            setLocation(getX() + speed, getY());
        }
    }

    private void collectRecycleItem()
    {
        if (isTouching(RecycleItem.class)) {
            removeTouching(RecycleItem.class);

            EcoWorld world = (EcoWorld) getWorld();
            world.addScore(10);
            world.spawnRecycleItem();
        }
    }

    private void touchTrash()
    {
        if (isTouching(Trash.class) && cooldown == 0) {
            removeTouching(Trash.class);

            EcoWorld world = (EcoWorld) getWorld();
            world.loseLife();
            world.spawnTrash();

            cooldown = 40;
        }
    }

    private void touchEnemy()
    {
        if (isTouching(Enemy.class) && cooldown == 0) {
            EcoWorld world = (EcoWorld) getWorld();
            world.loseLife();

            setLocation(400, 300);
            cooldown = 40;
        }
    }
}