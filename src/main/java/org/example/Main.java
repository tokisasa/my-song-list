package org.example;

import java.util.ArrayList;
import java.util.Scanner;

//TIP コードを<b>実行</b>するには、<shortcut actionId="Run"/> を押すか
// ガターの <icon src="AllIcons.Actions.Execute"/> アイコンをクリックします。
public class Main {
    public static void main(String[] args) {
        ArrayList<Song> songs = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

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
        System.out.println("--- 曲一覧 ---");
        for(int i = 0;i < songs.size();++i)
        {
            System.out.println(i + ".  "+ songs.get(i).getSongName() + " / " + songs.get(i).getArtistName());
            System.out.println(songs.get(i).getUrl());
            System.out.println();
        }
    }
}