package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import util.Reader;
import java.io.File;
import java.io.IOException;

public class GUI extends Application {
    private static String csvArg = null;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Main.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 430, 550);

        MainController controller = fxmlLoader.getController();
        if (csvArg != null) {
            controller.loadInitialCsv(new File(csvArg));
        }
        
        stage.setTitle("SENTIO: your safe space");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        // load if csv path provided
        if (args.length > 0) {
            csvArg = args[0];
        }
        launch(args);
    }
}