package app;

import controller.MainController;
import dao.OrdenEnvioMySQLDAO;
import dao.RemitenteMySQLDAO;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import repository.OrdenEnvioRepository;

import java.util.Objects;

public class MainApp extends Application {

    private static final String RUTA_MAIN_FXML = "/view/MainView.fxml";
    private static final String RUTA_CSS = "/css/estilos.css";

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(getClass().getResource(RUTA_MAIN_FXML)));
        Parent root = loader.load();

        OrdenEnvioRepository repository = new OrdenEnvioRepository(
                new OrdenEnvioMySQLDAO(),
                new RemitenteMySQLDAO()
        );

        MainController controller = loader.getController();
        controller.setRepository(repository);

        Scene scene = new Scene(root);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource(RUTA_CSS)).toExternalForm());

        primaryStage.setTitle("BiciLog - Sistema de Gestión de Envíos en Bicicleta");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(880);
        primaryStage.setMinHeight(560);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}