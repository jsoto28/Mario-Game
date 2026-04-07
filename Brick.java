import java.util.Iterator;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.Image;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.io.File;
import javax.swing.JButton;
import java.awt.Color;

public class Brick extends Sprite
{
	//Brick constructor
	public Brick(int xx, int yy, int ww, int hh, Model m)//Will need 4 parameters for Brick, and rename them differently than member variables
	{
		super(m);
		x = xx;
		y = yy;
		w = ww;
		h = hh;
	}
	
	@Override
	boolean isBrick()
	{
		return true;
	}
	
	void draw(Graphics g)
	{
		g.drawRect(x - model.scrollPos, y, w, h);
	}
	
	boolean update()
	{
		return true;
	}
	
	Brick(Json ob, Model m) //The Unmarshall method that initializes the 4 member variables from Json objects
	{
		super(m);
		model = m;
		x = (int)ob.getLong("x");
		y = (int)ob.getLong("y");
		w = (int)ob.getLong("w");//width
		h = (int)ob.getLong("h");//height
	}
	
	Json marshall()//The Marshall method that marshalls the object into a Json node
	{
		Json ob = Json.newObject();//New Json object
		ob.add("type", "Bricks");
		ob.add("x", x);
		ob.add("y", y);
		ob.add("w", w);//width
		ob.add("h", h);//height
		return ob;//return statement
	}
}