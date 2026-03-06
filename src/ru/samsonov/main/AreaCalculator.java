package ru.samsonov.main;

import ru.samsonov.geometry.Shape;

public interface  AreaCalculator {
    static double totalArea(Shape[] figures) {
        double sum = 0;
        for (Shape f : figures) {
            sum += f.area();
        }
        return sum;
    }
}
