import zero.Color;
import zero.GameApp;

public class Player 
{
    private double x;
    private double y;
    private static final double size = 24;

    private static final double moveSpeed = 200;
    private static final double gravity = 900;
    private static final double jumpSpeed = 360;

    private static final double dashSpeed = 500;
    private static final double dashDuration = 0.15;

    private double verticalSpeed = 0;
    private double dashTimeLeft = 0;
    private int jumpsUsed = 0;
    private int facing = 1; 
    private boolean dashAvailable = true;
    private double previousY;

    public Player(double startX, double startY) 
    {
        x = startX;
        y = startY;
        previousY = y;
    }

    public void update(int horizontal, boolean jumpPressed, boolean dashPressed, double seconds, double canvasWidth, double canvasHeight)
    {
        previousY = y;
        if (horizontal < 0)
            {
                facing = -1;
            }
        if (horizontal > 0) 
            {
                facing = 1;
            }
//ebufeiefifijeijifi very important line here shows total jumps
        if (jumpPressed && jumpsUsed < 5) 
        {
            verticalSpeed = -jumpSpeed;
            jumpsUsed++;
        }

        if (dashPressed && dashAvailable) 
        {
            dashTimeLeft = dashDuration;
            dashAvailable = false;
        }

        if (dashTimeLeft > 0) 
        {
            dashTimeLeft = Math.max(0, dashTimeLeft - seconds);
            x += facing * dashSpeed * seconds;
        } else 
        {
            x += horizontal * moveSpeed * seconds;
        }

        verticalSpeed += gravity * seconds;
        y += verticalSpeed * seconds;

        
        x = Math.max(0, Math.min(x, canvasWidth - size));

        
        double floorY = canvasHeight - size;
        if (y >= floorY) 
        {
            y = floorY;
            verticalSpeed = 0;
            jumpsUsed = 0;
            dashAvailable = true;
        }
    }

    public void draw(GameApp app) 
    {
        app.fill(Color.rgb(195, 0, 212));
        app.rect(x, y, size, size);
    }
    public void landOn(Platform platform)
    {
        double previousBottom = previousY + size;
        double currentBottom = y + size;
        boolean overlaps = x + size > platform.getX() && x < platform.getX() + platform.getWidth();

        boolean fallingOnTop = verticalSpeed >= 0 && previousBottom <= platform.getY() && currentBottom >= platform.getY();

        if(overlaps && fallingOnTop)
        {
            y = platform.getY() - size;
            verticalSpeed = 0;
            jumpsUsed = 0;
            dashAvailable = true;
        }
    
    }
}
