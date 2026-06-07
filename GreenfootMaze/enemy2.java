import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Enemy2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class enemy2 extends Actor
{
    int speed = 2;
    /**
     * Act - do whatever the Enemy2 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public enemy2()
    {
        getImage().scale(getImage().getWidth() / 3, getImage().getHeight() /2);
    }
    public void act()
    {
        // Add your action code here.
        moveAround();
    }
    public void moveAround()
    {
        setLocation(getX(), getY() + speed);
        if(isTouching(Wall.class)){
            speed = -speed;
        }
    }
}
