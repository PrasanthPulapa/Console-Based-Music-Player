package com;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		MusicPlayer player = new MusicPlayer();
		Scanner sc = new Scanner(System.in);
		int choice;
		
		do {
			System.out.println("---- Music Player Menu ----");
			System.out.println("1. Add New Song");
			System.out.println("2. Update Existing Song");
			System.out.println("3. Delete Song");
			System.out.println("4. Display All Songs");
			System.out.println("5. Create New Playlist");
			System.out.println("6. Add Song To Playlist");
			System.out.println("7. Display All Playlists");
			System.out.println("8. Display Songs in Playlist");
			System.out.println("9. Play Song in Playlist");
			System.out.println("10. Pause Song in Playlist");
			System.out.println("11. Stop Song in Playlist");
			System.out.println("12. Exit");
			System.out.print("Enter Your Choice: ");
			choice = sc.nextInt();
			sc.nextLine();
			
			switch(choice) {
			case 1:
				player.addsong();
				break;
			case 2:
				player.updateSong();
				break;
			case 3:
				player.deleteSong();
				break;
			case 4:
			    player.displayAllSongs();
			    break;
			case 5:
				player.createPlaylist();
				break;
			case 6:
				player.addSongToPlaylist();
				break;
			case 7:
				player.displayAllPlaylists();
				break;
			case 8:
				System.out.print("Enter Playlist Name: ");
				String plName = sc.nextLine();
				Playlist pl = player.getPlaylist(plName);
				if(pl != null) {
					pl.displaySongs();
				}
				else {
					System.out.println("Playlist not found.");
				}
				break;
			case 9:
				System.out.print("Enter Playlist Name: ");
				String playPl = sc.nextLine();
				System.out.print("Enter song title to play: ");
				String playTitle = sc.nextLine();
				Playlist p1 = player.getPlaylist(playPl);
				if(p1 != null) {
					p1.play(playTitle);
				}
				else {
					System.out.println("Playlist not found.");
				}
				break;
			case 10:
				System.out.print("Enter Playlist Name: ");
				String pauseP1 = sc.nextLine();
				System.out.print("Enter song title to pause: ");
				String pauseTitle = sc.nextLine();
				Playlist p2 = player.getPlaylist(pauseP1);
				if(p2 != null) {
					p2.pause(pauseTitle);
				}
				else {
					System.out.println("Playlist not found.");
				}
				break;
			case 11:
				System.out.print("Enter Playlist Name: ");
				String stopP1 = sc.nextLine();
				System.out.print("Enter song title to stop: ");
				String stopTitle = sc.nextLine();
				Playlist p3= player.getPlaylist(stopP1);
				if(p3 != null) {
					p3.stop(stopTitle);
				}
				else {
					System.out.println("Playlist not found.");
				}
				break;
			case 12:
				System.out.println("Exiting MusicPlayer. Goodbye!");
				break;
			default:
				System.out.println("Invalid choice. Try again.");
			}
		}
		while(choice != 12);
		sc.close();
	}
}
