package org.example;


import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;

public class App extends Application
{
    @Override
    public void start(Stage stage)
    {
        Label lavel = new Label("曲のリスト");
        Scene scene = new Scene(lavel,400,300);

        stage.setScene(scene);
        stage.show();
    }
}
