import java.util.ArrayList;
import java.util.List;
public class Discography {
    private ArrayList<Song> songs = new ArrayList<>();

    public Discography(){

        // some hard coded songs

        // ver thats easier to read
        ArrayList<Genre> g1 = new ArrayList<>();
        g1.add(Genre.SAD);
        g1.add(Genre.MELLOW);
        addSong(new Song("Spring Day", "You Never Walk Alone", g1));
        addSong(new Song("Black Swan", "Map of The Soul 7", g1));

        ArrayList<Genre> g2 = new ArrayList<>();
        g2.add(Genre.HIPHOP);
        addSong(new Song("Hiphop Phile", "DARK N WILD", g2));

         ArrayList<Genre> g3 = new ArrayList<>();
         g3.add(Genre.YEARNING);
         g3.add(Genre.HEARTBREAK);
         g3.add(Genre.SAD);
         addSong(new Song("Fake Love" , "Love Yourself: Tear", g3));
         addSong(new Song("I NEED U" , "The Most Beautiful Moment in Life Pt.1", g3));

         ArrayList<Genre> g4 = new ArrayList<>();
         g4.add(Genre.HAPPY);
         g4.add(Genre.UPBEAT);
         g4.add(Genre.POP);
         addSong(new Song("Butter", "Butter", g4));
         addSong(new Song("Dynamite", "BE", g4));


         // consise code

         addSong(new Song("Boy with Luv", "Map of the Soul Persona", new ArrayList<>(List.of(Genre.HAPPY, Genre.POP, Genre.LOVE))));
         addSong(new Song("Life Goes On", "BE", new ArrayList<>(List.of(Genre.MELLOW, Genre.INDIE, Genre.SAD))));
         addSong(new Song("ON", "Map of the Soul: 7", new ArrayList<>(List.of(Genre.HIPHOP, Genre.ROCK, Genre.UPBEAT))));
         addSong(new Song("Magic Shop", "Love Yourself: Tear", new ArrayList<>(List.of(Genre.MELLOW, Genre.POP, Genre.LOVE))));
         addSong(new Song("DNA", "Love Yourself: Her", new ArrayList<>(List.of(Genre.UPBEAT, Genre.POP, Genre.LOVE))));
         addSong(new Song("Mic Drop", "Love Yourself: Her", new ArrayList<>(List.of(Genre.HIPHOP, Genre.EDM, Genre.UPBEAT))));
         addSong(new Song("Idol", "Love Yourself: Answer", new ArrayList<>(List.of(Genre.UPBEAT, Genre.EDM, Genre.HIPHOP))));
         addSong(new Song("Euphoria", "Love Yourself: Answer", new ArrayList<>(List.of(Genre.EDM, Genre.HAPPY, Genre.LOVE))));
         addSong(new Song("Blood Sweat & Tears", "Wings", new ArrayList<>(List.of(Genre.RNB, Genre.YEARNING, Genre.POP))));
         addSong(new Song("Dope", "The Most Beautiful Moment in Life Pt.1", new ArrayList<>(List.of(Genre.HIPHOP, Genre.UPBEAT, Genre.JAZZ))));
         addSong(new Song("Save Me", "The Most Beautiful Moment in Life: Young Forever", new ArrayList<>(List.of(Genre.EDM, Genre.YEARNING, Genre.POP))));
         addSong(new Song("Danger", "Dark & Wild", new ArrayList<>(List.of(Genre.HIPHOP, Genre.ROCK, Genre.HEARTBREAK))));
         addSong(new Song("Yet To Come", "Proof", new ArrayList<>(List.of(Genre.MELLOW, Genre.HAPPY, Genre.RNB))));

    }

    
    public void addSong(Song s){
        songs.add(s);
    }

     public ArrayList<Song> getSongs(){
        return songs;
    }
}
