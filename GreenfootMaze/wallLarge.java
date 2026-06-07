import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class wallLarge here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class wallLarge extends Wall
{
    /**
     * Act - do whatever the wallLarge wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public wallLarge()
    {
        getImage().scale(getImage().getWidth() * 9, getImage().getHeight());
    }
    public void act()
    {
        // Add your action code here.
    }
}
