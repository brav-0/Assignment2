public class LabTests{
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition){
        if (condition){
            passed++;
            System.out.println("PASS: " + name);
        } else{
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args){
        Artist artist = new Artist("Ed Sheeran", "pop", 2011);
        Song song = new Song("Shape of You", artist, 185);
        Song second = new Song("Perfect", artist, 200);
        Playlist list = new Playlist("Study", 3);
        list.add(song);
        list.add(second);

        check("normal: duration of 185 seconds is 3:05", song.duration().equals("3:05"));
        song.play();
        check("normal: like after a play works", song.like());
        check("normal: totalSeconds is 385", list.totalSeconds() == 385);
        check("normal: mostPlayed", list.mostPlayed() == song);
        check("normal: moveUp swaps", list.moveUp(1) && list.get(0) == second);

        check("boundary: year 1900 is kept", new Artist("A", "pop", 1900).getDebutYear() == 1900);
        check("boundary: length 3600 is kept", new Song("S", artist, 3600).getSeconds() == 3600);
        check("boundary: second like after one play is rejected", !song.like());

        check("invalid: null name", new Artist(null, "pop", 2000).getName().equals("Unknown artist"));
        check("invalid: unknown length", new Song("S", artist, -5).duration().equals("-:--"));
        check("invalid: add the same object twice", !list.add(song));
        check("invalid: add null", !list.add(null));
        check("invalid: remove bad index", list.remove(5) == null);

        Song[] copy = list.getSongs();
        copy[0] = null;
        check("copy: changing the array keeps the playlist", list.get(0) == second);

        System.out.println();
        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}