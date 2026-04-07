import java.util.Iterator;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.Image;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.io.File;
import javax.swing.JButton;
import java.awt.Color;

abstract class Sprite extends Object
{
	int x;
	int y;
	int w;
	int h;
	int frames_on_mario_since_standing_on_ground;
	int prev_x;
	int prev_y;
	double vert_vel;
	Model model;
	String type;

	Sprite(Model m) 
	{
		model = m;
	}
	
	boolean isBrick()
	{
		return false;
	}
	
	boolean isCoinBlock() 
	{
		return false;
	}
	
	boolean isCoin()
	{
		return false;
	}
	
	abstract Json marshall();
	abstract void draw(Graphics g);
	abstract boolean update();

}
