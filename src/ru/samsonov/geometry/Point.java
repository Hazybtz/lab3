package ru.samsonov.geometry;

public class Point implements Cloneable { // Разрешаем клонирование
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public String toString() {
        return "{" + x + ";" + y + "}";
    }

    @Override
    public boolean equals(Object obj) {

        // Сравнение с самим собой
        if (this == obj) {
            return true;
        }

        // Проверка на null
        if (obj == null) {
            return false;
        }

        // Проверка типа
        if (!(obj instanceof Point)) {
            return false;
        }

        // Приведение типа (для getX и getY)
        Point other = (Point) obj;

        // Сравнение координат
        return this.x == other.x && this.y == other.y;
    }

    @Override
    public Point clone() {
        try {
            return (Point) super.clone();

        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Ошибка клонирования точки", e);
        }
    }

}