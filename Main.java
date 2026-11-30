
public class Main {
    public static void main(String[] args){
        Discography d = new Discography();
         for(Song s: d.getSongs()){
            System.out.printf("Title: %-22s Album: %s%n" , s.getTitle(), s.getAlbum());
        }


        //"Title: " + s.getTitle() + " Album: " + s.getAlbum()
    }
}

