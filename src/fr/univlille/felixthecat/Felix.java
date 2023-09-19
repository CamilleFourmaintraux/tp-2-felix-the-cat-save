package fr.univlille.felixthecat;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Felix {
	
	public void drawOn(GraphicsContext gc) {
		/*drawHead(gc);
		drawEyes(gc);
		drawWiskers(gc);*/
		drawEars(gc);	
		drawHead(gc);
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
		gc.fillOval(100, 90, 10, 30);
		gc.setFill(Color.BLUE);
		gc.fillOval(160, 90, 10, 30);
	}
	
	public void drawHead(GraphicsContext gc) {
		/*Circle head = new Circle(50);
		head.setFill(javafx.scene.paint.Color.GREY);
		head.setCenterX();
		head.setCenterY();*/
		gc.setFill(Color.LIGHTGRAY);
		gc.fillOval(50, 50, 140, 150);
	}
	
	public void drawNose(GraphicsContext gc) {
		gc.setFill(Color.PINK);
		gc.fillOval(130, 130, 10, 10);
	}
}
