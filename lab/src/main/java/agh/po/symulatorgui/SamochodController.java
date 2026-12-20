package agh.po.symulatorgui;

import agh.po.symulator.Komponent;
import agh.po.symulator.Pozycja;
import agh.po.symulator.Samochod;
import agh.po.symulator.SamochodListener;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import java.io.IOException;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class SamochodController implements SamochodListener {

    @FXML private TextField modelTextField;
    @FXML private TextField nrRejTextField;
    @FXML private TextField wagaSamochoduTextField;
    @FXML private TextField predkoscTextField;
    @FXML private Button wlaczButton;
    @FXML private Button wylaczButton;

    @FXML private TextField nazwaSkrzyniTextField;
    @FXML private TextField cenaSkrzyniTextField;
    @FXML private TextField wagaSkrzyniTextField;
    @FXML private TextField biegTextField;
    @FXML private Button zwiekszBiegButton;
    @FXML private Button zmniejszBiegButton;

    @FXML private TextField nazwaSilnikaTextField;
    @FXML private TextField cenaSilnikaTextField;
    @FXML private TextField wagaSilnikaTextField;
    @FXML private TextField obrotyTextField;
    @FXML private Button dodajGazuButton;
    @FXML private Button ujmijGazuButton;

    @FXML private TextField nazwaSprzeglaTextField;
    @FXML private TextField cenaSprzeglaTextField;
    @FXML private TextField wagaSprzeglaTextField;
    @FXML private TextField stanSprzeglaTextField;
    @FXML private Button wcisnijSprzegloButton;
    @FXML private Button zwolnijSprzegloButton;

    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button dodajSamochodButton;
    @FXML private Button usunSamochodButton;
    @FXML private Button jedzDoCeluButton;
    @FXML private Pane mapaPane;
    @FXML private ImageView carImageView;

    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod;

    @FXML
    public void initialize() {
        Sprzeglo sprzeglo1 = new Sprzeglo("Sprzęgło Valeo", 600, 12, "Valeo", "V1", false);
        SkrzyniaBiegow skrzynia1 = new SkrzyniaBiegow("Manualna 5b", 2500, 45, "Fiat", "M5", 0, 5, 0, sprzeglo1);
        Silnik silnik1 = new Silnik("1.4 Benzyna", 8000, 120, "Fiat", "FIRE", 6000);
        samochody.add(new Samochod("KR 12345", "Fiat Punto", 180, silnik1, skrzynia1, new Pozycja(0, 0)));

        Sprzeglo sprzeglo2 = new Sprzeglo("Sprzęgło LuK", 950, 15, "LuK", "L2", false);
        SkrzyniaBiegow skrzynia2 = new SkrzyniaBiegow("Manualna 6b", 4200, 55, "ZF", "S6", 0, 6, 0, sprzeglo2);
        Silnik silnik2 = new Silnik("2.0 TDI", 15000, 165, "Audi", "EA288", 5000);
        samochody.add(new Samochod("KR 67890", "Audi A4", 230, silnik2, skrzynia2, new Pozycja(80, 50)));

        Sprzeglo sprzeglo3 = new Sprzeglo("Sprzęgło Aisin", 800, 14, "Aisin", "A3", false);
        SkrzyniaBiegow skrzynia3 = new SkrzyniaBiegow("Manualna 6b", 3500, 50, "Toyota", "T6", 0, 6, 0, sprzeglo3);
        Silnik silnik3 = new Silnik("1.8 VVT-i", 11000, 140, "Toyota", "1ZZ", 6500);
        samochody.add(new Samochod("KR 24680", "Toyota Avensis", 205, silnik3, skrzynia3, new Pozycja(160, 100)));

        carComboBox.setItems(samochody);
        carComboBox.setOnAction(event ->
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());

        mapaPane.setOnMouseClicked(event -> {
            if (samochod == null) return;
            Pozycja cel = new Pozycja(event.getX(), event.getY());
            samochod.jedzDo(cel);
        });
    }

    @Override
    public void update() {
        Platform.runLater(() -> refresh());
    }

    private void ustawAktywny(Samochod nowy) {
        if (samochod != null) samochod.removeListener(this);
        samochod = nowy;
        if (samochod != null) samochod.addListener(this);
        refresh();
    }

    private void odswiezKomponent(Komponent komponent, TextField nazwaField, TextField cenaField, TextField wagaField) {
        nazwaField.setText(komponent.getNazwa());
        cenaField.setText(String.valueOf(komponent.getCena()));
        wagaField.setText(String.valueOf(komponent.getWaga()));
    }

    private void refresh() {
        if (samochod == null) {
            modelTextField.clear();
            nrRejTextField.clear();
            wagaSamochoduTextField.clear();
            predkoscTextField.clear();
            nazwaSkrzyniTextField.clear();
            cenaSkrzyniTextField.clear();
            wagaSkrzyniTextField.clear();
            biegTextField.clear();
            nazwaSilnikaTextField.clear();
            cenaSilnikaTextField.clear();
            wagaSilnikaTextField.clear();
            obrotyTextField.clear();
            nazwaSprzeglaTextField.clear();
            cenaSprzeglaTextField.clear();
            wagaSprzeglaTextField.clear();
            stanSprzeglaTextField.clear();
            carImageView.setVisible(false);
            return;
        }

        carImageView.setVisible(true);

        modelTextField.setText(samochod.getModel());
        nrRejTextField.setText(samochod.getNrRejestracyjny());
        wagaSamochoduTextField.setText(String.valueOf(samochod.getWaga()));
        predkoscTextField.setText(String.format("%.1f", samochod.getAktPredkosc()));

        SkrzyniaBiegow skrzynia = samochod.getSkrzyniaBiegow();
        odswiezKomponent(skrzynia, nazwaSkrzyniTextField, cenaSkrzyniTextField, wagaSkrzyniTextField);
        biegTextField.setText(String.valueOf(skrzynia.getAktualnyBieg()));

        Silnik silnik = samochod.getSilnik();
        odswiezKomponent(silnik, nazwaSilnikaTextField, cenaSilnikaTextField, wagaSilnikaTextField);
        obrotyTextField.setText(String.valueOf(silnik.getObroty()));

        Sprzeglo sprzeglo = skrzynia.getSprzeglo();
        odswiezKomponent(sprzeglo, nazwaSprzeglaTextField, cenaSprzeglaTextField, wagaSprzeglaTextField);
        stanSprzeglaTextField.setText(sprzeglo.isStanSprzegla() ? "Wciśnięte" : "Zwolnione");

        carImageView.setTranslateX(samochod.getAktPozycja().getX());
        carImageView.setTranslateY(samochod.getAktPozycja().getY());
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    @FXML
    private void onWlaczButton() {
        if (samochod == null) return;
        samochod.wlacz();
    }

    @FXML
    private void onWylaczButton() {
        if (samochod == null) return;
        samochod.wylacz();
    }

    @FXML
    private void onZwiekszBiegButton() {
        if (samochod == null) return;
        try {
            samochod.zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onZmniejszBiegButton() {
        if (samochod == null) return;
        try {
            samochod.zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onDodajGazuButton() {
        if (samochod == null) return;
        samochod.zwiekszObroty(500);
    }

    @FXML
    private void onUjmijGazuButton() {
        if (samochod == null) return;
        samochod.zmniejszObroty(500);
    }

    @FXML
    private void onWcisnijSprzegloButton() {
        if (samochod == null) return;
        samochod.wcisnijSprzeglo();
    }

    @FXML
    private void onZwolnijSprzegloButton() {
        if (samochod == null) return;
        samochod.zwolnijSprzeglo();
    }

    public void dodajSamochod(Samochod nowy) {
        samochody.add(nowy);
        carComboBox.getSelectionModel().select(nowy);
        ustawAktywny(nowy);
    }

    public boolean czyIstniejeNrRejestracyjny(String nrRej) {
        for (Samochod s : samochody) {
            if (s.getNrRejestracyjny().equalsIgnoreCase(nrRej)) {
                return true;
            }
        }
        return false;
    }

    @FXML
    private void onDodajSamochodButton() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("dodaj-samochod-view.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Dodaj nowy samochód");
        DodajSamochodController ctrl = loader.getController();
        ctrl.setMainController(this);
        stage.show();
    }

    @FXML
    private void onUsunSamochodButton() {
        if (samochod == null) return;
        samochody.remove(samochod);
        if (!samochody.isEmpty()) {
            carComboBox.getSelectionModel().selectFirst();
            ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
        } else {
            ustawAktywny(null);
        }
    }

    @FXML
    private void onJedzDoCeluButton() {
        if (samochod == null) return;
        double predkosc = samochod.getAktPredkosc();
        if (predkosc <= 0) {
            pokazBlad("Aby ruszyć, włącz samochód, wrzuć bieg (ze sprzęgłem) i zwolnij sprzęgło.");
            return;
        }
        samochod.jedzDo(new Pozycja(300, 200));
    }
}