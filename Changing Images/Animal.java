import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Animal here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Animal extends Actor
{
    int imageNum;
    int speed = 4;
    /**
     * Act - do whatever the Animal wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public Animal ()
    {
        
    }
    public Animal(int dir, int speed, int weight)
    {
        setRotation(dir);
        int aSpeed = speed;
        imageNum = 0;
    }
    public void act()
    {
        // Add your action code here.
        move(speed);
        if (getX() > 598)
        {
            turn(150);
            changeImg();
        }
        if (getX() < 2)
        {
            turn(150);
            changeImg();
        }
        if (getY() > 398)
        {
            turn(150);
            changeImg();
        }
        if (getX() < 3)
        {
            turn(150);
            changeImg();
        }
    }
    public void changeImg()
    {
        imageNum++;
        if (imageNum == 1)
        {
            setImage( "dolphin.png");    
        }
        if (imageNum == 2)
        {
            setImage( "ant3.png");    
        }
        if (imageNum == 3)
        {
            setImage( "bee.png");    
        }
        if (imageNum == 4)
        {
            setImage( "fish1.png");    
        }
        if (imageNum == 5)
        {
            setImage( "alligator.png");    
            imageNum = 0;
        }
    }
}
