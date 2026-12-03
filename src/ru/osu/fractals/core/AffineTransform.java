package ru.osu.fractals.core;

// Аффинное преобразование плоскости: x' = a*x + b*y + e, y' = c*x + d*y + f.

public record AffineTransform(double a, double b, double c, double d, double e, double f, double probability) {

    public double[] apply(double x, double y) {
        return new double[] { a * x + b * y + e, c * x + d * y + f };
    }
}