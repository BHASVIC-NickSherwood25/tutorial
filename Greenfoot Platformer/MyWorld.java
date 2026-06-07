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
        super(2000, 800, 1); 
        prepare();
    }

    public void act()
    {
        if(Greenfoot.getRandomNumber(100) <= 2)
        {
            addObject(new Coin(), getWidth()-1, Greenfoot.getRandomNumber(250) + 500);
        }
    }

    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        Ground ground = new Ground();
        addObject(ground,153,723);
        ground.setLocation(113,765);
        ground.setLocation(97,749);
        Ground ground2 = new Ground();
        addObject(ground2,358,647);
        Ground ground3 = new Ground();
        addObject(ground3,735,520);
        Ground ground4 = new Ground();
        addObject(ground4,426,382);
        ground3.setLocation(656,577);
        ground4.setLocation(387,437);

        Cloud cloud = new Cloud();
        addObject(cloud,157,156);
        Cloud cloud2 = new Cloud();
        addObject(cloud2,372,226);
        Cloud cloud3 = new Cloud();
        addObject(cloud3,546,87);
        Cloud cloud4 = new Cloud();
        addObject(cloud4,676,189);
        Cloud cloud5 = new Cloud();
        addObject(cloud5,788,289);
        Cloud cloud6 = new Cloud();
        addObject(cloud6,920,187);
        Cloud cloud7 = new Cloud();
        addObject(cloud7,804,90);
        Cloud cloud8 = new Cloud();
        addObject(cloud8,291,84);
        Cloud cloud9 = new Cloud();
        addObject(cloud9,166,335);
        Cloud cloud10 = new Cloud();
        addObject(cloud10,68,60);
        cloud9.setLocation(128,272);
        cloud5.setLocation(807,235);
        cloud4.setLocation(629,228);
        Tree tree = new Tree();
        addObject(tree,961,457);
        Tree tree2 = new Tree();
        addObject(tree2,759,505);
        Tree tree3 = new Tree();
        addObject(tree3,590,496);
        Tree tree4 = new Tree();
        addObject(tree4,437,542);
        Tree tree5 = new Tree();
        addObject(tree5,281,503);
        Tree tree6 = new Tree();
        addObject(tree6,177,456);
        Tree tree7 = new Tree();
        addObject(tree7,82,452);
        Tree tree8 = new Tree();
        addObject(tree8,119,543);
        Ground ground5 = new Ground();
        addObject(ground5,751,415);
        Ground ground6 = new Ground();
        addObject(ground6,852,669);
        Ground ground7 = new Ground();
        addObject(ground7,667,730);
        Cloud cloud11 = new Cloud();
        addObject(cloud11,1055,121);
        Cloud cloud12 = new Cloud();
        addObject(cloud12,1113,196);
        Cloud cloud13 = new Cloud();
        addObject(cloud13,1230,313);
        Cloud cloud14 = new Cloud();
        addObject(cloud14,1268,146);
        Cloud cloud15 = new Cloud();
        addObject(cloud15,1411,122);
        Cloud cloud16 = new Cloud();
        addObject(cloud16,1300,67);
        Cloud cloud17 = new Cloud();
        addObject(cloud17,1437,239);
        Cloud cloud18 = new Cloud();
        addObject(cloud18,1548,87);
        Cloud cloud19 = new Cloud();
        addObject(cloud19,1647,107);
        Cloud cloud20 = new Cloud();
        addObject(cloud20,1711,298);
        Cloud cloud21 = new Cloud();
        addObject(cloud21,1792,341);
        Cloud cloud22 = new Cloud();
        addObject(cloud22,1800,191);
        Cloud cloud23 = new Cloud();
        addObject(cloud23,1541,288);
        Cloud cloud24 = new Cloud();
        addObject(cloud24,1661,202);
        Cloud cloud25 = new Cloud();
        addObject(cloud25,1878,85);
        Cloud cloud26 = new Cloud();
        addObject(cloud26,1948,249);
        Tree tree9 = new Tree();
        addObject(tree9,1132,527);
        Tree tree10 = new Tree();
        addObject(tree10,1297,419);
        Tree tree11 = new Tree();
        addObject(tree11,1387,509);
        Tree tree12 = new Tree();
        addObject(tree12,1431,603);
        Tree tree13 = new Tree();
        addObject(tree13,1220,597);
        Tree tree14 = new Tree();
        addObject(tree14,1390,669);
        Tree tree15 = new Tree();
        addObject(tree15,1629,632);
        Tree tree16 = new Tree();
        addObject(tree16,1562,488);
        Tree tree17 = new Tree();
        addObject(tree17,1724,474);
        Tree tree18 = new Tree();
        addObject(tree18,1764,599);
        Tree tree19 = new Tree();
        addObject(tree19,1687,549);
        Tree tree20 = new Tree();
        addObject(tree20,1912,431);
        Tree tree21 = new Tree();
        addObject(tree21,1970,620);
        Tree tree22 = new Tree();
        addObject(tree22,1865,472);
        Tree tree23 = new Tree();
        addObject(tree23,1862,546);
        Ground ground8 = new Ground();
        addObject(ground8,1113,754);
        Ground ground9 = new Ground();
        addObject(ground9,1096,601);
        Ground ground10 = new Ground();
        addObject(ground10,1315,539);
        Ground ground11 = new Ground();
        addObject(ground11,1578,696);
        Ground ground12 = new Ground();
        addObject(ground12,1808,656);
        Ground ground13 = new Ground();
        addObject(ground13,1940,508);
        ground12.setLocation(1762,625);

        Player player = new Player();
        addObject(player,87,699);

        removeObject(ground4);
        removeObject(ground3);
        removeObject(ground10);
        removeObject(ground13);
    }
}
