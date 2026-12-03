package ru.osu.fractals.core;

import java.util.List;
import java.util.Random;

public class IteratedFunctionSystem {
    private static final double EPS = 1e-9;
    private final List<AffineTransform> transforms;
    private final Random random = new Random();


// Система итерируемых функций
    public IteratedFunctionSystem(List<AffineTransform> transforms) {
        if (transforms == null || transforms.isEmpty()) {
            throw new IllegalArgumentException("Набор преобразований пуст");
        }
        double sum = transforms.stream().mapToDouble(AffineTransform::probability).sum();
        if (Math.abs(sum - 1.0) > EPS) {
            throw new IllegalArgumentException("Сумма вероятностей равна не равна 1");
        }
        this.transforms = List.copyOf(transforms);
    }

    public int chooseIndex() {
        double r = random.nextDouble();
        double acc = 0;
        for (int i = 0; i < transforms.size(); i++) {
            acc += transforms.get(i).probability();
            if (r < acc) {
                return i;
            }
        }
        return transforms.size() - 1;
    }

    public AffineTransform get(int index) {
        return transforms.get(index);
    }
}