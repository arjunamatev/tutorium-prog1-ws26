package Aufgabe11;

public class Haustier {
    public String name; // Name des Tiers
    public int alter;
    static int uniqueId;
    static int nextUniqueId = uniqueId++;

    public int altersDifferenz (int alter) {
        return Math.abs(alter - this.alter);
    }

    public Haustier(String name, int alter){
        this.name = name;
        this.alter = alter;
        uniqueId = nextUniqueId;
        nextUniqueId++;
    }

    static void main() {
        Haustier d = new Haustier("Marwin", 6);
    }
}
