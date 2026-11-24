package org.example;

public class Song {
    private int id;
    private String songName;
    private String artistName;
    private String lyrics;
    private String url;

    public Song(String songName,String artistName,String lyrics,String url)
    {
        this.songName = songName;
        this.artistName = artistName;
        this.lyrics = lyrics;
        this.url = url;
    }
    public Song(int id,String songName,String artistName,String lyrics,String url)
    {
        this.id = id;
        this.songName = songName;
        this.artistName = artistName;
        this.lyrics = lyrics;
        this.url = url;
    }

    public int getId()
    {
        return id;
    }
    public String getSongName()
    {
        return songName;
    }
    public String getArtistName()
    {
        return artistName;
    }
    public String getLyrics()
    {
        return lyrics;
    }
    public String getUrl()
    {
        return url;
    }
}
