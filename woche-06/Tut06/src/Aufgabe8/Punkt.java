package Aufgabe8;

import Prog1Tools.IOTools;

public class Punkt {
    private double x;
    private double y;

    public double getX(){
        return x;
    }
    public double getY(){
        return y;
    }
    public void read(){
        x = IOTools.readDouble("X: ");
        y = IOTools.readDouble("Y: ");
    }

    @Override
    public String toString(){
        return "("+x+", "+y+")";
    }
}
