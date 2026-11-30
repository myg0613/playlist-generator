import java.util.ArrayList;
 public class Song {
  private String title;
  private String album;
  private ArrayList<Genre> genres;

    public Song(String title, String album, ArrayList<Genre> genres){
        this.title = title;
        this.album = album;
        this.genres = genres;
    }

    public String getAlbum(){
        return album;
    }

    public String getTitle(){
        return title;      
    }

    public ArrayList<Genre> getGenres(){
        return genres;
    }
    
    public boolean hasGenre(Genre g){
        return genres.contains(g);
    }
}
