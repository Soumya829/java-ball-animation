package animation;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;


public class MainPanel extends JPanel implements ActionListener
{

	String[] imageStringNameA = {
			"Images/pat1.gif",
			"Images/pat2.gif",
			"Images/pat3.gif",
			"Images/pat4.gif",
			"Images/pat5.gif"
	};


	static final Image[] imageA = new Image[5];


	JToolBar mainPanelToolBar = new JToolBar();


	TileGridPanel tileGridPanelPtr = new TileGridPanel();


	JPanel panel = new JPanel();


	JButton patch1btn;
	JButton patch2btn;
	JButton patch3btn;
	JButton patch4btn;
	JButton patch5btn;
	JButton resetBtn;



	public MainPanel()
	{
		Toolkit toolkit = Toolkit.getDefaultToolkit();


		for(int i = 0; i < imageA.length; i++)
		{
			imageA[i] = toolkit.getImage(imageStringNameA[i]);
		}


		this.setLayout(new BorderLayout());


		patch1btn = new JButton(new ImageIcon(imageA[0]));
		mainPanelToolBar.add(patch1btn);
		patch1btn.addActionListener(this);


		patch2btn = new JButton(new ImageIcon(imageA[1]));
		mainPanelToolBar.add(patch2btn);
		patch2btn.addActionListener(this);


		patch3btn = new JButton(new ImageIcon(imageA[2]));
		mainPanelToolBar.add(patch3btn);
		patch3btn.addActionListener(this);


		patch4btn = new JButton(new ImageIcon(imageA[3]));
		mainPanelToolBar.add(patch4btn);
		patch4btn.addActionListener(this);


		patch5btn = new JButton(new ImageIcon(imageA[4]));
		mainPanelToolBar.add(patch5btn);
		patch5btn.addActionListener(this);



		panel.setBackground(Color.RED);

		resetBtn = new JButton("Reset");
		resetBtn.addActionListener(this);

		panel.add(resetBtn);



		mainPanelToolBar.setBackground(Color.ORANGE);

		this.add(mainPanelToolBar, BorderLayout.NORTH);


		add(tileGridPanelPtr, BorderLayout.CENTER);


		tileGridPanelPtr.ResetGridTile();


		this.add(panel, BorderLayout.SOUTH);
	}




	@Override
	public void actionPerformed(ActionEvent e)
	{

		if(e.getSource() == patch1btn)
		{
			tileGridPanelPtr.selectedTile = 0;
		}
		else if(e.getSource() == patch2btn)
		{
			tileGridPanelPtr.selectedTile = 1;
		}
		else if(e.getSource() == patch3btn)
		{
			tileGridPanelPtr.selectedTile = 2;
		}
		else if(e.getSource() == patch4btn)
		{
			tileGridPanelPtr.selectedTile = 3;
		}
		else if(e.getSource() == patch5btn)
		{
			tileGridPanelPtr.selectedTile = 4;
		}
		else if(e.getSource() == resetBtn)
		{
			tileGridPanelPtr.ResetGridTile();
		}
	}

}