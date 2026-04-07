import java.util.Iterator;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.Image;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.io.File;
import javax.swing.JButton;
import java.awt.Color;
import java.util.Random;

public class Coin extends Sprite
{
	static Image[] coins = null;
	static Random rand  = new Random();//This way, it actually is random
	double horiz_velocity;
	double vert_vel;
	
	//Coin constructor
	public Coin(int xx, int yy, Model m) 
	{
		super(m);
		x = xx;
		y = yy;
		horiz_velocity = rand.nextDouble() * 16 - 8; 
	    vert_vel = 5;
		frames_on_mario_since_standing_on_ground = 0;
		
		if(coins == null)//Lazy loading to do something only once. In this case, loading the images only once
		{
			coins = new Image[1];//Where the array is allocated
			try
			{
				//The arrays have to be indexed from 0 but the images are what you named them
				coins[0] = ImageIO.read(new File("coin.png"));
			
			}
			catch(Exception e)
			{
				e.printStackTrace(System.err);
				System.exit(1);
			}
		}
		
	}
	
	Coin(Json ob, Model m)//The unmarshall method
	{
		super(m);
		x = (int)ob.getLong("x");
		y = (int)ob.getLong("y");
		
		if(coins == null)//Lazy loading to do something only once. In this case, loading the images only once
		{
			coins = new Image[1];//Where the array is allocated
			try
			{
				//The arrays have to be indexed from 0 but the images are what you named them
				coins[0] = ImageIO.read(new File("coin.png"));
				
			}
			catch(Exception e)
			{
				e.printStackTrace(System.err);
				System.exit(1);
			}
		}
	}


	@Override
	boolean isCoin()
	{
		return true;
	}

	@Override
	Json marshall() 
	{
		Json ob = Json.newObject();//New Json object
		ob.add("type", "Coin");
		ob.add("x", x);
		ob.add("y", y);
		return ob;//return statement
	}

	@Override
	void draw(Graphics g)
	{
		g.drawImage(coins[0], x - model.scrollPos, y, null);

	}

	@Override
	//To kill things from the screen that do not need to live, like coins
	boolean update() 
	{
		x += horiz_velocity;
		y += vert_vel;
		
		if(y > 700)
		{
			return false;
		}
		else
		{
			return true;
		}
		
	}

}
