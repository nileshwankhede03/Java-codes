import java.util.ArrayList;
import java.util.List;

public class Playlist {
    public static void main(String[] args) {
        List<String> playlist = new ArrayList<>();

        playlist.add("Sunrise");
        playlist.add("Night Drive");
        playlist.add("Coastline");

        System.out.println("Now playing: " + playlist.get(1)); // fast, direct lookup

        playlist.remove("Coastline");

        for (String track : playlist) {
            System.out.println("Queued: " + track);
        }

    }
}
/*
 * Now playing: Night Drive
 * Queued: Sunrise
 * Queued: Night Drive

 */