
public class Main {
    public static void main(String[] args) {

        Artist artist1 = new Artist("Aru Nova", "pop", 2018);
        Artist artist2 = new Artist("Luna Wave", "indie", 2020);

        Song song1 = new Song("Aisha", artist1, 185);
        Song song2 = new Song("Skyline", artist1, 210);
        Song song3 = new Song("Ocean", artist2, 240);
        Song song4 = new Song("Sunrise", artist2, 195);

        System.out.println("=== ARTISTS ===");
        System.out.println(artist1);
        System.out.println(artist2);
        System.out.println("Artist active in 2026: "
                + artist1.isActiveIn(2026));

        System.out.println("\n=== INVALID INPUT ===");

        Artist invalidArtist = new Artist("", null, 1800);
        Song invalidSong = new Song(null, null, -10);

        System.out.println(invalidArtist);
        System.out.println(invalidSong);

        Playlist favorites = new Playlist("Favorites", 5);
        Playlist study = new Playlist("Study Music", 5);

        favorites.add(song1);
        favorites.add(song2);
        favorites.add(song3);

        study.add(song1);
        study.add(song4);

        favorites.playAll();
        favorites.playAll();
        study.playAll();

        song1.like();
        song1.like();
        song2.like();
        song4.like();

        System.out.println("\n=== PLAYLIST REPORTS ===");
        favorites.printReport();
        study.printReport();

        System.out.println("\n=== SHARED SONG PROOF ===");

        System.out.println("Favorites plays: "
                + favorites.get(0).getPlays());

        System.out.println("Study Music plays: "
                + study.get(0).getPlays());

        System.out.println("Same song object: "
                + (favorites.get(0) == study.get(0)));

        System.out.printf("Like rate: %.2f%n", song1.likeRate());

        System.out.println("\n=== MOVE UP ===");

        System.out.println("Moved: " + favorites.moveUp(2));
        favorites.printReport();

        System.out.println("\n=== REMOVE ===");

        Song removed = favorites.remove(1);
        System.out.println("Removed: " + removed.getTitle());
        favorites.printReport();

        System.out.println("\n=== MOST PLAYED ===");

        Song best = favorites.mostPlayed();
        System.out.println(best);

        System.out.println("\n=== DEFENSIVE COPY ===");

        Song[] copy = favorites.getSongs();
        Song originalFirst = favorites.get(0);

        copy[0] = null;

        System.out.println("Copied array first cell: " + copy[0]);

        System.out.println("Original first song: "
                + favorites.get(0).getTitle());

        System.out.println("Original unchanged: "
                + (favorites.get(0) == originalFirst));

        System.out.println("\n=== FINAL REPORT ===");
        favorites.printReport();
        study.printReport();
    }
}
