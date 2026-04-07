import javax.swing.JFrame;
import java.awt.Toolkit;

public class Game extends JFrame
{
	//Member variables
	Model model;
	View view;
	Controller controller;
	
	//Game constructor
	public Game()
	{
		model = new Model(); //Initiated a new Model object in Game constructor
		controller = new Controller(model);
		view = new View(controller, model);
		view.addMouseListener(controller);
		this.addKeyListener(controller);
		this.setTitle("Mario Game!");
		this.setSize(700, 900);
		this.setFocusable(true);
		this.getContentPane().add(view);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(true);
	}
	
	public void run()
{
	while(true)
	{
		controller.update();
		model.update();
		view.repaint(); // Indirectly calls View.paintComponent
		Toolkit.getDefaultToolkit().sync(); // Updates screen

		// Changed it to update at a rate of 62.5 frames per second to make the scrolling a bit faster
		try
		{
			Thread.sleep(16);
		} catch(Exception e) {
			e.printStackTrace();
			System.exit(1);
		}
	}
}

	public static void main(String[] args)
	{
		Game g = new Game();
		g.run();
	}
}
