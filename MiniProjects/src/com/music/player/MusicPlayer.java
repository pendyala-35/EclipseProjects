package com.music.player;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional; // For cleaner null checks

// MusicPlayer.java
class MusicPlayer {
    private List<Song> allSongs;
    private List<Playlist> playlists;
    private int nextSongId = 1; // Auto-incrementing ID for songs
    private int nextPlaylistId = 1; // Auto-incrementing ID for playlists

    public MusicPlayer() {
        this.allSongs = new ArrayList<>();
        this.playlists = new ArrayList<>();
    }

    // --- Song Management ---

    public void addSong(String title, String artist, String duration) {
        Song newSong = new Song(nextSongId++, title, artist, duration);
        allSongs.add(newSong);
        System.out.println("Song '" + title + "' added to library with ID " + newSong.getSongId() + ".");
    }

    public void updateSong(String oldTitle, Song updatedSong) {
        boolean found = false;
        for (int i = 0; i < allSongs.size(); i++) {
            if (allSongs.get(i).getTitle().equalsIgnoreCase(oldTitle)) {
                // Keep the original songId, only update details
                Song originalSong = allSongs.get(i);
                originalSong.setTitle(updatedSong.getTitle());
                originalSong.setArtist(updatedSong.getArtist());
                originalSong.setDuration(updatedSong.getDuration());
                System.out.println("Song '" + oldTitle + "' updated successfully to '" + updatedSong.getTitle() + "'.");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Song '" + oldTitle + "' not found in library.");
        }
    }

    public void deleteSong(String title) {
        boolean removed = false;
        Iterator<Song> songIterator = allSongs.iterator();
        while (songIterator.hasNext()) {
            Song song = songIterator.next();
            if (song.getTitle().equalsIgnoreCase(title)) {
                songIterator.remove();
                removed = true;
                System.out.println("Song '" + title + "' deleted from library.");
                // Also remove from all playlists
                for (Playlist playlist : playlists) {
                    playlist.removeSong(song.getTitle()); // Use playlist's remove method
                }
                break;
            }
        }
        if (!removed) {
            System.out.println("Song '" + title + "' not found in library.");
        }
    }

    public void displayAllSongs() {
        if (allSongs.isEmpty()) {
            System.out.println("No songs in the library.");
            return;
        }
        System.out.println("\n--- All Songs in Library ---");
        for (Song song : allSongs) {
            System.out.println(song);
        }
        System.out.println("----------------------------");
    }

    // Helper to find a song by title or ID (used internally)
    public Optional<Song> getSongByTitle(String title) {
        return allSongs.stream()
                       .filter(s -> s.getTitle().equalsIgnoreCase(title))
                       .findFirst();
    }

    public Optional<Song> getSongById(int songId) {
        return allSongs.stream()
                       .filter(s -> s.getSongId() == songId)
                       .findFirst();
    }

    // --- Playlist Management ---

    public void createPlaylist(String playlistName) {
        // Check if playlist name already exists
        if (getPlaylist(playlistName).isPresent()) {
            System.out.println("Playlist with name '" + playlistName + "' already exists. Please choose a different name.");
            return;
        }
        Playlist newPlaylist = new Playlist(nextPlaylistId++, playlistName);
        playlists.add(newPlaylist);
        System.out.println("Playlist '" + playlistName + "' created with ID " + newPlaylist.getPlaylistId() + ".");
    }

    public void addSongToPlaylist(String playlistName, String songTitle) {
        Optional<Playlist> playlistOpt = getPlaylist(playlistName);
        Optional<Song> songOpt = getSongByTitle(songTitle);

        if (playlistOpt.isPresent() && songOpt.isPresent()) {
            playlistOpt.get().addSong(songOpt.get());
        } else {
            System.out.println("Could not add song. Playlist '" + playlistName + "' or Song '" + songTitle + "' not found.");
        }
    }

    public void deletePlaylist(String playlistName) {
        boolean removed = false;
        Iterator<Playlist> playlistIterator = playlists.iterator();
        while (playlistIterator.hasNext()) {
            Playlist playlist = playlistIterator.next();
            if (playlist.getPlaylistName().equalsIgnoreCase(playlistName)) {
                playlistIterator.remove();
                removed = true;
                System.out.println("Playlist '" + playlistName + "' deleted.");
                break;
            }
        }
        if (!removed) {
            System.out.println("Playlist '" + playlistName + "' not found.");
        }
    }

    public Optional<Playlist> getPlaylist(String playlistName) {
        return playlists.stream()
                        .filter(p -> p.getPlaylistName().equalsIgnoreCase(playlistName))
                        .findFirst();
    }

    public void displayAllPlaylists() {
        if (playlists.isEmpty()) {
            System.out.println("No playlists available.");
            return;
        }
        System.out.println("\n--- All Playlists ---");
        for (Playlist playlist : playlists) {
            System.out.println(playlist);
        }
        System.out.println("---------------------");
    }

    // Delegates to Playlist's displaySongs method
    public void displaySongsInPlaylist(String playlistName) {
        Optional<Playlist> playlistOpt = getPlaylist(playlistName);
        if (playlistOpt.isPresent()) {
            playlistOpt.get().displaySongs();
        } else {
            System.out.println("Playlist '" + playlistName + "' not found.");
        }
    }

    // Delegates to Playlist's play/pause/stop methods
    public void playSongInPlaylist(String playlistName, String songTitle) {
        Optional<Playlist> playlistOpt = getPlaylist(playlistName);
        if (playlistOpt.isPresent()) {
            playlistOpt.get().play(songTitle);
        } else {
            System.out.println("Playlist '" + playlistName + "' not found.");
        }
    }

    public void pauseSongInPlaylist(String playlistName, String songTitle) {
        Optional<Playlist> playlistOpt = getPlaylist(playlistName);
        if (playlistOpt.isPresent()) {
            playlistOpt.get().pause(songTitle);
        } else {
            System.out.println("Playlist '" + playlistName + "' not found.");
        }
    }

    public void stopSongInPlaylist(String playlistName, String songTitle) {
        Optional<Playlist> playlistOpt = getPlaylist(playlistName);
        if (playlistOpt.isPresent()) {
            playlistOpt.get().stop(songTitle);
        } else {
            System.out.println("Playlist '" + playlistName + "' not found.");
        }
    }
}