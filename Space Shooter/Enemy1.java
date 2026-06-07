import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Enemy1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Enemy1 extends Enemy
{
    /**
     * Act - do whatever the Enemy1 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    int timesHit = 2;
    public void act()
    {
        moveEnemy();
        hitProjectile();
    }
    public void hitProjectile()
    {
        Actor proj = getOneIntersectingObject(Projectile.class);
        if(proj != null)
        {
            getWorld().removeObject(proj);
            
            World world = getWorld();
            MyWorld myWorld = (MyWorld)world;
            Counter counter = myWorld.getCounter();
            counter.addScore();
            
            timesHit--;
        }
        if (timesHit == 0)
        {
             getWorld().removeObject(this);
        }
        else if (getY() == 599)
        {
            World world = getWorld();
            MyWorld myWorld = (MyWorld)world;
            HealthBar healthbar = myWorld.getHealthBar();
            healthbar.loseHealth();
            healthbar.loseHealth();
            getWorld().removeObject(this);
        }
    }
}
