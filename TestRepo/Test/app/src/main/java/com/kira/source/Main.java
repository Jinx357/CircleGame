package com.kira.source;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;

public class Main extends Application{
	
	public void start(Stage stage) throws Exception{
		
		FXMLLoader loader = new FXMLLoader(getClass().getResource("main.fxml"));
		
		Scene scene = new Scene(loader.load() , 400 , 400);
		
		stage.setScene(scene);
		stage.setTitle("Test");
		stage.show();
	}
	
	public static void main(String[] args){
		launch(args);
	}
}