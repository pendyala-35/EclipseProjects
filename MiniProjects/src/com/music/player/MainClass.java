package com.music.player;

import java.util.InputMismatchException;
import java.util.Scanner;


public class MainClass {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MusicPlayer musicPlayer = new MusicPlayer();
        int choice;

        // Add some initial data for testing
        musicPlayer.addSong("Song A", "Artist 1", "3:00");
        musicPlayer.addSong("Song B", "Artist 2", "4:15");
        musicPlayer.addSong("Song C", "Artist 1", "2:30");
        musicPlayer.createPlaylist("My Favorites");
        musicPlayer.addSongToPlaylist("My Favorites", "Song A");
        musicPlayer.addSongToPlaylist("My Favorites", "Song B");

        do {
            displayMenu();
            System.out.print("Enter your choice: ");
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1: // Add New Song
                        System.out.print("Enter song title: ");
                        String title = scanner.nextLine();
                        System.out.print("Enter artist: ");
                        String artist = scanner.nextLine();
                        System.out.print("Enter duration (e.g., 3:45): ");
                        String duration = scanner.nextLine();
                        musicPlayer.addSong(title, artist, duration);
                        break;
                    case 2: // Update Existing Song
                        System.out.print("Enter title of song to update: ");
                        String oldTitle = scanner.nextLine();
                        if (musicPlayer.getSongByTitle(oldTitle).isPresent()) {
                            System.out.print("Enter new title: ");
                            String newTitle = scanner.nextLine();
                            System.out.print("Enter new artist: ");
                            String newArtist = scanner.nextLine();
                            System.out.print("Enter new duration: ");
                            String newDuration = scanner.nextLine();
                            Song updatedSong = new Song(0, newTitle, newArtist, newDuration); // ID is not used for update
                            musicPlayer.updateSong(oldTitle, updatedSong);
                        } else {
                            System.out.println("Song '" + oldTitle + "' not found.");
                        }
                        break;
                    case 3: // Delete Song
                        System.out.print("Enter title of song to delete: ");
                        String songToDelete = scanner.nextLine();
                        musicPlayer.deleteSong(songToDelete);
                        break;
                    case 4: // Display All Songs
                        musicPlayer.displayAllSongs();
                        break;
                    case 5: // Create New Playlist
                        System.out.print("Enter playlist name: ");
                        String playlistName = scanner.nextLine();
                        musicPlayer.createPlaylist(playlistName);
                        break;
                    case 6: // Add Song to Playlist
                        System.out.print("Enter playlist name to add song to: ");
                        String playlistToAddSongTo = scanner.nextLine();
                        System.out.print("Enter song title to add: ");
                        String songTitleToAdd = scanner.nextLine();
                        musicPlayer.addSongToPlaylist(playlistToAddSongTo, songTitleToAdd);
                        break;
                    case 7: // Display All Playlists
                        musicPlayer.displayAllPlaylists();
                        break;
                    case 8: // Display Songs in Playlist
                        System.out.print("Enter playlist name to display songs from: ");
                        String playlistToDisplay = scanner.nextLine();
                        musicPlayer.displaySongsInPlaylist(playlistToDisplay);
                        break;
                    case 9: // Play Song in Playlist
                        System.out.print("Enter playlist name: ");
                        String playlistToPlayFrom = scanner.nextLine();
                        System.out.print("Enter song title to play: ");
                        String songToPlay = scanner.nextLine();
                        musicPlayer.playSongInPlaylist(playlistToPlayFrom, songToPlay);
                        break;
                    case 10: // Pause Song in Playlist
                        System.out.print("Enter playlist name: ");
                        String playlistToPauseFrom = scanner.nextLine();
                        System.out.print("Enter song title to pause: ");
                        String songToPause = scanner.nextLine();
                        musicPlayer.pauseSongInPlaylist(playlistToPauseFrom, songToPause);
                        break;
                    case 11: // Stop Song in Playlist
                        System.out.print("Enter playlist name: ");
                        String playlistToStopFrom = scanner.nextLine();
                        System.out.print("Enter song title to stop: ");
                        String songToStop = scanner.nextLine();
                        musicPlayer.stopSongInPlaylist(playlistToStopFrom, songToStop);
                        break;
                    case 12: // Exit
                        System.out.println("Exiting Music Player. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Consume the invalid input
                choice = 0; // Set choice to 0 to re-enter loop
            }
            System.out.println(); // Add a newline for better readability
        } while (choice != 12);

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("MUSIC PLAYER MENU");
        System.out.println("1. Add New Song");
        System.out.println("2. Update Existing Song");
        System.out.println("3. Delete Song");
        System.out.println("4. Display All Songs");
        System.out.println("5. Create New Playlist");
        System.out.println("6. Add Song to Playlist");
        System.out.println("7. Display All Playlists");
        System.out.println("8. Display Songs in Playlist");
        System.out.println("9. Play Song in Playlist");
        System.out.println("10. Pause Song in Playlist");
        System.out.println("11. Stop Song in Playlist");
        System.out.println("12. Exit");
    }
}