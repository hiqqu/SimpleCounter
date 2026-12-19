package com.example.javafxcounter;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class CounterController {
    private int counter = 0;

    @FXML private Label counterLabel;
    @FXML private TextField stepSizeField;
    @FXML private Label errorLabel;

    @FXML private void initialize(){
        stepSizeField.textProperty().addListener((observable, oldValue, newValue) -> {
            getStepSize();
        });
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
}
