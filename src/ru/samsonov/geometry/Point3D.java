package ru.samsonov.geometry;

public class Point3D extends Point {
    private double z;

    // Конструктор основной
    public Point3D(double x, double y, double z) {
        super(x, y); // конструктор родительского класса
        this.z = z;
    }

    // Конструктор с двумя параметрами
    public Point3D(double x, double y) {
        this(x, y, 0);
    }

    // Геттер для Z
    public double getZ() {
        return z;
    }

    // Сеттер для Z
    public void setZ(double z) {
        this.z = z;
    }

    // Переопределяем метод toString, чтобы включать Z
    @Override
    public String toString() {
        return "{" + getX() + ";" + getY() + ";" + z + "}";
    }
}
