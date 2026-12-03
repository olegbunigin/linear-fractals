package ru.osu.fractals;

import ru.osu.fractals.core.AffineTransform;

public class Main {
    public static void main(String[] args) {
        AffineTransform stem = new AffineTransform(0, 0, 0, 0.16, 0, 0, 0.01);
        double[] p = stem.apply(1.0, 2.0);
        System.out.printf("(%.2f; %.2f)%n", p[0], p[1]);
    }
}