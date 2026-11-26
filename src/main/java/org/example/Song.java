package org.example;

public class Song {
    private int id;
    private final String songName;
    private final String artistName;
    private final String lyrics;
    private final String url;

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

    @Override
    public String toString()
    {
        return  songName + " / " + artistName + " URL:" + url;
    }
}
