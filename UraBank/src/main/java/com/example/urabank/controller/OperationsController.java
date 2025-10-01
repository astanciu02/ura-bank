package com.example.urabank.controller;

import com.example.urabank.model.Banca;
import com.example.urabank.model.ContBancar;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.w3c.dom.Text;


public class OperationsController {

    @FXML
    private TextField txtDepositAmount;
    @FXML
    private TextField txtWithdrawAmount;
    @FXML
    private TextField txtTransferAmount;
    @FXML
    private TextField txtDestinationAccount;
    @FXML
    private TextField txtTransferDescription;
    @FXML
    private Label lblSavingsBalance;
    @FXML
    private Label lblSavingsAmount;

    private ContBancar currentAccount;
    private Banca banca;
    private String filePath;

    public void initData(ContBancar account, Banca banca, String filePath) {
        this.currentAccount = account;
        this.banca = banca;
        this.filePath = filePath;
        updateUI();
    }

    @FXML
    private void handleDeposit() {
        try {
            double amount = Double.parseDouble(txtDepositAmount.getText());
            currentAccount.deposit(amount);
            banca.saveToFile(filePath);
            updateUI();
            showAlert("Succes", "Depunere reusita", Alert.AlertType.INFORMATION);
        } catch (Exception e) {
            showAlert("Eroare", "Suma invalida", Alert.AlertType.ERROR);
        }
    }
    ///  alte metode
    @FXML
    private void handleWithdraw() {

    }
    @FXML
    private void handleTransfer() {
    }

    @FXML
    private void handleSavingsWithdraw() {

    }

    @FXML
    private void handleSavingsDeposit() {

    }

    private void updateUI() {
        lblSavingsBalance.setText(String.format("%.2f RON", currentAccount.getSavingsBalance()));
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
