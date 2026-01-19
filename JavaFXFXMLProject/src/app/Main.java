package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import app.model.DatabaseKoneksi; 

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        // Memuat file FXML dari folder view
        FXMLLoader loader = new FXMLLoader(getClass().getResource("view/TravelView.fxml"));
        
        Scene scene = new Scene(loader.load(), 1000, 700);
        
        stage.setScene(scene);
        stage.setTitle("Travel Journal - Connected to PostgreSQL");
        
        stage.setResizable(true);
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        
        stage.show();
    }

    public static void main(String[] args) {
   
        DatabaseKoneksi.initDatabase(); 
        
        // Menjalankan lifecycle JavaFX
        launch(args);
    }
}