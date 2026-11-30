package transport;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TransportApplication extends Application {
    
    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("transport.fxml"));
        Parent root = loader.load();
        
        primaryStage.setTitle("Gestion de Transport Multimodal");
        primaryStage.setScene(new Scene(root, 1000, 700));
        primaryStage.setMinWidth(900);
        primaryStage.setMinHeight(600);
        primaryStage.show();
    }
    
    public static void main(String[] args) {
        // Test database connection first
        DatabaseConnection.testConnection();
        launch(args);
    }
}