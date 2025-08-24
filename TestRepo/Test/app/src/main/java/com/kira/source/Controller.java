package com.kira.source;

import javafx.fxml.FXML;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;

public class Controller{
	
	@FXML
	private Pane pane;
	
	@FXML
	private Circle circle;
	
	@FXML
     public void initialize(){
		 
		 pane.requestFocus();
		 
		 pane.setOnKeyPressed(event -> {
			 
            if (event.getCode() == KeyCode.W){circle.setRadius(circle.getRadius() + 5);}
                else if(event.getCode() == KeyCode.S){circle.setRadius(Math.max(0 , circle.getRadius() - 5));
				}			
		 });
	 }
}