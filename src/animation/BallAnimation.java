package animation;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JPanel;


public class BallAnimation extends JPanel implements ActionListener {

	JButton startBtn = new JButton("Start");
	JButton stopBtn = new JButton("Stop");

	AnimationPanel animationPanel = new AnimationPanel();

	JPanel southPanel = new JPanel(new FlowLayout());


	public BallAnimation()
	{
		startBtn.setEnabled(true);

		this.setLayout(new BorderLayout());

		startBtn.addActionListener(this);
		stopBtn.addActionListener(this);

		southPanel.add(startBtn);
		southPanel.add(stopBtn);


		this.add(animationPanel, BorderLayout.NORTH);
		this.add(southPanel, BorderLayout.SOUTH);
	}


	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource() == startBtn)
		{
			stopBtn.setEnabled(true);
			startBtn.setEnabled(false);

			System.out.println("start button was pressed");

			animationPanel.startBalls();
		}
		else if(e.getSource() == stopBtn)
		{
			startBtn.setEnabled(true);
			stopBtn.setEnabled(false);

			System.out.println("stop button was pressed");

			animationPanel.stopBalls();
		}
	}

}