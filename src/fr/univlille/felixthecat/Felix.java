package fr.univlille.felixthecat;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Felix {

	public void drawOn(GraphicsContext gc) {
		/*drawHead(gc);
		drawEyes(gc);
		drawWiskers(gc);*/
		drawEars(gc);		
	}

	public void drawEars(GraphicsContext gc) {
		gc.setFill(Color.DARKGRAY);
		double[] pos1 = new double[] {
				20.0, 60.0, 0.0
		};
		double[] pos2 = new double[] {
				180.0,190.0, 125.0
		};
		gc.fillPolygon(pos1, pos2, 3);
	}
	
	public void drawEyes(GraphicsContext gc) {
		gc.setFill(Color.BLUE);
		gc.fillOval(100, 90, 10, 30);
		gc.setFill(Color.BLUE);
		gc.fillOval(160, 90, 10, 30);
	}
}
