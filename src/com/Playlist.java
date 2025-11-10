package com;

import java.util.*;

public class Playlist implements Playable {
	
	private int playlistId;
	private String playlistName;
	private List<Song> songs;
	
	public Playlist(int playlistId, String playlistName) {
		this.playlistId = playlistId;
		this.playlistName = playlistName;
		this.songs = new ArrayList<>();
	}
	public int getplaylistId() {
		return playlistId;
	}
	public String getplaylistName() {
		return playlistName;
	}
	public List<Song> getsongs() {
		return songs;
	}
	public void addSong(Song song) {
		songs.add(song);
		System.out.println("Added: " + song.getTitle());
	}
	
	public void removeSong(String title) {
		Iterator<Song> iterator = songs.iterator();
	    while (iterator.hasNext()) {
	        Song song = iterator.next();
	        if (song.getTitle().equalsIgnoreCase(title)) {
	            iterator.remove();
	        }
	    }
	}
	
	public void removeSong(int songId) {
		boolean removed = songs.removeIf(song -> song.getSongId() == songId);
		if(removed) {
			System.out.println("Removed Song with Id: " + songId);
		}
		else {
			System.out.println("Song with Id " + songId + " not found.");
		}
	}
	
	public void displaySongs() {
		System.out.println("Playlist: " + playlistName);
		if(songs.isEmpty()) {
			System.out.println("No songs in the PlayList.");
		}
		else {
			for(Song song: songs) {
				System.out.println(song);
			}
		}
	}
	
	@Override
	public void play(String title) {
		for(Song song : songs) {
			if(song.getTitle().equalsIgnoreCase(title)) {
				System.out.println("Playing: " + song);
				return;
			}
		}
		System.out.println("Song " + title + " not found in the Playlist.");
	}
	@Override
	public void play(int songId) {
		for(Song song : songs) {
			if(song.getSongId() == songId) {
				System.out.println("Playing: " + song);
				return;
			}
		}
		System.out.println("Song with Id " + songId + " not found in the Playlist.");
	}
	@Override
	public void pause(String title) {
		System.out.println("Paused: " + title);
	}
	@Override
	public void pause(int songId) {
		System.out.println("Paused song with Id: " + songId);
	}
	@Override
	public void stop(String title) {
		System.out.println("Stopped: " + title);
	}
	@Override
	public void stop(int songId) {
		System.out.println("Stopped song with Id: " + songId);
	}
}
