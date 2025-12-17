package UE10_Waehrungsrechner.control;

import UE10_Waehrungsrechner.model.CurrencyModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * Controller-Klasse für den Währungsrechner.
 * <p>
 * Diese Klasse fungiert als Bindeglied zwischen der View (FXML)
 * und dem Model ({@link CurrencyModel}). Sie verarbeitet Benutzereingaben,
 * reagiert auf Button-Klicks und aktualisiert die Benutzeroberfläche.
 * </p>
 *
 * Verantwortlichkeiten:
 * <ul>
 *     <li>Initialisierung der UI-Komponenten</li>
 *     <li>Verarbeitung der Währungsumrechnung</li>
 *     <li>Tauschen der Quell- und Zielwährung</li>
 * </ul>
 */

public class CurrencyController implements Initializable {

    /** Das Model, welches die Umrechnungslogik bereitstellt */
    @FXML
    private CurrencyModel model;

    /** Eingabefeld für den umzuwandelnden Betrag */
    @FXML
    private TextField amountField;

    /** ComboBox für die Ausgangswährung */
    @FXML
    private ComboBox<String> sourceCurrencyBox;

    /** ComboBox für die Zielwährung */
    @FXML
    private ComboBox<String> targetCurrencyBox;

    /** Label zur Anzeige des Umrechnungsergebnisses oder von Fehlermeldungen */
    @FXML
    private Label resultLabel;

    /**
     * Initialisiert den Controller.
     * <p>
     * Diese Methode wird automatisch von JavaFX aufgerufen,
     * nachdem die FXML-Datei geladen und alle @FXML-Felder
     * injiziert wurden.
     * </p>
     *
     * <ul>
     *     <li>Initialisiert das {@link CurrencyModel}</li>
     *     <li>Füllt die ComboBoxen mit verfügbaren Währungen</li>
     *     <li>Setzt Standardwerte für Quell- und Zielwährung</li>
     * </ul>
     *
     * @param url            Ort der FXML-Datei
     * @param resourceBundle Ressourcen für Internationalisierung
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Model initialisieren
        model = new CurrencyModel();

        // ComboBoxen mit verfügbaren Währungen füllen
        sourceCurrencyBox.getItems().addAll(model.getAvailableCurrencies());
        targetCurrencyBox.getItems().addAll(model.getAvailableCurrencies());

        // Standardwerte setzen
        sourceCurrencyBox.setValue("EUR");
        targetCurrencyBox.setValue("USD");


    }

    /**
     * Führt die Währungsumrechnung durch.
     * <p>
     * Diese Methode wird aufgerufen, wenn der Benutzer den
     * "Convert"-Button betätigt oder eine automatische
     * Aktualisierung ausgelöst wird.
     * </p>
     *
     * <p>
     * Validiert die Eingaben (leeres Feld, ungültige Zahlen,
     * negative Beträge) und zeigt entsprechende Fehlermeldungen an.
     * </p>
     */
    @FXML
    private void handleConvert(){
        try {
            String amountText = amountField.getText(); //gibt den Text vom TextField zurück
            if (amountText == null || amountText.trim().isEmpty()) { //falls TextField leer
                resultLabel.setText("Bitte Betrag eingeben!");
                return;
            }
            String sourceCurrency = sourceCurrencyBox.getValue(); // liest den Currency vom Source
            String targetCurrency = targetCurrencyBox.getValue(); // liest den Currency vom Target

            if (sourceCurrency == null || targetCurrency == null) { //Falls der Benutzer kein Währungen ausgewählt hat
                resultLabel.setText("Bitte beide Währungen auswählen!");
                return;
            }

            double amount = Double.parseDouble(amountText); // Betrag parsen und umrechnen
            if (amount < 0) {
                resultLabel.setText("Betrag muss positiv sein!");
                return;
            }

            double result = model.convert(amount, sourceCurrency, targetCurrency); //Umrechnung über das Model => (Model)

            resultLabel.setText(String.format("%.2f %s", result, targetCurrency)); //aufm Label wird das Ergebnis platziert im format (result mit 2 nachkommezahlen) dann (targetCurrency) => (View)

            amountField.textProperty().addListener((observable, oldValue, newValue) -> {handleConvert();}); //Automatische Aktualisierung
        } catch (NumberFormatException e) {
            resultLabel.setText("Ungültige Eingabe! Bitte nur Zahlen verwenden.");
        } catch (IllegalArgumentException e) {
            resultLabel.setText("Fehler: " + e.getMessage());
        }

    }

    /**
     * Tauscht die ausgewählte Quell- und Zielwährung.
     * <p>
     * Wird typischerweise über einen "Swap"-Button ausgelöst.
     * </p>
     */
    @FXML
    public void handleSwap(){
        String sourceCurrency = sourceCurrencyBox.getValue();
        String targetCurrency = targetCurrencyBox.getValue();
        sourceCurrencyBox.setValue(targetCurrency);
        targetCurrencyBox.setValue(sourceCurrency);
        amountField.textProperty().addListener((observable, oldValue, newValue) -> {handleConvert();}); //Automatische Aktualisierung

    }

    /**
     * Behandelt einen kombinierten Button-Klick.
     * <p>
     * Führt sowohl den Währungstausch als auch die
     * anschließende Umrechnung aus.
     * </p>
     *
     * @param actionEvent das ausgelöste ActionEvent
     */
    @FXML
    public void handleButtonClick(ActionEvent actionEvent) {
        handleSwap();
        handleConvert();

    }
}