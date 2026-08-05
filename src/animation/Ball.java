package animation;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;


public class Ball {

	Color color;
	int radius;

	int x;
	int y;

	int dx;
	int dy;


	public Ball(Color col, int rad, int x, int y, int dx, int dy)
	{
		this.color = col;
		this.radius = rad;

		this.x = x;
		this.y = y;

		this.dx = dx;
		this.dy = dy;
	}


	public void move(Dimension dPanel)
	{
		if(x <= radius || x >= (dPanel.width - (2 * radius)))
		{
			dx = -dx;
		}


		if(y <= radius || y >= (dPanel.height - (2 * radius)))
		{
			dy = -dy;
		}


		x += dx;
		y += dy;
	}


	public void draw(Graphics g)
	{
		g.setColor(color);

		g.fillOval(
			x,
			y,
			2 * radius,
			2 * radius
		);
	}

}