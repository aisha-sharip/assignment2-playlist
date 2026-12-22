
public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {

        Artist artist = new Artist("Aru Nova", "pop", 2018);

        Song song1 = new Song("Aisha", artist, 185);
        Song song2 = new Song("Skyline", artist, 120);
        Song song3 = new Song("Ocean", artist, 60);

        Playlist playlist = new Playlist("Favorites", 3);

        System.out.println("=== NORMAL CASES ===");

        check("Valid artist",
                artist.getName().equals("Aru Nova")
                        && artist.getGenre().equals("pop")
                        && artist.getDebutYear() == 2018);

        check("Artist is active",
                artist.isActiveIn(2026));

        check("Song duration",
                song1.duration().equals("3:05"));

        check("Add songs",
                playlist.add(song1) && playlist.add(song2));

        check("Get song",
                playlist.get(0) == song1);

        playlist.playAll();

        check("Play all",
                song1.getPlays() == 1
                        && song2.getPlays() == 1);

        check("Like after play",
                song1.like() && song1.getLikes() == 1);

        song1.play();

        check("Double like rate",
                song1.likeRate() == 0.5);

        check("Total seconds",
                playlist.totalSeconds() == 305);

        check("Most played",
                playlist.mostPlayed() == song1);

        check("Move up",
                playlist.moveUp(1)
                        && playlist.get(0) == song2
                        && playlist.get(1) == song1);

        playlist.add(song3);

        check("Remove and shift",
                playlist.remove(1) == song1
                        && playlist.get(1) == song3
                        && playlist.getCount() == 2);

        System.out.println("\n=== BOUNDARY CASES ===");

        check("Minimum debut year",
                new Artist("A", "pop", 1900)
                        .getDebutYear() == 1900);

        check("Maximum debut year",
                new Artist("A", "pop", 2026)
                        .getDebutYear() == 2026);

        check("Minimum duration",
                new Song("A", artist, 1).getSeconds() == 1);

        check("Maximum duration",
                new Song("A", artist, 3600)
                        .duration().equals("60:00"));

        check("Minimum capacity",
                new Playlist("P", 0).getCapacity() == 1);

        check("Maximum capacity",
                new Playlist("P", 101).getCapacity() == 100);

        Song fresh = new Song("Fresh", artist, 60);

        check("Zero plays and like rate",
                fresh.getPlays() == 0
                        && fresh.likeRate() == 0.0
                        && !fresh.like());

        check("Empty playlist",
                new Playlist("Empty", 1).mostPlayed() == null);

        System.out.println("\n=== INVALID CASES ===");

        Artist invalidArtist = new Artist(null, "", 1800);

        check("Invalid artist values",
                invalidArtist.getName().equals("Unknown artist")
                        && invalidArtist.getGenre().equals("other")
                        && invalidArtist.getDebutYear() == 0
                        && !invalidArtist.isActiveIn(2026));

        Song invalidSong = new Song("", null, -5);

        check("Invalid song values",
                invalidSong.getTitle().equals("Untitled")
                        && invalidSong.getArtist().getName()
                        .equals("Unknown artist")
                        && invalidSong.getSeconds() == 0
                        && invalidSong.duration().equals("-:--"));

        check("Null song rejected",
                !playlist.add(null));

        check("Duplicate song rejected",
                !playlist.add(song2));

        Playlist full = new Playlist("Full", 1);
        full.add(song1);

        check("Full playlist rejects new song",
                !full.add(song2));

        check("Invalid indexes",
                playlist.get(-1) == null
                        && playlist.get(playlist.getCount()) == null
                        && playlist.remove(-1) == null
                        && playlist.remove(playlist.getCount()) == null);

        check("Invalid move up",
                !playlist.moveUp(0)
                        && !playlist.moveUp(playlist.getCount()));

        fresh.play();
        fresh.like();

        check("Extra like rejected",
                !fresh.like() && fresh.getLikes() == 1);

        System.out.println("\n=== OBJECT RELATIONSHIPS ===");

        Playlist another = new Playlist("Another", 3);
        another.add(song2);

        int oldPlays = song2.getPlays();
        another.playAll();

        check("Shared song object",
                another.get(0) == playlist.get(0)
                        && playlist.get(0).getPlays() == oldPlays + 1);

        System.out.println("\n=== DEFENSIVE COPY ===");

        Song[] copy = playlist.getSongs();
        Song original = playlist.get(0);

        copy[0] = null;

        check("Defensive copy",
                playlist.get(0) == original
                        && copy.length == playlist.getCount()
                        && playlist.getSongs() != copy);

        System.out.println("\n=== TEST SUMMARY ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }
}
