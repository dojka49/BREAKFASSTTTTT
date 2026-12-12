import zero.Color;
import zero.GameApp;

public class Platform 
{
    private double x;
    private double y;
    private double height;
    private double width;

    public Platform(double x, double y, double height, double width)
    {
        this.x = x;
        this.y = y;
        this.height = height;
        this.width = width;
    }

    public double getX()
    {
        return x;
    }
    public double getY()
    {
        return y;
    }
    public double getHeight()
    {
        return height;
    }
    public double getWidth()
    {
        return width;
    }

    public void draw(GameApp app)
    {
        app.fill(Color.rgb(24, 62, 255));
        app.rect(x, y, width, height);
    }

}
