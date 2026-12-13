import zero.Color;
import zero.GameApp;
import zero.Key;

public class Main extends GameApp 
{
    private Player player;
    private Platform[] platforms;

    @Override
    public void settings() 
    {
        size(640, 400);
    }

    @Override
    public void setup() 
    {
        player = new Player(width() / 2 - 12, height() / 2 - 12);
        platforms = new Platform[] 
        {
            new Platform(70, 300, 20, 200)
        };
        showGame();
    }

    @Override
    public void update(double seconds) 
    {
        int horizontal = 0;

        if (keyDown(Key.LEFT)) horizontal--;
        if (keyDown(Key.RIGHT)) horizontal++;

        boolean jumpPressed = keyPressed(Key.UP);
        boolean dashPressed = keyPressed(Key.D);

        player.update(horizontal, jumpPressed, dashPressed, seconds, width(), height());
        for (Platform platform : platforms) 
        {
            player.landOn(platform);
        }
    }

    @Override
    public void draw() 
    {
        background(Color.rgb(255, 255, 255));
        for (Platform platform : platforms) 
        {
            platform.draw(this);
        }
        player.draw(this);
    }
}








/*Theme: Somewhere, its breakfast
-> could be a game that has to do with making breakfast
-> resturant building/management game

Platformer based around returning home before breakfast somewhere its breakfast
3 - 5 levels depending on time constraints

chasing after breakfast can represent chasing after something that someone else already has, because its always breakfast somewhere on earth
platformer where the player is chasing after breakfast, and it ends with the player sitting at a table and another character chasing for breakfast
3-5 levels side scroller kind of
maybe make a puzzle game set inside breakfast






*/
