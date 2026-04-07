import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.Image;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.io.File;
import javax.swing.JButton;
import java.awt.Color;

class View extends JPanel
{
	//Member variables
	Model model;
	Image Background;
	
	// View constructor
	View(Controller c, Model m)
	{
			model = m;
			try
			{
				Background = ImageIO.read(new File("Background.png"));
			}
			catch(Exception e)
			{
				e.printStackTrace(System.err);
				System.exit(1);
			}
	}
	
	//This method draws the outline of the specified rectangle
	//drawRect was found through the java Graphics class
	public void paintComponent(Graphics g)
	{
		
		g.setColor(new Color(128, 255, 255)); //Cyan is not a good color for bricks as background is same color
		g.fillRect(0, 0, this.getWidth(), this.getHeight());
		
		g.setColor(new Color(10, 255, 64));//Draws the ground green//We do not need to use ground anymore, its optional
		g.drawImage(Background, - (model.scrollPos / 5), 0, null);//Draws the background
		g.fillRect(0, 595, 2000, 595);//This line will draw the rectangle to fill the ground green based on the setSize
		
		
		g.setColor(new Color(0, 0, 0));//Bricks are now black
		
		//Iterating through all the sprites and telling the sprite draw itself
		for(int i = 0; i < model.sprites.size(); i++)
		{
			Sprite s = model.sprites.get(i);
			s.draw(g);
		}
		
		model.scrollPos++;//Making marios background scroll
	}
	
}