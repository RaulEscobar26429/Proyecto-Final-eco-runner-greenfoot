import greenfoot.*;

public class GameOverWorld extends World
{
    public GameOverWorld(int finalScore)
    {    
        super(800, 600, 1);

        GreenfootImage fondo = new GreenfootImage("GameOverWorld.png");
        fondo.scale(800, 600);
        setBackground(fondo);

        showText("Puntuación final: " + finalScore, 400, 450);
        showText("Presiona R para reiniciar", 400, 500);
    }

    public void act()
    {
        if (Greenfoot.isKeyDown("r")) {
            Greenfoot.setWorld(new EcoWorld());
        }
    }
}