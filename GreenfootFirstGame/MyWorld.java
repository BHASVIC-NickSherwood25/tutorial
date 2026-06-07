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
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(800, 600, 1); 
        prepare();
    }
    
    private void prepare()
    {
        MainPlayer player = new MainPlayer();
        addObject(player,340,255);
        player.setLocation(393,204);
        Enemy bee1 = new Enemy();
        addObject(bee1, 50, 60);
        Enemy bee2 = new Enemy();
        addObject(bee2, 100, 600);
        Enemy bee3 = new Enemy();
        addObject(bee3, 200, 320);
        Enemy enemy4 = new Enemy();
        addObject(enemy4,703,200);
        Enemy enemy5 = new Enemy();
        addObject(enemy5,523,360);
        Enemy enemy6 = new Enemy();
        addObject(enemy6,708,362);
        Enemy enemy7 = new Enemy();
        addObject(enemy7,715,539);
        Enemy enemy8 = new Enemy();
        addObject(enemy8,518,530);
        Enemy enemy9 = new Enemy();
        addObject(enemy9,214,526);
        Enemy enemy10 = new Enemy();
        addObject(enemy10,401,84);
        Enemy enemy11 = new Enemy();
        addObject(enemy11,359,412);
        Enemy enemy12 = new Enemy();
        addObject(enemy12,59,419);
        Enemy enemy13 = new Enemy();
        addObject(enemy13,52,179);
        Enemy enemy14 = new Enemy();
        addObject(enemy14,628,73);
        removeObject(enemy11);
        removeObject(enemy5);
        removeObject(enemy8);
    }
}
