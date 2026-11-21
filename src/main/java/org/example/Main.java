package org.example;

import java.util.ArrayList;
import java.util.Scanner;

//TIP コードを<b>実行</b>するには、<shortcut actionId="Run"/> を押すか
// ガターの <icon src="AllIcons.Actions.Execute"/> アイコンをクリックします。
public class Main {
    static ArrayList<Song> songs = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        while(true)
        {
            System.out.println("=== 曲リスト ===");
            System.out.println("1. 追加");
            System.out.println("2. 一覧");
            System.out.println("3. 検索");
            System.out.println("4. 終了");
            System.out.print("番号を入力してください :");
            int selectNum = Integer.parseInt(sc.nextLine());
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
                    isEnd = true;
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
}