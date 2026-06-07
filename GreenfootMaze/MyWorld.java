import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{
    int time = 0;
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
    public void act()
    {
        time++;
        if (time % 360 == 0){
            addObject(new Enemy(), Greenfoot.getRandomNumber(799), Greenfoot.getRandomNumber(599));
        }
    }
    
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        wallSmall wallSmall = new wallSmall();
        addObject(wallSmall,651,399);
        wallSmall wallSmall2 = new wallSmall();
        addObject(wallSmall2,745,353);
        wallSmall wallSmall3 = new wallSmall();
        addObject(wallSmall3,747,52);
        wallSmall wallSmall4 = new wallSmall();
        addObject(wallSmall4,646,104);
        wallSmall wallSmall5 = new wallSmall();
        addObject(wallSmall5,648,201);
        wallSmall wallSmall6 = new wallSmall();
        addObject(wallSmall6,252,6);
        wallSmall wallSmall7 = new wallSmall();
        addObject(wallSmall7,357,52);
        wallSmall wallSmall8 = new wallSmall();
        addObject(wallSmall8,453,202);
        wallSmall wallSmall9 = new wallSmall();
        addObject(wallSmall9,151,250);
        wallSmall wallSmall10 = new wallSmall();
        addObject(wallSmall10,48,298);
        wallSmall wallSmall11 = new wallSmall();
        addObject(wallSmall11,156,396);
        wallSmall wallSmall12 = new wallSmall();
        addObject(wallSmall12,150,448);
        wallSmall wallSmall13 = new wallSmall();
        addObject(wallSmall13,149,547);
        wallSmall wallSmall14 = new wallSmall();
        addObject(wallSmall14,351,548);
        wallMedium wallMedium = new wallMedium();
        addObject(wallMedium,608,153);
        wallMedium wallMedium2 = new wallMedium();
        addObject(wallMedium2,403,102);
        wallMedium wallMedium3 = new wallMedium();
        addObject(wallMedium3,207,101);
        wallMedium wallMedium4 = new wallMedium();
        addObject(wallMedium4,101,6);
        wallMedium wallMedium5 = new wallMedium();
        addObject(wallMedium5,297,301);
        wallMedium wallMedium6 = new wallMedium();
        addObject(wallMedium6,399,403);
        wallMedium wallMedium7 = new wallMedium();
        addObject(wallMedium7,503,351);
        wallMedium wallMedium8 = new wallMedium();
        addObject(wallMedium8,605,549);
        wallMedium wallMedium9 = new wallMedium();
        addObject(wallMedium9,103,502);
        wallMedium wallMedium10 = new wallMedium();
        addObject(wallMedium10,600,298);
        wallHeightLarge wallHeightLarge = new wallHeightLarge();
        addObject(wallHeightLarge,599,400);
        removeObject(wallHeightLarge);
        wallHeightLarge wallHeightLarge1 = new wallHeightLarge();
        addObject(wallHeightLarge,597,365);
        wallHeightLarge wallHeightLarge2 = new wallHeightLarge();
        addObject(wallHeightLarge2,599,437);
        wallHeightLarge wallHeightLarge3 = new wallHeightLarge();
        addObject(wallHeightLarge3,499,472);
        wallHeightLarge wallHeightLarge4 = new wallHeightLarge();
        addObject(wallHeightLarge4,294,425);
        wallHeightLarge wallHeightLarge5 = new wallHeightLarge();
        addObject(wallHeightLarge5,398,532);
        wallHeightLarge wallHeightLarge6 = new wallHeightLarge();
        addObject(wallHeightLarge6,695,495);
        removeObject(wallHeightLarge6);
        wallHeightMedium wallHeightMedium = new wallHeightMedium();
        addObject(wallHeightMedium,698,493);
        wallHeightSmall wallHeightSmall = new wallHeightSmall();
        addObject(wallHeightSmall,103,323);
        wallHeightSmall wallHeightSmall2 = new wallHeightSmall();
        addObject(wallHeightSmall2,299,228);
        wallHeightSmall wallHeightSmall3 = new wallHeightSmall();
        addObject(wallHeightSmall3,190,223);
        wallHeightSmall wallHeightSmall4 = new wallHeightSmall();
        addObject(wallHeightSmall4,497,224);
        wallHeightSmall wallHeightSmall5 = new wallHeightSmall();
        addObject(wallHeightSmall5,402,176);
        wallHeightSmall wallHeightSmall6 = new wallHeightSmall();
        addObject(wallHeightSmall6,305,77);
        wallHeightSmall wallHeightSmall7 = new wallHeightSmall();
        addObject(wallHeightSmall7,199,32);
        wallHeightSmall wallHeightSmall8 = new wallHeightSmall();
        addObject(wallHeightSmall8,99,84);
        wallHeightSmall wallHeightSmall9 = new wallHeightSmall();
        addObject(wallHeightSmall9,696,175);
        wallHeightSmall wallHeightSmall10 = new wallHeightSmall();
        addObject(wallHeightSmall10,396,322);
        wallHeightSmall wallHeightSmall11 = new wallHeightSmall();
        addObject(wallHeightSmall11,202,524);
        wallHeightSmall wallHeightSmall12 = new wallHeightSmall();
        addObject(wallHeightSmall12,104,424);
        wallHeightXtraLarge wallHeightXtraLarge = new wallHeightXtraLarge();
        addObject(wallHeightXtraLarge,204,303);
        removeObject(wallHeightXtraLarge);
        wallHeightLarge wallHeightLarge10 = new wallHeightLarge();
        addObject(wallHeightLarge6,204,300);
        wallHeightLarge6.setLocation(203,359);
        wallHeightLarge6.setLocation(200,322);
        wallHeightLarge wallHeightLarge7 = new wallHeightLarge();
        addObject(wallHeightLarge7,498,102);
        removeObject(wallHeightLarge7);
        wallHeightMedium wallHeightMedium2 = new wallHeightMedium();
        addObject(wallHeightMedium2,502,102);
        wallHeightMedium wallHeightMedium3 = new wallHeightMedium();
        addObject(wallHeightMedium3,601,51);
        wallHeightSmall wallHeightSmall13 = new wallHeightSmall();
        addObject(wallHeightSmall13,400,21);
        wallSmall wallSmall15 = new wallSmall();
        addObject(wallSmall15,249,496);
        wallLarge wallLarge = new wallLarge();
        addObject(wallLarge,553,592);
        wallLarge.setLocation(520,596);
        wallLarge wallLarge2 = new wallLarge();
        addObject(wallLarge2,723,596);
        wallLarge wallLarge3 = new wallLarge();
        addObject(wallLarge3,201,595);
        wallLarge wallLarge4 = new wallLarge();
        addObject(wallLarge4,19,593);
        wallLarge3.setLocation(258,592);
        wallLarge3.setLocation(221,604);
        wallLarge3.setLocation(187,598);
        wallLarge3.setLocation(242,593);
        wallLarge3.setLocation(166,594);
        wallLarge wallLarge5 = new wallLarge();
        addObject(wallLarge5,251,150);
        wallHeightMedium wallHeightMedium4 = new wallHeightMedium();
        addObject(wallHeightMedium4,105,201);
        wallHeightXtraLarge wallHeightXtraLarge1 = new wallHeightXtraLarge();
        addObject(wallHeightXtraLarge,791,181);
        wallHeightXtraLarge wallHeightXtraLarge2 = new wallHeightXtraLarge();
        addObject(wallHeightXtraLarge2,793,406);
        wallHeightXtraLarge wallHeightXtraLarge3 = new wallHeightXtraLarge();
        addObject(wallHeightXtraLarge3,794,562);
        wallHeightXtraLarge wallHeightXtraLarge4 = new wallHeightXtraLarge();
        addObject(wallHeightXtraLarge4,795,13);
        wallHeightXtraLarge wallHeightXtraLarge5 = new wallHeightXtraLarge();
        addObject(wallHeightXtraLarge5,9,86);
        wallHeightXtraLarge wallHeightXtraLarge6 = new wallHeightXtraLarge();
        addObject(wallHeightXtraLarge6,5,306);
        wallHeightXtraLarge wallHeightXtraLarge7 = new wallHeightXtraLarge();
        addObject(wallHeightXtraLarge7,7,520);
        wallLarge wallLarge6 = new wallLarge();
        addObject(wallLarge6,600,5);
        wallSmall wallSmall16 = new wallSmall();
        addObject(wallSmall16,764,2);
        wallSmall wallSmall17 = new wallSmall();
        addObject(wallSmall17,433,5);
        wallLarge wallLarge7 = new wallLarge();
        addObject(wallLarge7,437,250);
        wallLarge wallLarge8 = new wallLarge();
        addObject(wallLarge8,689,252);
        mouse mouse = new mouse();
        addObject(mouse,65,560);
        mouse.setLocation(55,570);
        mouse.setLocation(346,582);
        cheese cheese = new cheese();
        addObject(cheese,58,471);
        cheese cheese2 = new cheese();
        addObject(cheese2,650,45);
        cheese cheese3 = new cheese();
        addObject(cheese3,344,22);
        cheese cheese4 = new cheese();
        addObject(cheese4,150,217);
        Teleporter teleporter = new Teleporter();
        addObject(teleporter,351,186);
        Teleporter teleporter2 = new Teleporter();
        addObject(teleporter2,636,350);

        Enemy enemy = new Enemy();
        addObject(enemy,Greenfoot.getRandomNumber(799),Greenfoot.getRandomNumber(599));
        enemy2 enemy2 = new enemy2();
        addObject(enemy2,59,41);
        enemy2.setLocation(62,43);
        enemy2.setLocation(57,43);
        cheese3.setLocation(271,39);
        cheese3.setLocation(242,36);
        YouWin youWin = new YouWin();
        addObject(youWin,344,8);
    }
}
