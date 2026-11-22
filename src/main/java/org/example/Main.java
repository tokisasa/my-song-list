package org.example;

import java.awt.*;
import java.io.IOException;
import java.awt.Desktop;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP コードを<b>実行</b>するには、<shortcut actionId="Run"/> を押すか
// ガターの <icon src="AllIcons.Actions.Execute"/> アイコンをクリックします。
public class Main {
    static ArrayList<Song> songs = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        loadSongs();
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

            songs.add(new Song(songName,artistName,url));

            System.out.println();
        }

        saveSongs();
    }

    public static void viewSongs()
    {

        System.out.println("--- 曲一覧 ---");
        if(songs.isEmpty())
        {
            System.out.println("まだ登録されていません");
            return;
        }

        for(int i = 0;i < songs.size();++i)
        {
            System.out.println(i+1 + ".  "+ songs.get(i).getSongName() + " / " + songs.get(i).getArtistName() + " URL:" + songs.get(i).getUrl());
        }
    }

    public static void searchSongs()
    {
        System.out.print("検索ワード: ");
        String searchWard = sc.nextLine();
        ArrayList<Integer> searchNums = new ArrayList<>();
        for(int i = 0;i < songs.size();++i)
        {
            boolean isContains = songs.get(i).getSongName().contains(searchWard) ||
                    songs.get(i).getArtistName().contains(searchWard) ||
                    songs.get(i).getUrl().contains(searchWard);

            if(isContains)searchNums.add(i);
        }

        if(searchNums.isEmpty())
        {
            System.out.println("見つかりませんでした");
        }
        else
        {
            System.out.println("--- 検索結果 ---");
            for (int i = 0; i < searchNums.size(); ++i)
            {
                System.out.println(i + 1 + ".  " + songs.get(searchNums.get(i)).getSongName() + " / " + songs.get(searchNums.get(i)).getArtistName());
                System.out.println(songs.get(searchNums.get(i)).getUrl());
                System.out.println();
            }
        }
    }

    public static void saveSongs()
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

    public static void loadSongs()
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

    public  static void removeSong()
    {
        viewSongs();

        System.out.print("どの曲を消しますか？番号を入力してください: ");

        int selectNum = selectIndex("それは数字ではありません。文字を入力してください。");
        if(selectNum < 0)return;

        songs.remove(selectNum);
        saveSongs();
    }

    public  static void updateSong()
    {
        viewSongs();

        System.out.print("どの曲を更新しますか？番号を入力してください: ");

        int selectNum = selectIndex("それは番号ではありません。番号を入力してください");
        if(selectNum < 0)return;

        System.out.println("何も入力せずにEnterを押した場合そのままになります。");
        System.out.print("曲名を入力(今: " + songs.get(selectNum).getSongName() + " ): ");
        String songName = sc.nextLine();
        if(songName.equals("やめる"))return;


        System.out.print("アーティスト(今: " + songs.get(selectNum).getArtistName() + " ): ");
        String artistName = sc.nextLine();
        if(artistName.equals("やめる"))return;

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
        if(url.equals("やめる"))return;

        if(!songName.isEmpty())songs.get(selectNum).SetSongName(songName);
        if(!artistName.isEmpty())songs.get(selectNum).SetArtistName(artistName);
        if(!url.isEmpty())songs.get(selectNum).SetUrl(url);
        saveSongs();
    }
    public  static void openSong()
    {
        viewSongs();
        System.out.print("どの曲を再生しますか？番号を入力してください: ");
        int selectNum = selectIndex("それは番号ではありません。番号を入力してください");
        if(selectNum < 0)return;

        try{
            Desktop.getDesktop().browse(URI.create(songs.get(selectNum).getUrl()));
        }
        catch (IOException | IllegalArgumentException e)
        {
            System.out.print("URLをひらけませんでした");
        }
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

        if(selectNum > songs.size())
        {
            System.out.println("そのような番号はないです。");
            return -1;
        }
        return selectNum;
    }
}