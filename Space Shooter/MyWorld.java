import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{
    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    HealthBar healthbar = new HealthBar();
    Counter counter = new Counter();
    boolean bossLevel = false;
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 600, 1); 
        prepare();
    }

    public Counter getCounter()
    {
        return counter;
    }

    public HealthBar getHealthBar()
    {
        return healthbar;
    }

    public void act()
    {   
        addRobot();    
        addEnemy1();
        Boss();
    }

    public void Boss()
    {
        if (counter.score == 25 || counter.score == 26)
        {   
            if (bossLevel == false)
            {
                addObject(new Boss(), 300, 0);
                bossLevel = true;
            }
        }
    }

    public void addRobot()
    {
        if(Greenfoot.getRandomNumber(60) < 1)
        {
            addObject(new Robot(), Greenfoot.getRandomNumber(600), 0);
        }
    }

    public void addEnemy1()
    {
        if(Greenfoot.getRandomNumber(200) < 1)
        {
            addObject(new Enemy1(), Greenfoot.getRandomNumber(600), 0);
        }
    }

    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        addObject(counter, 75, 50);
        addObject(healthbar, 200, 50);

        Player player = new Player();
        addObject(player,302,532);
    }
}
