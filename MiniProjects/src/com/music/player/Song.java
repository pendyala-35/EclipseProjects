package com.music.player;
class Song {
    private int songId;
    private String title;
    private String artist;
    private String duration; // e.g., "3:45"
    
    public Song() {
    	
    }

    public Song(int songId, String title, String artist, String duration) {
        this.songId = songId;
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }

    // Getters
    public int getSongId() {
        return songId;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getDuration() {
        return duration;
    }

    // Setters (optional, based on whether these can be updated)
    public void setTitle(String title) {
        this.title = title;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    @Override
    public String toString() {
        return "Song ID: " + songId + ", Title: " + title + ", Artist: " + artist + ", Duration: " + duration;
    }
}