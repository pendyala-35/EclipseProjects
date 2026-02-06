package com.music.player;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Playlist.java
class Playlist implements Playable {
    private int playlistId;
    private String playlistName;
    private List<Song> songs;
    private Song currentlyPlayingSong; // To keep track of the playing song

    public Playlist(int playlistId, String playlistName) {
        this.playlistId = playlistId;
        this.playlistName = playlistName;
        this.songs = new ArrayList<>();
        this.currentlyPlayingSong = null;
    }

    public int getPlaylistId() {
        return playlistId;
    }

    public String getPlaylistName() {
        return playlistName;
    }

    public List<Song> getSongs() {
        return songs;
    }

    public void addSong(Song song) {
        this.songs.add(song);
        System.out.println("'" + song.getTitle() + "' added to playlist '" + playlistName + "'.");
    }

    public void removeSong(String title) {
        boolean removed = false;
        Iterator<Song> iterator = songs.iterator();
        while (iterator.hasNext()) {
            Song song = iterator.next();
            if (song.getTitle().equalsIgnoreCase(title)) {
                iterator.remove();
                removed = true;
                System.out.println("Song '" + title + "' removed from playlist '" + playlistName + "'.");
                if (currentlyPlayingSong != null && currentlyPlayingSong.getTitle().equalsIgnoreCase(title)) {
                    currentlyPlayingSong = null; // Stop playing if removed
                }
                break;
            }
        }
        if (!removed) {
            System.out.println("Song '" + title + "' not found in playlist '" + playlistName + "'.");
        }
    }

    public void removeSong(int songId) {
        boolean removed = false;
        Iterator<Song> iterator = songs.iterator();
        while (iterator.hasNext()) {
            Song song = iterator.next();
            if (song.getSongId() == songId) {
                iterator.remove();
                removed = true;
                System.out.println("Song ID " + songId + " removed from playlist '" + playlistName + "'.");
                if (currentlyPlayingSong != null && currentlyPlayingSong.getSongId() == songId) {
                    currentlyPlayingSong = null; // Stop playing if removed
                }
                break;
            }
        }
        if (!removed) {
            System.out.println("Song ID " + songId + " not found in playlist '" + playlistName + "'.");
        }
    }

    public void displaySongs() {
        if (songs.isEmpty()) {
            System.out.println("Playlist '" + playlistName + "' is empty.");
            return;
        }
        System.out.println("Songs in playlist '" + playlistName + "':");
        for (Song song : songs) {
            System.out.println("- " + song);
        }
    }

    private Song findSong(String title) {
        for (Song song : songs) {
            if (song.getTitle().equalsIgnoreCase(title)) {
                return song;
            }
        }
        return null;
    }

    private Song findSong(int songId) {
        for (Song song : songs) {
            if (song.getSongId() == songId) {
                return song;
            }
        }
        return null;
    }

    @Override
    public void play(String title) {
        Song songToPlay = findSong(title);
        if (songToPlay != null) {
            if (currentlyPlayingSong != null) {
                System.out.println("Stopping '" + currentlyPlayingSong.getTitle() + "' in '" + playlistName + "'.");
            }
            currentlyPlayingSong = songToPlay;
            System.out.println("Playing '" + songToPlay.getTitle() + "' from playlist '" + playlistName + "'.");
        } else {
            System.out.println("Song '" + title + "' not found in playlist '" + playlistName + "'. Cannot play.");
        }
    }

    @Override
    public void play(int songId) {
        Song songToPlay = findSong(songId);
        if (songToPlay != null) {
            if (currentlyPlayingSong != null) {
                System.out.println("Stopping '" + currentlyPlayingSong.getTitle() + "' in '" + playlistName + "'.");
            }
            currentlyPlayingSong = songToPlay;
            System.out.println("Playing '" + songToPlay.getTitle() + "' from playlist '" + playlistName + "'.");
        } else {
            System.out.println("Song ID " + songId + " not found in playlist '" + playlistName + "'. Cannot play.");
        }
    }

    @Override
    public void pause(String title) {
        if (currentlyPlayingSong != null && currentlyPlayingSong.getTitle().equalsIgnoreCase(title)) {
            System.out.println("Pausing '" + currentlyPlayingSong.getTitle() + "' in playlist '" + playlistName + "'.");
            // In a real player, you'd integrate with an audio library here
        } else {
            System.out.println("Song '" + title + "' is not currently playing or not found in playlist '" + playlistName + "'.");
        }
    }

    @Override
    public void pause(int songId) {
        if (currentlyPlayingSong != null && currentlyPlayingSong.getSongId() == songId) {
            System.out.println("Pausing '" + currentlyPlayingSong.getTitle() + "' in playlist '" + playlistName + "'.");
            // In a real player, you'd integrate with an audio library here
        } else {
            System.out.println("Song ID " + songId + " is not currently playing or not found in playlist '" + playlistName + "'.");
        }
    }

    @Override
    public void stop(String title) {
        if (currentlyPlayingSong != null && currentlyPlayingSong.getTitle().equalsIgnoreCase(title)) {
            System.out.println("Stopping '" + currentlyPlayingSong.getTitle() + "' in playlist '" + playlistName + "'.");
            currentlyPlayingSong = null; // Reset playing song
            // In a real player, you'd integrate with an audio library here
        } else {
            System.out.println("Song '" + title + "' is not currently playing or not found in playlist '" + playlistName + "'.");
        }
    }

    @Override
    public void stop(int songId) {
        if (currentlyPlayingSong != null && currentlyPlayingSong.getSongId() == songId) {
            System.out.println("Stopping '" + currentlyPlayingSong.getTitle() + "' in playlist '" + playlistName + "'.");
            currentlyPlayingSong = null; // Reset playing song
            // In a real player, you'd integrate with an audio library here
        } else {
            System.out.println("Song ID " + songId + " is not currently playing or not found in playlist '" + playlistName + "'.");
        }
    }

    @Override
    public String toString() {
        return "Playlist ID: " + playlistId + ", Name: " + playlistName + ", Songs: " + songs.size();
    }
}