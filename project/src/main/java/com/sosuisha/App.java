package com.sosuisha;

import java.io.IOException;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class App extends Application {

  @Override
  public void start(Stage stage) throws IOException {
    var label = new Label("Hello, world!");
    label.setStyle("-fx-text-fill: green");

    var container = new AnchorPane(label);

    var scene = new Scene(container, 240, 160);

    stage.setScene(scene);
    stage.setTitle("My First App");
    stage.show();
  }

}
