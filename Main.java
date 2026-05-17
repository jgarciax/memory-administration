import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Dashboard dashboard = new Dashboard();

        Scene scene = new Scene(dashboard.getContent(), 900, 500);

        stage.setTitle("Dynamic Memory");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}