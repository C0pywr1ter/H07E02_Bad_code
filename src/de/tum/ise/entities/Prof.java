package de.tum.ise.entities;

public class Prof {
    private String pn;
    private int s;
    private String e;
    public static String n;
    private static int a;

    public Prof(String n, String e, int a, String pn) {
        this.pn = pn;
        Prof.n = n;
        Prof.a = a;
        this.e = e;
    }
}
