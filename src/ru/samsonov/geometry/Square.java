package ru.samsonov.geometry;

public class Square extends Shape {
    private Point leftTop;
    private double side;

    public Square(Point leftTop, double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Сторона должна быть положительной");
        }
        this.leftTop = leftTop;
        this.side = side;
    }

    public Square(double x, double y, double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Сторона должна быть положительной");
        }
        this(new Point(x, y), side);
    }

    public Point getLeftTop() {
        return leftTop;
    }

    public double getSide() {
        return side;
    }

    public void setLeftTop(Point leftTop) {
        this.leftTop = leftTop;
    }

    public void setLeftTop(double x, double y) {
        this.leftTop = new Point(x, y);
    }

    public void setSide(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Сторона должна быть положительной");
        }
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }

    @Override
    public String toString() {
        return "Квадрат: левый верхний угол " + leftTop +
                ", сторона=" + side;
    }
}