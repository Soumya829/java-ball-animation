package animation;

import java.awt.*;
import java.awt.event.*;

import javax.swing.JPanel;

class TileGridPanel extends JPanel implements MouseListener
{
	int selectedTile = -1; 
	
	static final int squareSide = 25;
	int GridRow = 5, GridCol = 5;

	Image[][] gif2dArray = new Image[GridRow][GridCol]; 


	public TileGridPanel()
	{
		this.addMouseListener(this); 
		this.setBackground(Color.yellow);
	}


	public void mouseClicked(MouseEvent event)
	{
		
		for(int i = 0; i < GridRow; i++)
		{
			for(int j = 0; j < GridCol; j++)
			{
				gif2dArray[i][j] = MainPanel.imageA[selectedTile];
			}
		}

		this.repaint();

		// show new grid with your images from 2d array
	}


	public void ResetGridTile()
	{
		for(int i = 0; i < GridRow; i++)
		{
			for(int j = 0; j < GridCol; j++)
			{
				gif2dArray[i][j] = null;
			}
		}

		this.repaint(); 
	}


	@Override
	public void paintComponent(Graphics g)
	{
		
		super.paintComponent(g);

		int gridWidth = GridCol * squareSide;
		int gridHeight = GridRow * squareSide;

		int panelWidth = getWidth();
		int panelHeight = getHeight();

		int startX = (panelWidth - gridWidth) / 2;
		int startY = (panelHeight - gridHeight) / 2;

		for(int i = 0; i < GridRow; i++)
		{
			for(int j = 0; j < GridCol; j++)
			{
				g.drawImage(
					gif2dArray[i][j],
					startX + (squareSide * i),
					startY + (squareSide * j),
					this
				);
			}
		}
	}


	@Override
	public void mousePressed(MouseEvent e)
	{
	}


	@Override
	public void mouseReleased(MouseEvent e)
	{
	}


	@Override
	public void mouseEntered(MouseEvent e)
	{
	}


	@Override
	public void mouseExited(MouseEvent e)
	{
	}

}