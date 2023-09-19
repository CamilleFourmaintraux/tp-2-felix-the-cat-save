package fr.univlille.felixthecat;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class FelixTheCat extends Application{
	
	final double LARGEUR=650;
	final double HAUTEUR=600;
	
	public void drawHead(Pane root) {
		Circle head = new Circle(50);
		head.setFill(javafx.scene.paint.Color.GREY);
		head.setCenterX(LARGEUR/2);
		head.setCenterY(HAUTEUR/2);
		root.getChildren().add(head);
	}
	
	public void drawEyes() {
		
	}
	
	public void drawEars() {
		
	}
	
	public void drawWiskers() {
		
	}
	
	public void drawNose() {
		
	}
	
	
	public void start(Stage stage) {
		Pane root = new Pane();
		drawHead(root);
		Scene scene = new Scene (root,LARGEUR,HAUTEUR);
		stage.setScene (scene) ;
		stage.setTitle ("Felix my love");
		stage.show ();
	}
	
	public static void main(String[] args) {
		launch(args);
	}

}

