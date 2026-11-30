package Aufgabe6;

import Prog1Tools.IOTools;

public class Test {
    static void main() {

        String titel = IOTools.readLine("Titel: ");
        String inhalt = IOTools.readLine("Inhalt: ");
        int anzahlLikes = IOTools.readInt("AnzahlLikes: ");

        User user = new User(18, "Marw", "@tu-berlin.de");

        Post post = new Post(titel,inhalt,user, anzahlLikes);

        Post post2 = new Post("Hallo");

        //Post post3 = new Post();

        System.out.println(post.toString());

        System.out.println(post2);

        int a = IOTools.readInt();
        Integer i = 5;
        String s = "15";
        int b = Integer.parseInt(s);

    }
}
