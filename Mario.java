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



class Mario extends Sprite
{
	static Image[] mario_images = null;
	
	//Mario constructor
	Mario(Model m)
	{
		super(m);
		w = 60;
		h = 95;
		vert_vel = 0;
		frames_on_mario_since_standing_on_ground = 0;//Better to initialize this in the constructor
		
		if(mario_images == null)//Lazy loading to do something only once. In this case, loading the images only once
		{
			mario_images = new Image[5];//Where the array is allocated
			try
			{
				//The arrays have to be indexed from 0 but the images are what you named them
				mario_images[0] = ImageIO.read(new File("mario1.png"));
				mario_images[1] = ImageIO.read(new File("mario2.png"));
				mario_images[2] = ImageIO.read(new File("mario3.png"));
				mario_images[3] = ImageIO.read(new File("mario4.png"));
				mario_images[4] = ImageIO.read(new File("mario5.png"));
			}
			catch(Exception e)
			{
				e.printStackTrace(System.err);
				System.exit(1);
			}
		}
		//If w is equal to zero, print out the comment
		if(w == 0)
			System.out.println("Something severe has occured...");
	}
	
	Mario(Json ob, Model m)
	{
		 super(m);
		 //model = m;
         x = (int)ob.getLong("x");
		 y = (int)ob.getLong("y");
		 w = (int)ob.getLong("w");
		 h = (int)ob.getLong("h");
		 
		 //Needed to add this, as I was running two marios instead on just the one mario
		 if(mario_images == null)//Lazy loading to do something only once. In this case, loading the images only once
			{
				mario_images = new Image[5];//Where the array is allocated
				try
				{
					//The arrays have to be indexed from 0 but the images are what you named them
					mario_images[0] = ImageIO.read(new File("mario1.png"));
					mario_images[1] = ImageIO.read(new File("mario2.png"));
					mario_images[2] = ImageIO.read(new File("mario3.png"));
					mario_images[3] = ImageIO.read(new File("mario4.png"));
					mario_images[4] = ImageIO.read(new File("mario5.png"));
				}
				catch(Exception e)
				{
					e.printStackTrace(System.err);
					System.exit(1);
				}
			}
	}
	
	void draw(Graphics g)
	{
		int MarioFrame = (Math.abs(x) / 15) % 5;
		g.drawImage(mario_images[MarioFrame], x - model.scrollPos, y, null);	
	}
	
	Json marshall()
    {
         Json ob = Json.newObject();
         ob.add("type", "Mario");
         ob.add("x", x);  
		 ob.add("y", y);
		 ob.add("w", w);
		 ob.add("h", h);
         return ob;
    }
	
	void where_is_mario_currently()
	{
		prev_x = x;
		prev_y = y;
	}
	
	// This is suppose to detect collision between mario and bricks
	boolean doesCollide(int _x, int _y, int _w, int _h)//These are the positions of the brick
	{
		if(x + w <= _x)//You can also do this.x or this.w but not this._x as that is a parameter
			return false;//No collision occurred
		else if(x >= _x + _w)
			return false;//No collision occurred
		else if(y + h <= _y)
			return false;//No collision occurred
		else if(y >= _y +_h)
			return false;//No collision occurred
		else
		{
			return true;//Collision did occur
		}
	}
	
	//This method is suppose to push mario back out of the bricks and not go through them
	void getOut(int _x, int _y, int _w, int _h)
	{
		//This line says if I'm coming from the left
		if(x + w > _x && prev_x + w <= _x)
		{
			 x = _x - w;
		}
		//Coming from the right
		else if(x < _x + _w && prev_x >= _x + _w)
		{
			x = _x + _w;
		}
		//Coming from above
		else if(y + h > _y && prev_y + h <= _y)
		{
			y = _y - h;
			frames_on_mario_since_standing_on_ground = 0;
			vert_vel = 0;
		}
		//Coming from below
		else if(y < _y + _h && prev_y >= _y + _h)
		{
			y = _y + _h;
			vert_vel = 0;
		}

	}
	
	boolean update()
	{
		model.scrollPos = x - 222;//To make the background scroll whatever speed you want with mario
		
		vert_vel += 1.2;
		y += vert_vel;
		
		//This is suppose to stop when mario hits the ground
		if(y > 500)
		{
			y = 500; //Snap back to the ground
			vert_vel = 0;//Setting vertical velocity to 0 since you don't just need to move mario, but also need to stop him
			frames_on_mario_since_standing_on_ground = 0;//Reset it back to 0 
		}
		
			//Check to see if mario is colliding with all the bricks and coin blocks
			for(int i = 0; i < model.sprites.size(); i++)
			{
				Sprite b = model.sprites.get(i);
				
				 if(b.isBrick())
				 {
				   	if (doesCollide(b.x, b.y, b.w, b.h))
					{
						getOut(b.x, b.y, b.w, b.h);
						System.out.println("Was at: " + Integer.toString(prev_x));//This how you convert an integer to a string
						System.out.println("Is at: " + Integer.toString(x));
					}
			
    			 }
				
				if(b.isCoinBlock() && doesCollide(b.x, b.y, b.w, b.h))
				{
					getOut(b.x, b.y, b.w, b.h);
					//Now I am casting here
					CoinBlock cb = (CoinBlock)b;
					
					if (cb.coins_remaining > 0)
					{
						model.addCoin(b.x, b.y);
						cb.coins_remaining--;
						System.out.println("+1");
					}
				}		
			}
		    frames_on_mario_since_standing_on_ground++;//Increment it
			return true;
	 }
}
