import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class mouse here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class mouse extends Actor
{
    /**
     * Act - do whatever the mouse wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    int speed = 3;
    int score = 0;
    public mouse()
    {
        getImage().scale(getImage().getWidth() / 2, getImage().getHeight() /2);
    }
    public void act()
    {
        // Add your action code here.
        moveAround();
        collCheese();
        teleport();
        youWin();
        youLose();
        
    }
    public void moveAround()
    {
        if(Greenfoot.isKeyDown("right"))
        {
            setLocation(getX() + speed, getY());
            if (collisionWall())
            {
                setLocation(getX() - speed, getY());
            }
        }
        if(Greenfoot.isKeyDown("left"))
        {
            setLocation(getX() - speed, getY());
            if (collisionWall())
            {
                setLocation(getX() + speed, getY());
            }
        }
        if(Greenfoot.isKeyDown("up"))
        {
            setLocation(getX(), getY() - speed);
            if (collisionWall())
            {
                setLocation(getX(), getY() + speed);
            }
        }
        if(Greenfoot.isKeyDown("down"))
        {
            setLocation(getX(), getY() + speed);
            if (collisionWall())
            {
                setLocation(getX(), getY() - speed);
            }
        }
    }
    public boolean collisionWall()
    {
        if (isTouching(Wall.class))
        {
            return true;
        }
        else
            return false;
    }
    public void collCheese()
    {
        if (getOneIntersectingObject(cheese.class) != null)
        {
            getWorld().removeObject(getOneIntersectingObject(cheese.class));
            speed ++;
            score++;
        }
    }
    public void teleport()
    {
        if(isTouching(Teleporter.class))
        {
            setLocation(346, 582);
        }
    }
    public boolean hitEnemy()
    {
        if(isTouching(Enemy.class) || isTouching(enemy2.class)){
            return true;
        }
        else
        {
            return false;
        }
    }
    public void youLose()
    {
        if (hitEnemy()){
            setLocation(346, 582);
        }
    }
    public void youWin()
    {
        if (isTouching(YouWin.class) && score == 3) 
        {
            Greenfoot.stop();
        }
    }
}
