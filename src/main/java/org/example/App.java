package org.example;


import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.SelectionMode;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.StringJoiner;

public class App extends Application
{
    static SongRepository songRepository = new SongRepository();
    @Override
    public void start(Stage stage)
    {
        songRepository.init();
        ListView<Song> listView = new ListView<>();
        listView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        refreshList(listView);

        TextField songNameField = new TextField();
        songNameField.setPromptText("曲名");

        TextField artistNameField = new TextField();
        artistNameField.setPromptText("アーティスト名");

        TextField urlField = new TextField();
        urlField.setPromptText("URL");

        TextArea lyricsArea = new TextArea();
        lyricsArea.setPromptText("歌詞");

        TextField serchWardField = new TextField();
        serchWardField.setPromptText("検索");

        //追加
        Button addButton = new Button("追加");
        addButton(addButton,listView,songNameField,artistNameField,urlField,lyricsArea);

        //削除
        Button deleateButton = new Button("削除");
        deleteButton(deleateButton,listView);

        //更新
        selectSong(listView,songNameField,artistNameField,urlField,lyricsArea);
        Button updateButton = new Button("更新");
        updateButton(updateButton,listView,songNameField,artistNameField,urlField,lyricsArea);

        //検索
        serchWardSong(listView,serchWardField);

        //再生
        Button webViewButton = new Button("再生");
        webViewButton(webViewButton,listView,stage);

        VBox root = new VBox(listView,songNameField,artistNameField,urlField,lyricsArea,
                             addButton,deleateButton,updateButton,serchWardField,webViewButton);
        Scene scene = new Scene(root,400,600);

        stage.setScene(scene);
        stage.show();
    }

    public  static  void addButton(Button button,ListView<Song> listView,TextField songNameField,TextField artistNameField,TextField urlField,TextArea lyricsArea)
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

    public  static  void deleteButton(Button button,ListView<Song> listView)
    {
        button.setOnAction(event -> {
            Song selected = listView.getSelectionModel().getSelectedItem();

            if(selected == null)return;

            songRepository.removeSong(selected.getId());

            refreshList(listView);
        });
    }


    public static void selectSong(ListView<Song> listView,TextField songNameField,TextField artistNameField,TextField urlField, TextArea lyricsArea)
    {
           listView.getSelectionModel().selectedItemProperty().addListener((obs,oldSOng,newSong) ->
            {
                if(newSong == null)return;

                songNameField.setText(newSong.getSongName());
                artistNameField.setText(newSong.getArtistName());
                urlField.setText(newSong.getUrl());
                lyricsArea.setText(newSong.getLyrics());
            });
    }

    public static void updateButton(Button button,ListView<Song> listView,TextField songNameField,TextField artistNameField,TextField urlField, TextArea lyricsArea)
    {
        button.setOnAction(event -> {
            Song selected = listView.getSelectionModel().getSelectedItem();
            if(selected == null)
            {
                return;
            }


            songRepository.updateSong(selected.getId(),songNameField.getText(),artistNameField.getText(),lyricsArea.getText(),urlField.getText());
            refreshList(listView);
        });
    }

    public static void serchWardSong(ListView<Song> listView,TextField serchWardField)
    {
        serchWardField.textProperty().addListener((obs,oldText,newText) ->
        {
            if(serchWardField.getText().isEmpty())
            {
                refreshList(listView);
                return;
            }

            listView.getItems().clear();
            ArrayList<Song> songs = songRepository.searchSongs(serchWardField.getText());
            for (Song song : songs) {
                listView.getItems().add(song);
            }
        });
    }

    public static void webViewButton(Button button,ListView<Song> listView,Stage stage)
    {
        button.setOnAction(event -> {
            ObservableList<Song> selectedSongs = listView.getSelectionModel().getSelectedItems();
            String url = "https://www.youtube.com/watch_videos?video_ids=";
            StringJoiner videoIds = new StringJoiner(",");

            String[] markers = {"youtu.be/","?v=","&v=","/shorts/","/embed/","live/"};
            for(Song song : selectedSongs)
            {
                int startNum = -1;

                for(int i = 0;i < markers.length;++i)
                {
                    startNum = song.getUrl().indexOf(markers[i]);
                    if(startNum != -1)
                    {
                        startNum += markers[i].length();
                        break;
                    }
                }

                if(startNum == -1 || startNum + 11 > song.getUrl().length())
                {
                    continue;
                }

                String addUrl = song.getUrl().substring(startNum,startNum+11);
                videoIds.add(addUrl);
            }
            if(videoIds.length() == 0)
            {
                return;
            }

            url += videoIds.toString();
            System.out.println(url);
            songRepository.openSong(url);
        });
    }

    public static void refreshList(ListView<Song> listView)
    {
        listView.getItems().clear();

        ArrayList<Song> songs = songRepository.getSongs();
        for (Song song : songs) {
            listView.getItems().add(song);
        }
    }


}
