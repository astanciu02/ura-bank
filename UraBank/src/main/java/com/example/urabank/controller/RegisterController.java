package com.example.urabank.controller;

import com.example.urabank.model.Banca;
import com.example.urabank.model.ContBancar;
import com.example.urabank.model.Client;
import com.example.urabank.model.Person;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class RegisterController {

    @FXML private TextField txtfirstName;
    @FXML private TextField txtlastName;
    @FXML private TextField txtClientID;
    @FXML private PasswordField txtPIN;
    @FXML private TextField txtInitialDeposit;

    private Banca banca;
    private String filePath;


    public void initData(Banca banca, String filePath) {

        this.banca = banca;
        this.filePath = filePath;

    }

    @FXML

    private void handleRegister() {
        try {
            //validare
            if (txtPIN.getText().length() != 4) {
                showAlert("Eroare", "Pinul trebuie sa aiba 4 cifre!", Alert.AlertType.ERROR);
                return;
            }

            //creare cont

            Person person = new Person(txtfirstName.getText(), txtlastName.getText());
            Client client = new Client(txtfirstName.getText(), txtlastName.getText(), txtClientID.getText());

            double initialDeposit = Double.parseDouble(txtInitialDeposit.getText());

            ContBancar account = new ContBancar(
                    client,
                    banca.generateCardNumber(),
                    txtPIN.getText(),
                    person,
                    initialDeposit
            );
            //adaugare si salvare
            banca.addAccount(account);
            banca.saveToFile(filePath);

            showAlert("Succes", "Cont creat cu succes!", Alert.AlertType.INFORMATION);
            closeWindow();
        } catch (NumberFormatException e) {
            showAlert("Eroare" , "Suma invalida" , Alert.AlertType.ERROR);
        }
    }

    private void closeWindow() {
        ((javafx.stage.Stage) txtClientID.getScene().getWindow()).close();
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
