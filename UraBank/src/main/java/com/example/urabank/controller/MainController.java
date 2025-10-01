package com.example.urabank.controller;

import com.example.urabank.model.Banca;
import com.example.urabank.model.ContBancar;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class MainController {

    @FXML
    private TextField txtClientID;
    @FXML
    private PasswordField txtPIN;

    private Banca banca;
    private String filePath;

    public void initData(Banca banca, String filePath)
    {
        this.banca = banca;
        this.filePath = filePath;
    }

    @FXML

    private void handleLogin() {
        String clientID = txtClientID.getText();
        String pin = txtPIN.getText();

        if (clientID.isEmpty() || pin.isEmpty()) {
            showAlert("Autentificare esuata", "Date incorecte", Alert.AlertType.ERROR);
            return;
        }

        ContBancar cont = banca.autentificare(clientID, pin);
        if (cont != null) {
            openOperationsWindow(cont);
            closeWindow();

        } else {
            showAlert("Autentificare esuata!", "Date incorecte", Alert.AlertType.ERROR);
        }
    }

    @FXML

    private void handleRegister() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("RegisterWindow.fxml"));
            Parent root = loader.load();

            RegisterController controller = loader.getController();
            controller.initData(banca, filePath);

            Stage stage = new Stage();
            stage.setTitle("Inregistrare client nou");
            stage.setScene(new Scene(root, 400, 350));
            stage.show();

            closeWindow();
        } catch (IOException e) {
            showAlert("Eroare", "Nu s-a putut deschide fereastra!", Alert.AlertType.ERROR);
        }
    }

    private void openOperationsWindow(ContBancar cont) {
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("OperationsWindow.fxml"));
            Parent root = loader.load();

            OperationsController controller = loader.getController();
            controller.initData(cont, banca, filePath);
            Stage stage = new Stage();
            stage.setScene(new Scene(root, 800, 600));
            stage.setTitle("Operatiuni Bancare");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void closeWindow() {
        ((Stage) txtClientID.getScene().getWindow()).close();
    }
    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

