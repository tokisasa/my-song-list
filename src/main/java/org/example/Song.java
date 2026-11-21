package org.example;

public class Song {
    private String songName;
    private String artistName;
    private String url;

    public Song(String songName,String artistName,String url)
    {
        this.songName = songName;
        this.artistName = artistName;
        this.url = url;
    }

    public void SetSongName(String songName)
    {
            this.songName = songName;
    }

    public void SetArtistName(String artistName)
    {
        this.artistName = artistName;
    }

    public void SetUrl(String url)
    {
        this.url = url;
    }

    public String getSongName()
    {
        return songName;
    }
    public String getArtistName()
    {
        return artistName;
    }
    public String getUrl()
    {
        return url;
    }
}
