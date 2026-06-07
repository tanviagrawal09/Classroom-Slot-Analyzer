package model;

public class Interval {

    public String day;
    public String faculty;
    public String room;
    public int start;
    public int end;

    // ✅ ONLY 4-parameter constructor (NO room here)
    public Interval(String day, String faculty, int start, int end) {
        this.day = day;
        this.faculty = faculty;
        this.start = start;
        this.end = end;
        this.room = "";
    }
}