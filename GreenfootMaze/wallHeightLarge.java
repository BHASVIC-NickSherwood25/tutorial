import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class wallHeightLarge here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class wallHeightLarge extends Wall
{
    /**
     * Act - do whatever the wallHeightLarge wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public wallHeightLarge()
    {
        getImage().scale(getImage().getWidth() / 2, getImage().getHeight() * 9);
    }
    public void act()
    {
        // Add your action code here.
    }
}
