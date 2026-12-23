public class Main{
    public static void main(String[] args){
        String myName = "Nargiz";

        System.out.println("=== Artists and songs ===");
        Artist ed = new Artist("Ed Sheeran", "pop", 2011);
        Artist taylor = new Artist("Taylor Swift", "pop", 2006);
        System.out.println(ed);
        System.out.println(taylor);

        Song shape = new Song("Shape of You", ed, 233);
        Song perfect = new Song("Perfect", ed, 263);
        Song love = new Song("Love Story", taylor, 235);
        Song mine = new Song(myName, taylor, 150);
        System.out.println(shape);
        System.out.println(perfect);
        System.out.println(love);
        System.out.println(mine);
        System.out.println("Same artist object: " + (shape.getArtist() == perfect.getArtist()));

        System.out.println("\n=== Invalid input ===");
        Artist badArtist = new Artist("   ", null, 1800);
        Song badSong = new Song("", null, -5);
        System.out.println(badArtist);
        System.out.println(badSong);

        System.out.println("\n=== Two playlists with one shared song ===");
        Playlist study = new Playlist("Study", 10);
        Playlist trip = new Playlist("Road trip", 5);
        study.add(shape);
        study.add(perfect);
        study.add(mine);
        trip.add(love);
        trip.add(shape);
        System.out.println("Add a duplicate: " + study.add(shape));

        System.out.println("Like before any play: " + shape.like());
        study.playAll();
        study.playAll();
        trip.playAll();
        System.out.println("Like Shape of You: " + shape.like());
        System.out.println("Like Shape of You again: " + shape.like());
        System.out.println("Like Love Story: " + love.like());
        System.out.println("Second like of Love Story after one play: " + love.like());

        study.printReport();
        trip.printReport();

        System.out.println("\n=== The shared song has the same plays ===");
        System.out.println("Plays seen in Study: " + study.get(0).getPlays());
        System.out.println("Plays seen in Road trip: " + trip.get(1).getPlays());
        System.out.println("Same object: " + (study.get(0) == trip.get(1)));
        System.out.printf("Like rate of Shape of You: %.2f%n", shape.likeRate());

        System.out.println("\n=== moveUp, remove, mostPlayed ===");
        System.out.println("Move song 3 up: " + study.moveUp(2));
        System.out.println("Move the first song up: " + study.moveUp(0));
        study.printReport();
        System.out.println("Removed: " + study.remove(1));
        study.printReport();
        System.out.println("Most played in Study: " + study.mostPlayed());

        System.out.println("\n=== getSongs() returns a copy ===");
        Song[] copy = study.getSongs();
        copy[0] = null;
        System.out.println("Copy, cell 0: " + copy[0]);
        System.out.println("Playlist, song 0: " + study.get(0));
    }
}