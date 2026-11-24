package org.example;

import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.sql.*;
import java.util.ArrayList;


public class SongRepository {
    public void addSong(Song song)
    {
        String sql = "INSERT INTO songs (song_name, artist_name, lyrics, url) VALUES (?, ?, ?, ?)";

        try(Connection conn = DriverManager.getConnection("jdbc:sqlite:songs.db");
            PreparedStatement ps = conn.prepareStatement(sql))
        {
            ps.setString(1,song.getSongName());
            ps.setString(2,song.getArtistName());
            ps.setString(3,song.getLyrics());
            ps.setString(4,song.getUrl());
            ps.executeUpdate();
        }
        catch (SQLException e)
        {
            System.out.print("DBの追加に失敗しました。" + e.getMessage());
        }
    }



    public ArrayList<Song> searchSongs(String searchWard)
    {
        ArrayList<Song> result = new ArrayList<>();

        String sql = "SELECT id, song_name,artist_name, lyrics, url FROM songs " +
                     "WHERE song_name LIKE ? OR artist_name LIKE ? OR lyrics LIKE ? OR url LIKE ?";

        try(Connection conn = DriverManager.getConnection("jdbc:sqlite:songs.db");
            PreparedStatement ps = conn.prepareStatement(sql))
        {
            String word = "%" + searchWard + "%";
            ps.setString(1,word);
            ps.setString(2,word);
            ps.setString(3,word);
            ps.setString(4,word);

            ResultSet rs =  ps.executeQuery();
            while(rs.next())
            {
                int id = rs.getInt("id");
                String songName = rs.getString("song_name");
                String artistName = rs.getString("artist_name");
                String lyrics = rs.getString("lyrics");
                String url =  rs.getString("url");

                result.add(new Song(id,songName,artistName,lyrics,url));
            }
        }
        catch (SQLException e) {
            System.out.println("検索に失敗しました。" + e.getMessage());
        }

        return result;
    }

    public  void removeSong(int id)
    {
        String sql = "DELETE FROM songs WHERE id = ?";

        try(Connection conn = DriverManager.getConnection("jdbc:sqlite:songs.db");
            PreparedStatement ps = conn.prepareStatement(sql))
        {
            ps.setInt(1,id);
            ps.executeUpdate();
        }
        catch (SQLException e)
        {
            System.out.println("削除に失敗しました。" + e.getMessage());
        }
    }

    public void updateSong(int id,String songName,String artistName,String lyrics,String url)
    {

        String sql = "UPDATE songs SET song_name = ?,artist_name = ?,lyrics = ?,url = ? WHERE id = ?";

        try(Connection conn = DriverManager.getConnection("jdbc:sqlite:songs.db");
            PreparedStatement ps = conn.prepareStatement(sql))
        {
            ps.setString(1,songName);
            ps.setString(2,artistName);
            ps.setString(3,lyrics);
            ps.setString(4,url);
            ps.setInt(5,id);
            ps.executeUpdate();
        }
        catch (SQLException e)
        {
            System.out.println("更新に失敗しました。" + e.getMessage());
        }
    }

public void openSong(String url)
    {
        try{
            Desktop.getDesktop().browse(URI.create(url));
        }
        catch (IOException | IllegalArgumentException e)
        {
            System.out.print("URLをひらけませんでした");
       }
 }

    public ArrayList<Song> getSongs()
    {
        ArrayList<Song> result = new ArrayList<>();
        String sql = "SELECT id,song_name,artist_name,lyrics,url FROM songs";

        try(Connection conn = DriverManager.getConnection("jdbc:sqlite:songs.db");
            Statement stmt = conn.createStatement())
        {
            ResultSet rs =  stmt.executeQuery(sql);
            while(rs.next())
            {
                int id = rs.getInt("id");
                String songName = rs.getString("song_name");
                String artistName = rs.getString("artist_name");
                String lyrics = rs.getString("lyrics");
                String url =  rs.getString("url");

                result.add(new Song(id,songName,artistName,lyrics,url));
            }
        }
        catch (SQLException e)
        {
            System.out.print("DBの取得に失敗しました。" + e.getMessage());
        }

        return result;
    }

    public void init()
    {
        String sql = """
                    CREATE TABLE IF NOT EXISTS songs(
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        song_name TEXT,
                        artist_name TEXT,
                        lyrics TEXT,
                        url TEXT
                    )""";
        try(Connection conn = DriverManager.getConnection("jdbc:sqlite:songs.db");
            Statement stmt = conn.createStatement())
        {
            stmt.execute(sql);
        }
        catch (SQLException e)
        {
            System.out.print("DBの準備に失敗しました。" + e.getMessage());
        }
    }
}


