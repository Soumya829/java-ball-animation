package animation;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.util.ArrayList;

import javax.swing.JPanel;


public class AnimationPanel extends JPanel implements Runnable {

	ArrayList<Ball> ballList = new ArrayList<>();

	Dimension ballPanelDimPtr = null;

	Thread threadObjPtr = null;



	public AnimationPanel()
	{
		Dimension dim = new Dimension(350, 350);

		this.setPreferredSize(dim);
		this.setBackground(Color.WHITE);
	}



	public void startBalls()
	{
		if(threadObjPtr == null)
		{
			threadObjPtr = new Thread(this, "BALL BOUNCE THREAD");

			threadObjPtr.start();
		}
	}



	public void stopBalls()
	{
		threadObjPtr = null;
	}



	@Override
	public void run()
	{
		while(threadObjPtr != null)
		{
			try
			{
				Thread.sleep(100);
			}
			catch(InterruptedException e)
			{
				System.out.println("\nEXCEPTION HAS OCCURRED");
			}


			this.repaint();
		}
	}



	@Override
	protected void paintComponent(Graphics g)
	{
		super.paintComponent(g);


		if(ballPanelDimPtr == null)
		{
			ballPanelDimPtr = this.getSize();


			ballList.add(
				new Ball(
					Color.GREEN,
					20,
					(ballPanelDimPtr.width * 1 / 2),
					(ballPanelDimPtr.height - 50),
					-2,
					-4
				)
			);


			ballList.add(
				new Ball(
					Color.BLUE,
					15,
					(ballPanelDimPtr.width * 7 / 8),
					(ballPanelDimPtr.height - 60),
					-2,
					-4
				)
			);


			ballList.add(
				new Ball(
					Color.RED,
					5,
					(ballPanelDimPtr.width * 3 / 4),
					(ballPanelDimPtr.height - 28),
					-2,
					-4
				)
			);


			ballList.add(
				new Ball(
					Color.YELLOW,
					6,
					(ballPanelDimPtr.width * 4 / 5),
					(ballPanelDimPtr.height - 28),
					-2,
					-4
				)
			);


			ballList.add(
				new Ball(
					Color.PINK,
					8,
					(ballPanelDimPtr.width * 5 / 6),
					(ballPanelDimPtr.height - 28),
					-2,
					-4
				)
			);


			ballList.add(
				new Ball(
					Color.ORANGE,
					19,
					(ballPanelDimPtr.width * 6 / 7),
					(ballPanelDimPtr.height - 80),
					-2,
					-4
				)
			);
		}



		for(Ball ball : ballList)
		{
			ball.move(ballPanelDimPtr);

			ball.draw(g);
		}
	}

}