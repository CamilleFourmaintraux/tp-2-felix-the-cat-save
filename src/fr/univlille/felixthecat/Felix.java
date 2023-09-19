package fr.univlille.felixthecat;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Felix {

	public void drawOn(GraphicsContext gc) {
		/*drawHead(gc);
		drawEyes(gc);
		drawEars(gc);
		drawWiskers(gc);*/
	}
	
	public void drawEyes(GraphicsContext gc) {
		gc.setFill(Color.BLUE);
		gc.fillOval(100, 90, 10, 30);
		gc.setFill(Color.BLUE);
		gc.fillOval(160, 90, 10, 30);
	}
}
