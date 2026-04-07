import java.util.Iterator;
import java.util.Random;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.Image;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.io.File;
import javax.swing.JButton;
import java.awt.Color;

public class CoinBlock extends Sprite
{
	static Image[] coin_blocks = null;
	int coins_remaining;
	
	//CoinBlock constructor
	public CoinBlock(int xx, int yy, int hh, int ww, Model m)//Will need 4 parameters for Brick, and rename them differently than member variables
	{
		super(m);
		coins_remaining = 5;
		w = ww;
		h = hh;
		x = xx;
		y = yy;
		
		if(coin_blocks == null)//Lazy loading to do something only once. In this case, loading the images only once
		{
			coin_blocks = new Image[2];//Where the array is allocated
			try
			{
				//The arrays have to be indexed from 0 but the images are what you named them
				coin_blocks[0] = ImageIO.read(new File("coin_block.png"));
				coin_blocks[1] = ImageIO.read(new File("empty_coin_block.png"));
			}
			catch(Exception e)
			{
				e.printStackTrace(System.err);
				System.exit(1);
			}
		}
	}
	
	@Override
	boolean isCoinBlock()
	{
		return true;
	}
	
	@Override
	void draw(Graphics g)
	{
		if(coins_remaining <= 0)
		{
			g.drawImage(coin_blocks[1], x - model.scrollPos, y, h, w, null);
		}
		else
		{
			g.drawImage(coin_blocks[0], x - model.scrollPos, y, h, w, null);
		}
	}
	
	@Override
	boolean update()
	{
		return true;
	}
	
	CoinBlock(Json ob, Model m) //The Unmarshall method that initializes the 4 member variables from Json objects
	{
		super(m);
        //model = m;
		x = (int)ob.getLong("x");
		y = (int)ob.getLong("y");
		w = (int)ob.getLong("w");//width
		h = (int)ob.getLong("h");//height
		coins_remaining = 5;
		
		//Need to also add the coin blocks in my unmarshall method to remove nullpointer exception. 
		if(coin_blocks == null)//Lazy loading to do something only once. In this case, loading the images only once
		{
			coin_blocks = new Image[2];//Where the array is allocated
			try
			{
				//The arrays have to be indexed from 0 but the images are what you named them
				coin_blocks[0] = ImageIO.read(new File("coin_block.png"));
				coin_blocks[1] = ImageIO.read(new File("empty_coin_block.png"));
			}
			catch(Exception e)
			{
				e.printStackTrace(System.err);
				System.exit(1);
			}
		}
	}
	
	@Override
	Json marshall()//The Marshall method that marshalls the object into a Json node
	{
		Json ob = Json.newObject();//New Json object
		ob.add("type", "CoinBlock");
		ob.add("x", x);
		ob.add("y", y);
		ob.add("w", w);//width
		ob.add("h", h);//height
		return ob;//return statement
	}
}