package org.example;

import java.awt.*;
import java.util.ArrayList;
import java.util.Scanner;

//TIP コードを<b>実行</b>するには、<shortcut actionId="Run"/> を押すか
// ガターの <icon src="AllIcons.Actions.Execute"/> アイコンをクリックします。
public class Main {
    static Scanner sc = new Scanner(System.in);
    static SongRepository songRepository = new SongRepository();
    public static void main(String[] args)
    {
        songRepository.init();
        while(true)
        {
            System.out.println("=== 曲リスト ===");
            System.out.println("1. 追加");
            System.out.println("2. 一覧");
            System.out.println("3. 検索");
            System.out.println("4. 削除");
            System.out.println("5. 更新");
            System.out.println("6. 再生");
            System.out.println("7. 終了");
            System.out.print("番号を入力してください :");
            int selectNum = readInt("それは番号ではありません。番号を入力してください。：");
            boolean isEnd = false;

            switch (selectNum)
            {
                case 1:
                    addSong();
                    break;
                case 2:
                    viewSongs();
                    break;
                case 3:
                    searchSongs();
                    break;
                case 4:
                    removeSong();
                    break;
                case 5:
                    updateSong();
                    break;
                case 6:
                    openSong();
                    break;
                case 7:
                    isEnd = true;
                    break;
                default:
                    System.out.println("そのような番号はないです。");
                    break;
            }

            if(isEnd)break;
        }






    }

    public static void addSong()
    {
        while(true)
        {

            System.out.print("曲名を入力: ");
            String songName = sc.nextLine();
            if(songName.equals("やめる"))break;


            System.out.print("アーティスト: ");
            String artistName = sc.nextLine();
            if(artistName.equals("やめる"))break;

            System.out.print("歌詞: ");
            String lyrics = sc.nextLine();
            if(lyrics.equals("やめる"))break;

            String url;
            while(true)
            {
                System.out.print("URL: ");
                url = sc.nextLine();

                if(url.startsWith("http://") || url.startsWith("https://") || url.equals("やめる"))
                {
                    break;
                }else
                {
                    System.out.println("それはＵＲＬではありません");
                }
            }
            if(url.equals("やめる"))break;
            Song newSong = new Song(songName,artistName,lyrics,url);

            songRepository.addSong(newSong);
            System.out.println();
        }
    }
    public static void viewSongs()
    {
        System.out.println("--- 曲一覧 ---");
        ArrayList<Song> songs = songRepository.getSongs();
        if(songs.isEmpty())
        {
            System.out.println("まだ登録されていません");
            return;
        }

        for(int i = 0;i < songs.size();++i)
        {
            System.out.println(i+1 + ".  "+ songs.get(i).getSongName() + " / " + songs.get(i).getArtistName() + " URL:" + songs.get(i).getUrl() + "歌詞 :" + songs.get(i).getLyrics());
        }
    }

    public static void searchSongs()
    {
        System.out.print("検索ワード: ");
        String searchWard = sc.nextLine();

        ArrayList<Song> songs = songRepository.searchSongs(searchWard);

        if(songs.isEmpty())
        {
            System.out.println("ヒットしませんでした。");
            return;
        }

        System.out.println("--- 検索結果 ---");
        for (int i = 0; i < songs.size(); ++i)
        {
            System.out.println(i + 1 + ".  " + songs.get(i).getSongName() + " / " + songs.get(i).getArtistName() +"  URL : " + songs.get(i).getUrl());
        }

    }

    public static void removeSong()
    {
        viewSongs();

        System.out.print("どの曲を消しますか？番号を入力してください: ");

        int selectNum = selectIndex("それは番号ではありません。番号を入力してください");
        if(selectNum < 0)return;
        ArrayList<Song> songs = songRepository.getSongs();
        Song song = songs.get(selectNum);

        int id = song.getId();

        String yOrN;
        while (true)
        {
            System.out.print("ほんとうに消してもいいですか？(y/n) :");
            yOrN = sc.nextLine();

            if(yOrN.equals("y") || yOrN.equals("n"))break;

            System.out.println("ｙかｎを入力してください");
        }

        if(yOrN.equals("y"))
        {
            songRepository.removeSong(id);
        }
        else if(yOrN.equals("n"))System.out.println("やめます。");
    }

    public static void updateSong()
    {
        viewSongs();

        System.out.print("どの曲を更新しますか？番号を入力してください: ");

        int selectNum = selectIndex("それは番号ではありません。番号を入力してください");
        if(selectNum < 0)return;
        ArrayList<Song> songs = songRepository.getSongs();
        Song song = songs.get(selectNum);

        int id = song.getId();

        System.out.println("何も入力せずにEnterを押した場合そのままになります。");
        System.out.print("曲名を入力(今: " + song.getSongName() + " ): ");
        String songName = sc.nextLine();
        if(songName.equals("やめる"))return;
        if(songName.isEmpty())songName = song.getSongName();

        System.out.print("アーティスト(今: " + song.getArtistName() + " ): ");
        String artistName = sc.nextLine();
        if(artistName.equals("やめる"))return;
        if(artistName.isEmpty())artistName = song.getArtistName();

        System.out.print("歌詞(今: " + song.getLyrics() + " ): ");
        String lyrics = sc.nextLine();
        if(lyrics.equals("やめる"))return;
        if(lyrics.isEmpty())lyrics = song.getLyrics();

        String url;
        while(true)
        {
            System.out.print("URL (今：　"+ song.getUrl() + "）: ");
            url = sc.nextLine();

            if(url.startsWith("http://") || url.startsWith("https://") || url.equals("やめる") || url.isEmpty())
            {
                break;
            }else
            {
                System.out.println("それはＵＲＬではありません");
            }
        }
        if(url.equals("やめる"))return;
        if(url.isEmpty())url = song.getUrl();

        songRepository.updateSong(id,songName,artistName,lyrics,url);
        songs = songRepository.getSongs();
    }

    public static void openSong()
    {
        viewSongs();
        System.out.print("どの曲を再生しますか？番号を入力してください: ");

        int selectNum = selectIndex("それは番号ではありません。番号を入力してください");
        if(selectNum < 0)return;

        ArrayList<Song> songs = songRepository.getSongs();
        Song song = songs.get(selectNum);
        String url = song.getUrl();

        songRepository.openSong(url);
    }

    public static int readInt(String message)
    {
        while(true)
        {
            try{
                return Integer.parseInt(sc.nextLine());

            }
            catch (NumberFormatException e)
            {
                System.out.print(message);
            }
        }
    }

    public static int selectIndex(String message)
    {
        int selectNum = readInt(message);
        selectNum--;
        ArrayList<Song> songs = songRepository.getSongs();
        if(selectNum >= songs.size())
        {
            System.out.println("そのような番号はないです。");
            return -1;
        }
        return selectNum;
    }
}