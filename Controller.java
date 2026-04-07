import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

class Controller implements ActionListener, MouseListener, KeyListener
{
	//Member variables
	View view;
	Model model;
	boolean keyLeft;
	boolean keyRight;
	boolean keyUp;
	boolean keyDown;
	boolean keySpace;
	int mouseDownX;
	int mouseDownY;
	 
	public void mousePressed(MouseEvent e)
	{
		mouseDownX = e.getX();
		mouseDownY = e.getY();
	}

	public void mouseReleased(MouseEvent e) 
	{  
			int x1 = mouseDownX;
			int x2 = e.getX();
			int y1 = mouseDownY;
			int y2 = e.getY();
		
			//To figure out which corner is which when placing a box
			int left = Math.min(x1, x2);
			int right = Math.max(x1, x2);
			int top = Math.min(y1, y2);
			int bottom = Math.max(y1, y2);
		
			// This line says as soon as I let go of the mouse, Model should make a new brick
			model.addBrick(left + model.scrollPos, top, right - left, bottom - top);
	}
	public void mouseEntered(MouseEvent e) {    }
	public void mouseExited(MouseEvent e) {    }

	public void mouseClicked(MouseEvent e)
	{
		int xx = e.getX();
		int yy = e.getY();
		int h = 83;
		int w = 89;
		
		model.addCoinBlock(xx + model.scrollPos, yy, h, w);
		
		//if(e.getY() < 100)
		//{
		//	System.out.println("break here");//Set the breakpoint here for debugging purposes
		//}
	}
	
	public void keyPressed(KeyEvent e)
	{
		switch(e.getKeyCode())
		{
			case KeyEvent.VK_RIGHT: keyRight = true; break;
			case KeyEvent.VK_LEFT: keyLeft = true; break;
			case KeyEvent.VK_UP: keyUp = true; break;
			case KeyEvent.VK_DOWN: keyDown = true; break;
			case KeyEvent.VK_S: model.save("map.json"); break;//When you press S, it's going to call model.save and pass to it the constant map.json, in theory
			case KeyEvent.VK_L: model.load("map.json"); break;//When you press L, it's going to load the Json node from map.json, in theory as well
			case KeyEvent.VK_SPACE: keySpace = true; break;//When spacebar is pressed
		}
	}

	public void keyReleased(KeyEvent e)
	{
		switch(e.getKeyCode())
		{
			case KeyEvent.VK_RIGHT: keyRight = false; break;
			case KeyEvent.VK_LEFT: keyLeft = false; break;
			case KeyEvent.VK_UP: keyUp = false; break;
			case KeyEvent.VK_DOWN: keyDown = false; break;
			case KeyEvent.VK_SPACE: keySpace = false; break;
		}
	}

	public void keyTyped(KeyEvent e)
	{
		
	}

	void update()
	{
		model.where_is_mario_currently();
		
		if(keyRight) 
		{
			model.mario.x += 10;//Pressing the right arrow will move mario to the right
			//model.scrollPos++;
		}
		
		if(keyLeft)
		{
			model.mario.x -= 10;//Pressing the left arrow will move mario to the left
			//model.scrollPos--;
		}
		
		if(keySpace)
		{
			if(model.mario.frames_on_mario_since_standing_on_ground < 5)
				model.mario.vert_vel -= 6;//Pressing the spacebar will make mario jump
		}
	}
	
	Controller(Model m)
	{
		model = m;
	}
	
	void setView(View v)
	{
		view = v;
	}
	
	Controller()
	{
		
	}
	
	public void actionPerformed(ActionEvent e)
	{
		//This is where the button removes itself after being pressed on
		//view.removeButton();
	}
}
