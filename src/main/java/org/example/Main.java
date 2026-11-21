package org.example;

import java.io.IOException;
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

        LoadSong();
        while(true)
        {
            System.out.println("=== 曲リスト ===");
            System.out.println("1. 追加");
            System.out.println("2. 一覧");
            System.out.println("3. 検索");
            System.out.println("4. 削除");
            System.out.println("5. 終了");
            System.out.print("番号を入力してください :");
            int selectNum = 0;
            try{
                selectNum = Integer.parseInt(sc.nextLine());
            }
            catch (NumberFormatException e)
            {
                System.out.println();
                System.out.println("それは番号ではありません。");
                System.out.println();
                continue;
            }
            Boolean isEnd = false;

            switch (selectNum)
            {
                case 1:
                    AddSong();
                    break;
                case 2:
                    ViewSongs();
                    break;
                case 3:
                    SearchSong();
                    break;
                case 4:
                    RemoveSong();
                    break;
                case 5:
                    isEnd = true;
                    break;
                default:
                    System.out.println("そのような番号はないです。");
                    break;
            }

            if(isEnd)break;
        }






    }

    public static void AddSong()
    {
        while(true)
        {

            System.out.print("曲名を入力: ");
            String songName = sc.nextLine();
            if(songName.equals("やめる"))break;


            System.out.print("アーティスト: ");
            String artistName = sc.nextLine();
            if(artistName.equals("やめる"))break;

            System.out.print("URL: ");
            String url = sc.nextLine();
            if(url.equals("やめる"))break;


            songs.add(new Song(songName,artistName,url));

            System.out.println();
        }

        SaveSongs();
    }

    public static void ViewSongs()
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

    public static void SearchSong()
    {
        System.out.print("検索ワード: ");
        String searchWard = sc.nextLine();
        ArrayList<Integer> searchNums = new ArrayList<>();
        for(int i = 0;i < songs.size();++i)
        {
            Boolean isContains = songs.get(i).getSongName().contains(searchWard) ||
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

    public static void SaveSongs()
    {
        ArrayList<String> lines = new ArrayList<>();
        for(int i = 0;i < songs.size();++i)
        {
            lines.add(songs.get(i).getSongName() + "\t" + songs.get(i).getArtistName() + "\t" + songs.get(i).getArtistName());
        }
        try {
            Files.write(Path.of("songs.txt"),lines);
        }
        catch (IOException e)
        {
            System.out.println("保存に失敗しました");
        }
    }

    public static void LoadSong()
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

    public  static void RemoveSong()
    {
        ViewSongs();

        System.out.print("どの曲を消しますか？番号を入力してください: ");

        int selectNum = 0;
        while(true)
        {
            try{
                selectNum = Integer.parseInt(sc.nextLine());
                break;
            }
            catch (NumberFormatException e)
            {
                System.out.println("番号を入力してください。");
                continue;
            }
        }
        selectNum--;

        if(selectNum > songs.size())
        {
            System.out.println("そのような番号はないです。");
            return;
        }

        songs.remove(selectNum);
        SaveSongs();
    }
}