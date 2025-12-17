package UE10_Waehrungsrechner.model;

import java.util.*;

/**
        * Model-Klasse für den Währungsrechner.
        * <p>
 * Diese Klasse kapselt die Geschäftslogik der Währungsumrechnung.
 * Sie verwaltet feste Wechselkurse zwischen verschiedenen Währungen
 * und stellt Methoden zur Umrechnung sowie zur Abfrage verfügbarer
 * Währungen bereit.
        * </p>
        *
        * <p>
 * Die Wechselkurse sind beispielhaft und werden beim Erzeugen
 * des Modells initialisiert.
 * </p>
 */

public class CurrencyModel {

    /**
     * Map zur Speicherung der Wechselkurse.
     * <p>
     * Der Schlüssel hat das Format "FROM-TO" (z. B. "EUR-USD"),
     * der Wert repräsentiert den Umrechnungsfaktor.
     * </p>
     */
    private final Map<String, Double> exchangeRates;

    /**
     * Erzeugt ein neues {@code CurrencyModel} und initialisiert
     * die verfügbaren Wechselkurse.
     */
    public CurrencyModel() {
        this.exchangeRates = new HashMap<>();
        initializeRates();
    }

    /**
     * Initialisiert die Wechselkurse.
     * <p>
     * Die Wechselkurse sind fest im Code definiert und dienen
     * lediglich als Beispiel.
     * </p>
     *
     * <p>
     * Basis ist jeweils die Quellwährung im Schlüssel
     * (z. B. "EUR-USD").
     * </p>
     */
    private void initializeRates() {
        // Beispielhafte Wechselkurse (Basis: EUR)
        exchangeRates.put("EUR-USD", 1.12);
        exchangeRates.put("EUR-CNY", 8.28);
        exchangeRates.put("EUR-LYD", 6.36);
        exchangeRates.put("EUR-TRY", 50.1);
        // Beispielhafte Wechselkurse (Basis: LYD)
        exchangeRates.put("LYD-EUR", 0.12);
        exchangeRates.put("LYD-TRY", 7.86);
        exchangeRates.put("LYD-CNY", 1.30);
        exchangeRates.put("LYD-USD", 0.18);
        // Beispielhafte Wechselkurse (Basis: TRY)
        exchangeRates.put("TRY-EUR", 0.02);
        exchangeRates.put("TRY-LYD", 0.13);
        exchangeRates.put("TRY-USD", 0.02);
        exchangeRates.put("TRY-CNY", 0.16);


        // Beispielhafte Wechselkurse (Basis: USD)
        exchangeRates.put("USD-EUR", 0.85);
        exchangeRates.put("USD-LYD", 5.43);
        exchangeRates.put("USD-CNY", 7.04);
        exchangeRates.put("USD-TRY", 42.70);

        // Beispielhafte Wechselkurse (Basis: CNY)
        exchangeRates.put("CNY-EUR", 0.12);
        exchangeRates.put("CNY-LYD", 0.77);
        exchangeRates.put("CNY-TRY", 6.06);
        exchangeRates.put("CNY-USD", 0.14);
    }

    /**
     * Liefert die Menge aller verfügbaren Währungen.
     *
     * @return ein {@link Set} mit Währungscodes (z. B. "EUR", "USD")
     */
    public Set<String> getAvailableCurrencies() {
        Set<String> currencies = new HashSet<>();
        currencies.add("EUR");
        currencies.add("LYD");
        currencies.add("CNY");
        currencies.add("TRY");
        currencies.add("USD");
        return currencies;
    }

    /**
     * Rechnet einen Betrag von einer Währung in eine andere um.
     *
     * @param amount       der umzuwandelnde Betrag
     * @param fromCurrency die Ausgangswährung
     * @param toCurrency   die Zielwährung
     * @return der umgerechnete Betrag
     *
     * @throws IllegalArgumentException wenn kein Wechselkurs
     *                                  für die gewählte Kombination existiert
     */
    public double convert(double amount, String fromCurrency, String toCurrency) {
        if (fromCurrency.equals(toCurrency)) {
            return amount;
        }
        String key = fromCurrency + "-" + toCurrency;
        Double rate = exchangeRates.get(key);

        if (rate == null) {
            throw new IllegalArgumentException(
                    "Keine Wechselkurs-Information für " + key
            );}
        return amount * rate;
    }
}
