package org.example;

import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class SongRepository {
    static ArrayList<Song> songs = new ArrayList<>();


    public void addSong(Song song)
    {
        songs.add(new Song(song.getSongName(),song.getArtistName(), song.getUrl()));
        saveSongs();
    }



    public ArrayList<Song> searchSongs(String searchWard)
    {
        ArrayList<Integer> searchNums = new ArrayList<>();
        for(int i = 0;i < songs.size();++i)
        {
            boolean isContains = songs.get(i).getSongName().contains(searchWard) ||
                    songs.get(i).getArtistName().contains(searchWard) ||
                    songs.get(i).getUrl().contains(searchWard);

            if(isContains)searchNums.add(i);
            System.out.println();
        }

        if(searchNums.isEmpty())
        {
            return new ArrayList<>();
        }
        else
        {
            ArrayList<Song> searchSongs = new ArrayList<>();
            for (int i = 0; i < searchNums.size(); ++i)
            {
                searchSongs.add(songs.get(searchNums.get(i)));
            }

            return searchSongs;
        }
    }

    public void saveSongs()
    {
        ArrayList<String> lines = new ArrayList<>();
        for (Song song : songs) {
            lines.add(song.getSongName() + "\t" + song.getArtistName() + "\t" + song.getUrl());
        }
        try {
            Files.write(Path.of("songs.txt"),lines);
        }
        catch (IOException e)
        {
            System.out.println("保存に失敗しました");
        }
    }

    public void loadSongs()
    {
        Path path = Path.of("songs.txt");

        if(!Files.exists(path))
        {
            return;
        }

        try {
            List<String> lines = Files.readAllLines(path);
            for(String line:lines)
            {
                String[] parts = line.split("\t");
                if(parts.length != 3)continue;

                songs.add(new Song(parts[0],parts[1],parts[2]));
            }
        }
        catch (IOException e)
        {
            System.out.println("保存に失敗しました");
        }
    }

    public  void removeSong(int selectNum)
    {
        songs.remove(selectNum);
        saveSongs();
    }

    public void updateSong(int selectNum,String songName,String artistName,String url)
    {
        if(!songName.isEmpty())songs.get(selectNum).SetSongName(songName);
        if(!artistName.isEmpty())songs.get(selectNum).SetArtistName(artistName);
        if(!url.isEmpty())songs.get(selectNum).SetUrl(url);
        saveSongs();
    }

    public void openSong(int selectNum)
    {
        try{
            Desktop.getDesktop().browse(URI.create(songs.get(selectNum).getUrl()));
        }
        catch (IOException | IllegalArgumentException e)
        {
            System.out.print("URLをひらけませんでした");
        }
    }


    public Song getSong(int selectNum)
    {
        return songs.get(selectNum);
    }
    public ArrayList<Song> getSongs()
    {
        return songs;
    }
}
