package com.example.counter;

public class HitCounter {
    private int hits;

    /** Adds one hit. Called from many threads at once. */
    public void hit() {
        hits++;
    }

    public int get() {
        return hits;
    }

    public void reset() {
        hits = 0;
    }
}
