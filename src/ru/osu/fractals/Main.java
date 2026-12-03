package ru.osu.fractals;

import ru.osu.fractals.core.AffineTransform;
import ru.osu.fractals.core.IteratedFunctionSystem;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        double p = 1.0 / 3;
        List<AffineTransform> sierpinski = List.of(
                new AffineTransform(0.5, 0, 0, 0.5, 0.0, 0.0, p),
                new AffineTransform(0.5, 0, 0, 0.5, 0.5, 0.0, p),
                new AffineTransform(0.5, 0, 0, 0.5, 0.25, 0.433, p)
        );

        IteratedFunctionSystem ifs = new IteratedFunctionSystem(sierpinski);
        for (int i = 0; i < 10; i++) {
            System.out.println("Выбрано преобразование: " + ifs.chooseIndex());
        }
    }
}