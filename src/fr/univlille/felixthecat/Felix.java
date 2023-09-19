package fr.univlille.felixthecat;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Felix {
	
	public void drawOn(GraphicsContext gc) {
		drawEars(gc);	
		drawHead(gc);
		drawEyes(gc);
		drawNose(gc);
		drawWiskers(gc);
	}
	
	

	public void drawEars(GraphicsContext gc) {
		gc.setFill(Color.DARKGRAY);
		double[] xpoints = new double[] {
				70.0, 100.0, 75.0
		};
		double[] ypoints = new double[] {
				80.0, 65.0, 45.0
		};
		gc.fillPolygon(xpoints, ypoints, 3);
		xpoints[0] = 140.0;
		xpoints[1] = 170.0;
		xpoints[2] = 165.0;
		ypoints[0] = 65.0;
		ypoints[1] = 80.0;
		gc.fillPolygon(xpoints, ypoints, 3);
	}
	
	public void drawEyes(GraphicsContext gc) {
		gc.setFill(Color.BLUE);
		gc.fillOval(90, 90, 10, 20);
		gc.setFill(Color.BLUE);
		gc.fillOval(150, 90, 10, 20);
	}
	
	public void drawHead(GraphicsContext gc) {
		gc.setFill(Color.LIGHTGRAY);
		gc.fillOval(50, 50, 140, 150);
	}
	
	public void drawNose(GraphicsContext gc) {
		gc.setFill(Color.PINK);
		gc.fillOval(120, 130, 10, 10);
	}

	public void drawWiskers(GraphicsContext gc){
		// wiskers parameters
		gc.setStroke(Color.BLACK);
		gc.setLineWidth(3);

		// left wiskers
		gc.strokeLine(72, 118, 115, 131);
		gc.strokeLine(70, 135, 115, 135);
		gc.strokeLine(72, 148, 115, 138);

		// right wiskers
		gc.strokeLine(181, 120, 135, 132);
		gc.strokeLine(187, 135, 135, 135);
		gc.strokeLine(181, 148, 135, 138);
	}
}
