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
		double[] xpoints = new double[] {
				70.0, 100.0, 85.0
		};
		double[] ypoints = new double[] {
				82.0, 80.0, 50.0
		};
		gc.fillPolygon(xpoints, ypoints, 3);
		xpoints[0] = 140.0;
		xpoints[1] = 170.0;
		xpoints[2] = 155.0;
		ypoints[0] = 80.0;
		ypoints[1] = 82.0;
		gc.fillPolygon(xpoints, ypoints, 3);
	}
}
