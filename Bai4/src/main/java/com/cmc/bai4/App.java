package com.cmc.bai4;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {

        // ô nhập Celsius
        TextField celsiusField = new TextField();
        celsiusField.setPromptText("Enter Celsius");

        // nút convert
        Button convertButton = new Button("Convert");

        // label kết quả
        Label resultLabel = new Label("Result");

        // sự kiện khi bấm nút
        convertButton.setOnAction(e -> {

            double c = Double.parseDouble(celsiusField.getText());
            double f = c * 9 / 5 + 32;

            resultLabel.setText("Fahrenheit: " + f);
        });

        VBox root = new VBox(10);
        root.getChildren().addAll(celsiusField, convertButton, resultLabel);

        Scene scene = new Scene(root, 300, 200);

        stage.setTitle("Temperature Converter");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}