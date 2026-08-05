package animation;

import java.awt.BorderLayout;

import javax.swing.JFrame;


public class GraphicsFrame extends JFrame {

	public static void main(String[] args) {

		GraphicsFrame frame = new GraphicsFrame();

		frame.setName("Frame");
		frame.setSize(400, 400);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}


	public GraphicsFrame() {

		super();

		this.setLayout(new BorderLayout());

		MainPanel mainPanelPtr = new MainPanel();

		BallAnimation ballAnimationPtr = new BallAnimation();


		this.add(ballAnimationPtr, BorderLayout.EAST);
		this.add(mainPanelPtr, BorderLayout.WEST);
	}

}