import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class wallHeightXtraLarge here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class wallHeightXtraLarge extends Wall
{
    /**
     * Act - do whatever the wallHeightXtraLarge wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public wallHeightXtraLarge()
    {
        getImage().scale(getImage().getWidth() / 2, getImage().getHeight() * 18);
    }
    public void act()
    {
        // Add your action code here.
    }
}
