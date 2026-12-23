package com.example.javafxcounter;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.application.ColorScheme;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class CounterController {
    private int counter = 0;

    @FXML private Label counterLabel;
    @FXML private TextField stepSizeField;
    @FXML private Label errorLabel;
    @FXML private VBox root;
    @FXML private ChoiceBox<String> themeChoiceBox;

    @FXML private void initialize(){
        stepSizeField.textProperty().addListener((observable, oldValue, newValue) -> {
            getStepSize();
        });
        Platform.getPreferences().colorSchemeProperty().addListener((obs, oldScheme, newScheme) -> {
            updateTheme();;
        });
        themeChoiceBox.getItems().addAll("System", "Light", "Dark");
        themeChoiceBox.setValue("System");
        themeChoiceBox.valueProperty().addListener((obs, oldVal, newVal) -> updateTheme());
        System.out.println("Start-Theme: " + Platform.getPreferences().getColorScheme());
        updateTheme();
        startLinuxThemeMonitor();
    }

    @FXML
    private void onPlusClick(){
        counter += getStepSize();
        updateLabel();
    }
    @FXML
    private void onMinusClick(){
        counter -= getStepSize();
        updateLabel();
    }
    @FXML
    private void onResetClick(){
        counter = 0;
        updateLabel();
    }

    @FXML
    private void updateLabel(){
        counterLabel.setText(String.valueOf(counter));
        counterLabel.getStyleClass().removeAll("positive", "negative");
        if (counter > 0){
            counterLabel.getStyleClass().add("positive");
        } else if (counter < 0) {
            counterLabel.getStyleClass().add("negative");
        }
    }

    @FXML
    private int getStepSize(){
        try {
            errorLabel.setText("");
            return Integer.parseInt(stepSizeField.getText());
        } catch (NumberFormatException e) {
            errorLabel.setText("Please enter a valid number");
            return 1;
        }
    }

    @FXML
    private void applyDarkMode(boolean isDark){
        if(isDark) {
            if(!root.getStyleClass().contains("dark")) {
                root.getStyleClass().add("dark");
            }
        }else{
            root.getStyleClass().remove("dark");
        }
    }

    @FXML
    private boolean isSystemDarkMode(){
        if (Platform.getPreferences().getColorScheme() == ColorScheme.DARK) return true;
        try{
            Process p = new ProcessBuilder("gsettings", "get", "org.gnome.desktop.interface", "color-scheme").start();
            String output = new String(p.getInputStream().readAllBytes());
            return output.contains("dark");
        } catch (Exception e) {
            return false;
        }
    }

    @FXML
    private void updateTheme(){
        if(themeChoiceBox.getValue().contains("Dark")){
            applyDarkMode(true);
        } else if (themeChoiceBox.getValue().contains("Light")) {
            applyDarkMode(false);
        } else {
            applyDarkMode(isSystemDarkMode());
        }
    }

    @FXML
    private void startLinuxThemeMonitor() {
        Thread monitorThread = new Thread(() -> {
            try {
                Process p = new ProcessBuilder("gsettings", "monitor", "org.gnome.desktop.interface", "color-scheme").start();
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                    while (reader.readLine() != null) {
                        Platform.runLater(() -> {
                            updateTheme();
                        });
                    }
                }
            } catch (Exception ignored) {
            }
        });
        monitorThread.setDaemon(true);
        monitorThread.start();
    }

}
