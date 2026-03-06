package ru.samsonov.geometry;

public class Rectangle extends Shape {
    private Point leftTop;
    private double width;
    private double height;

    public Rectangle(Point leftTop, double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Ширина и высота должны быть положительными");
        }
        this.leftTop = leftTop;
        this.width = width;
        this.height = height;
    }

    public Rectangle(double x, double y, double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Ширина и высота должны быть положительными");
        }
        this.leftTop = new Point(x, y);
        this.width = width;
        this.height = height;
    }

    public Point getLeftTop() {
        return leftTop;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public void setLeftTop(Point leftTop) {
        this.leftTop = leftTop;
    }

    public void setLeftTop(double x, double y) {
        this.leftTop = new Point(x, y);
    }

    public void setWidth(double width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Ширина должна быть положительной");
        }
        this.width = width;
    }

    public void setHeight(double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Высота должна быть положительной");
        }
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public String toString() {
        return "Прямоугольник: левый верхний угол " + leftTop +
                ", ширина=" + width +
                ", высота=" + height;
    }
}
