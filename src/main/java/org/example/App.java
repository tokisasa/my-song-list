package org.example;


import javafx.application.Application;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.Scene;

import java.util.ArrayList;

public class App extends Application
{
    static SongRepository songRepository = new SongRepository();
    @Override
    public void start(Stage stage)
    {
        songRepository.init();
        ListView<Song> listView = new ListView<>();
        refreshList(listView);

        TextField songNameField = new TextField();
        songNameField.setPromptText("曲名");

        TextField artistNameField = new TextField();
        artistNameField.setPromptText("アーティスト名");

        TextField urlField = new TextField();
        urlField.setPromptText("URL");

        TextArea lyricsArea = new TextArea();
        lyricsArea.setPromptText("歌詞");

        //追加
        Button addButton = new Button("追加");
        addButton(addButton,listView,songNameField,artistNameField,urlField,lyricsArea);

        //削除
        Button deleateButton = new Button("削除");
        deleteButton(deleateButton,listView,songNameField,artistNameField,urlField,lyricsArea);

        VBox root = new VBox(listView,songNameField,artistNameField,urlField,lyricsArea,addButton,deleateButton);
        Scene scene = new Scene(root,400,300);

        stage.setScene(scene);
        stage.show();
    }

    public  static  void addButton(Button button,ListView<Song> listView,TextField songNameField,TextField artistNameField,TextField urlField, TextArea lyricsArea)
    {
        button.setOnAction(event -> {
            if(songNameField.getText().isEmpty() || artistNameField.getText().isEmpty() || lyricsArea.getText().isEmpty() || urlField.getText().isEmpty())
            {
                return;
            }

            Song newSong = new Song(songNameField.getText(),artistNameField.getText(),lyricsArea.getText(),urlField.getText());
            songRepository.addSong(newSong);

            songNameField.clear();
            artistNameField.clear();
            urlField.clear();
            lyricsArea.clear();

            refreshList(listView);
        });
    }

    public  static  void deleteButton(Button button,ListView<Song> listView,TextField songNameField,TextField artistNameField,TextField urlField, TextArea lyricsArea)
    {
        button.setOnAction(event -> {
            Song selected = listView.getSelectionModel().getSelectedItem();

            if(selected == null)return;

            songRepository.removeSong(selected.getId());

            refreshList(listView);
        });
    }

    public static void refreshList(ListView<Song> listView)
    {
        listView.getItems().clear();

        ArrayList<Song> songs = songRepository.getSongs();
        for(int i = 0;i < songs.size();++i)
        {
            listView.getItems().add(songs.get(i));
        }
    }


}
