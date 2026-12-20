package agh.po.symulatorgui;

import agh.po.symulator.Pozycja;
import agh.po.symulator.RodzajSilnika;
import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DodajSamochodController {

    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField maxSpeedTextField;
    @FXML private ComboBox<RodzajSilnika> engineComboBox;
    @FXML private ComboBox<Integer> gearsComboBox;
    @FXML private Button confirmButton;
    @FXML private Button cancelButton;

    private SamochodController mainController;

    @FXML
    public void initialize() {
        engineComboBox.getItems().addAll(RodzajSilnika.values());
        engineComboBox.getSelectionModel().selectFirst();

        gearsComboBox.getItems().addAll(5, 6);
        gearsComboBox.getSelectionModel().selectFirst();
    }

    public void setMainController(SamochodController mainController) {
        this.mainController = mainController;
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    @FXML
    private void onConfirmButton() {
        String model = modelTextField.getText().trim();
        if (model.isEmpty()) {
            pokazBlad("Podaj model samochodu.");
            return;
        }

        String nrRej = registrationTextField.getText().trim();
        if (nrRej.isEmpty()) {
            pokazBlad("Podaj numer rejestracyjny.");
            return;
        }

        if (mainController.czyIstniejeNrRejestracyjny(nrRej)) {
            pokazBlad("Samochód o takim numerze rejestracyjnym już istnieje.");
            return;
        }

        double predkoscMax;
        try {
            predkoscMax = Double.parseDouble(maxSpeedTextField.getText().trim());
        } catch (NumberFormatException e) {
            pokazBlad("Prędkość maksymalna musi być liczbą.");
            return;
        }
        if (predkoscMax <= 0) {
            pokazBlad("Prędkość maksymalna musi być większa od 0.");
            return;
        }

        Silnik silnik = engineComboBox.getValue().utworz();
        int biegi = gearsComboBox.getValue();
        Sprzeglo sprzeglo = new Sprzeglo("Sprzęgło standard", 750, 13, "Valeo", "S1", false);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(
                "Manualna " + biegi + "b",
                biegi == 6 ? 4000 : 2500,
                biegi == 6 ? 55 : 45,
                "ZF",
                "M" + biegi,
                0, biegi, 0, sprzeglo
        );

        Samochod nowy = new Samochod(nrRej, model, predkoscMax, silnik, skrzynia, new Pozycja(0, 0));
        mainController.dodajSamochod(nowy);

        ((Stage) confirmButton.getScene().getWindow()).close();
    }

    @FXML
    private void onCancelButton() {
        ((Stage) cancelButton.getScene().getWindow()).close();
    }
}
