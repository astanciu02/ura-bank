package com.example.urabank;

import com.example.urabank.controller.MainController;
import com.example.urabank.model.Banca;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {
    private static Banca banca;
    private static final String filePath = "accounts.json";

    @Override
    public void start(Stage stage) throws IOException {
        banca = new Banca();
        banca.loadFromFile(filePath);

        //INCARCARE INTERFATA
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("MainWindow.fxml"));
        Parent root = fxmlLoader.load();

        //trimitere referinta bancii la controller

        MainController controller = fxmlLoader.getController();
        controller.initData(banca, filePath);

        stage.setTitle("URA BANK - Autentificare!");
        stage.setScene(new Scene(root, 400, 350));
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}