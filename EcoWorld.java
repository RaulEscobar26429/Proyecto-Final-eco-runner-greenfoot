import greenfoot.*;

public class EcoWorld extends World
{
    private int score = 0;
    private int lives = 3;
    
    private GreenfootSound soundtrack = new GreenfootSound("EcoRunnerTheme.wav");

    public EcoWorld()
    {    
        super(800, 600, 1);

        GreenfootImage fondo = new GreenfootImage("EcoWorld.png");
        fondo.scale(800, 600);
        setBackground(fondo);

        prepare();

        soundtrack.playLoop();
    }

    public void act()
    {
        showText("Puntos: " + score, 80, 30);
        showText("Vidas: " + lives, 720, 30);

        if (lives <= 0) {
            soundtrack.stop();
            Greenfoot.setWorld(new GameOverWorld(score));
        }
    }

    private void prepare()
    {
        addObject(new Player(), 400, 300);
        addObject(new Enemy(), 600, 300);
        addObject(new Trash(), 300, 300);
        addObject(new RecycleItem(), 200, 300);
    }

    public void addScore(int points)
    {
        score = score + points;
    }

    public void loseLife()
    {
        lives = lives - 1;
    }

    public void spawnRecycleItem()
    {
        int x = Greenfoot.getRandomNumber(760) + 20;
        int y = Greenfoot.getRandomNumber(560) + 20;

        addObject(new RecycleItem(), x, y);
    }

    public void spawnTrash()
    {
        int x = Greenfoot.getRandomNumber(760) + 20;
        int y = Greenfoot.getRandomNumber(560) + 20;

        addObject(new Trash(), x, y);
    }
}