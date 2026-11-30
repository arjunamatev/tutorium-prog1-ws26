package Aufgabe6;

public class Post {
    String titel;
    String inhalt;
    User user;
    int anzahlLikes;
    static int postCounter = 0;

    public Post(String titel, String inhalt, User user, int anzahlLikes){
        this.titel = titel;
        this.inhalt = inhalt;
        this.user = user;
        this.anzahlLikes = anzahlLikes;
        postCounter++;
    }
    public Post(String inhalt){
        this("Default",inhalt,null, 15);
        postCounter++;
    }

    @Override
    public String toString() {
        return "Post{" +
                "titel='" + titel + '\'' +
                ", inhalt='" + inhalt + '\'' +
                ", user='" + user + '\'' +
                ", anzahlLikes=" + anzahlLikes +
                '}';
    }
}
