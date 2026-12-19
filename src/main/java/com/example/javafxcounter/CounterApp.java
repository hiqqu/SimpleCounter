package com.example.javafxcounter;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.Objects;

public class CounterApp extends Application{

    private int counter = 0;

    @Override
    public void start(Stage primaryStage) throws Exception {
        VBox root = new VBox(15);
        HBox box = new HBox(15);
        HBox box2 = new HBox(15);

        Label label = new Label(counter + "");
        label.getStyleClass().add("label-big");
        Label stepSizeLabel = new Label("Step Size: ");
        Label errorLabel = new Label("");
        errorLabel.getStyleClass().add("negative");

        TextField stepSize = new TextField("1");
        stepSize.setMaxWidth(60);
        stepSize.getStyleClass().add("step-size");
        stepSize.textProperty().addListener((observable, oldValue, newValue) -> {
            getStepSize(stepSize, errorLabel);
        });

        Button plusButton = new Button("+");
        plusButton.setOnAction(event -> {
            counter += getStepSize(stepSize, errorLabel);
            updateLabel(label);
        });

        Button minusButton = new Button("-");
        minusButton.setOnAction(event -> {
            counter -= getStepSize(stepSize, errorLabel);
            updateLabel(label);
        });

        Button resetButton = new Button("Reset");
        resetButton.setOnAction(event -> {
            counter = 0;
            updateLabel(label);
        });

        Scene scene = new Scene(root, 300, 200);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("style.css")).toExternalForm());

        root.getChildren().addAll(label, box, box2, errorLabel);
        box.getChildren().addAll(minusButton, resetButton, plusButton);
        box2.getChildren().addAll(stepSizeLabel, stepSize);
        root.setAlignment(Pos.CENTER);
        box.setAlignment(Pos.CENTER);
        box2.setAlignment(Pos.CENTER);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Counter");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

    private void updateLabel(Label label){
        label.setText(String.valueOf(counter));
        label.getStyleClass().removeAll("positive", "negative");
        if (counter > 0){
            label.getStyleClass().add("positive");
        } else if (counter < 0) {
            label.getStyleClass().add("negative");
        }
    }

    private int getStepSize(TextField stepField, Label errorLabel){
        try {
            errorLabel.setText("");
            return Integer.parseInt(stepField.getText());
        } catch (NumberFormatException e) {
            errorLabel.setText("Please enter a valid number");
            return 1;
        }
    }
}