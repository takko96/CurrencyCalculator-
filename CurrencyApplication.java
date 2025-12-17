package UE10_Waehrungsrechner;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Einstiegsklasse der JavaFX-Anwendung „Währungsrechner“.
 * <p>
 * Diese Klasse startet die JavaFX-Runtime und lädt die
 * Benutzeroberfläche aus der FXML-Datei {@code currency-view.fxml}.
 * </p>
 *
 * <p>
 * Sie übernimmt ausschließlich die Initialisierung der Stage
 * und die Anzeige der Scene und enthält keine Geschäftslogik.
 * </p>
 */

public class CurrencyApplication extends Application {

    /**
     * Startmethode der JavaFX-Anwendung.
     * <p>
     * Diese Methode wird automatisch von der JavaFX-Runtime aufgerufen,
     * nachdem {@link #launch(String...)} ausgeführt wurde.
     * </p>
     *
     * <p>
     * Die Methode lädt die FXML-Datei, erstellt die Scene und
     * weist sie der primären Stage zu.
     * </p>
     *
     * @param stage die primäre Stage der Anwendung
     * @throws IOException falls die FXML-Datei nicht geladen werden kann
     */
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("currency-view.fxml"));

        Scene scene = new Scene(loader.load());
        stage.setScene(scene);
        stage.setTitle("Währungsrechner");
        stage.show();
    }

    /**
     * Hauptmethode der Anwendung.
     * <p>
     * Startet die JavaFX-Anwendung und übergibt die Kontrolle
     * an die JavaFX-Runtime.
     * </p>
     *
     * @param args Kommandozeilenargumente
     */
    public static void main(String[] args) {
        launch();
    }
}