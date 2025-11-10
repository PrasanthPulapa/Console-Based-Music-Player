package com;

import java.util.*;

public class MusicPlayer {
	
	private List<Song> allSongs;
	private List<Playlist> playlists;
	private Scanner sc;
	private Song newSong;
	
	public MusicPlayer() {
		allSongs = new ArrayList<>();
		playlists = new ArrayList<>();
		sc = new Scanner(System.in);
	}
	
	public void addsong() {
		System.out.print("Enter Song Id: ");
		int id = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter Song Title: ");
		String title = sc.nextLine();
		
		System.out.print("Enter Artist Name: ");
		String artist = sc.nextLine();
		
		System.out.print("Enter Duration(in minutes): ");
		double duration = sc.nextDouble();
		sc.nextLine();
		
		Song song = new Song(id, title, artist, duration);
		allSongs.add(song);
		System.out.println("Song added successfully.");
	}
	
	public void updateSong() {
		System.out.print("Enter the title of the song to update: ");
		String oldTitle = sc.nextLine();
		
		System.out.print("Enter New Song Id: ");
		int newId = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter New Title: ");
		String newTitle = sc.nextLine();
		
		System.out.print("Enter New Artist: ");
		String newArtist = sc.nextLine();
		
		System.out.print("Enter New Duration: ");
		double newDuration = sc.nextDouble();
		sc.nextLine();
		
		Song song = new Song(newId, newTitle, newArtist, newDuration);
		Song updatedSong = song;
		updateSong(oldTitle, updatedSong);
	}
	public void updateSong(String title, Song updatedSong) {
		for(Song song : allSongs) {
			if(song.getTitle().equalsIgnoreCase(title)) {
				song.setSongId(updatedSong.getSongId());
				song.setTitle(updatedSong.getTitle());
				song.setArtist(updatedSong.getArtist());
				song.setDuration(updatedSong.getDuration());
				System.out.println("Song updated: " + updatedSong.getTitle());
				return;
			}
		}
		System.out.println("Song not found: " + title);
	}
	
	public void deleteSong() {
		System.out.print("Enter the title of the song to delete: ");
		String title = sc.nextLine();
		
		boolean removed = false;

	    Iterator<Song> songIterator = allSongs.iterator();
	    while (songIterator.hasNext()) {
	        Song song = songIterator.next();
	        if (song.getTitle().equalsIgnoreCase(title)) {
	            songIterator.remove();
	            removed = true;

	            
	            for (Playlist playlist : playlists) {
	                playlist.removeSong(title);
	            }

	            break;
	        }
	    }

	    if (removed) {
	        System.out.println("Song deleted successfully.");
	    } else {
	        System.out.println("Song not found.");
	    }
	}
	
	public void displayAllSongs() {
		System.out.println("ALL Songs");
		if(allSongs.isEmpty()) {
			System.out.println("No songs available.");
		}
		else {
			for(Song song : allSongs) {
				System.out.println(song);
			}
		}
	}
	
	public void createPlaylist() {
		System.out.print("Enter Playlist Name: ");
		String name = sc.nextLine();
		Playlist playlist = new Playlist(playlists.size() + 1, name);
		playlists.add(playlist);
		System.out.println("Playlist Created.");
	}
	
	public void addSongToPlaylist() {
		System.out.print("Enter Playlist Name:");
		String playlistName = sc.nextLine();
		
		Playlist playlist = getPlaylist(playlistName);
		if(playlist == null) {
			System.out.println("Playlist not found.");
			return;
		}
		
		System.out.print("Enter song title to add: ");
		String title = sc.nextLine();
		for(Song song : allSongs) {
			if(song.getTitle().equalsIgnoreCase(title)) {
				playlist.addSong(song);
				return;
			}
		}
		System.out.println("Song not found in library.");
	}
	
	public void deletePlaylist() {
		System.out.print("Enter playlist name to delete: ");
		String name = sc.nextLine();
		boolean removed = playlists.removeIf(p -> p.getplaylistName().equalsIgnoreCase(name));
		if (removed) {
			System.out.println("Playlist deleted.");
		}
		else {
			System.out.println("Playlist not found.");
		}
	}
	
	public void playPlaylist() {
		System.out.print("Enter Playlist Name to play: ");
		String name = sc.nextLine();
		Playlist playlist = getPlaylist(name);
		if(playlist != null) {
			System.out.println("Playing playlist: " + name);
			for(Song song : playlist.getsongs()) {
				playlist.play(song.getSongId());
			}
		}
		else {
			System.out.println("Playlist not found.");
		}
	}
	
	public Playlist getPlaylist(String name) {
		for(Playlist p : playlists) {
			if(p.getplaylistName().equalsIgnoreCase(name)) {
				return p;
			}
		}
		return null;
	}
	
	public void displayAllPlaylists() {
		System.out.println(" All Playlists ");
		if(playlists.isEmpty()) {
			System.out.println("No playlists available.");
		}
		else {
			for(Playlist p : playlists) {
				System.out.println("ID: " + p.getplaylistId() + " | Name: " + p.getplaylistName());
			}
		}
	}
}
