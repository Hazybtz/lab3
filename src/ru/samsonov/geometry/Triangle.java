package ru.samsonov.geometry;

public class Triangle extends Shape {
    private Point p1;
    private Point p2;
    private Point p3;

    public Triangle(Point p1, Point p2, Point p3) {
        if ((p1.getX() == p2.getX() && p1.getY() == p2.getY()) ||
                (p1.getX() == p3.getX() && p1.getY() == p3.getY()) ||
                (p3.getX() == p2.getX() && p3.getY() == p2.getY())) {
            throw new IllegalArgumentException("Точки не должны быть одинаковыми");
        }
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }

    public Triangle(double x1, double y1, double x2, double y2, double x3, double y3) {
        if ((x1 == x2 && y1 == y2) || (x1 == x3 && y1 == y3) ||
                (x3 == x2 && y3 == y2)) {
            throw new IllegalArgumentException("Точки не должны быть одинаковыми");
        }
        this.p1 = new Point(x1, y1);
        this.p2 = new Point(x2, y2);
        this.p3 = new Point(x3, y3);
    }

    public Point getP1() {
        return p1;
    }

    public Point getP2() {
        return p2;
    }

    public Point getP3() {
        return p3;
    }

    public void setP1(double x, double y) {
        if ((x == p2.getX() && y == p2.getY()) ||
                (x == p3.getX() && y == p3.getY())) {
            throw new IllegalArgumentException("Точки не должны быть одинаковыми");
        }
        this.p1 = new Point(x, y);
    }

    public void setP2(double x, double y) {
        if ((p1.getX() == x && p1.getY() == y) ||
                (p3.getX() == x && p3.getY() == y)) {
            throw new IllegalArgumentException("Точки не должны быть одинаковыми");
        }
        this.p2 = new Point(x, y);
    }

    public void setP3(double x, double y) {
        if ((p1.getX() == x && p1.getY() == y) ||
                (x == p2.getX() && y == p2.getY())) {
            throw new IllegalArgumentException("Точки не должны быть одинаковыми");
        }
        this.p3 = new Point(x, y);
    }

    public void setP1(Point p1) {
        if ((p1.getX() == p2.getX() && p1.getY() == p2.getY()) ||
                (p1.getX() == p3.getX() && p1.getY() == p3.getY())) {
            throw new IllegalArgumentException("Точки не должны быть одинаковыми");
        }
        this.p1 = p1;
    }

    public void setP2(Point p2) {
        if ((p1.getX() == p2.getX() && p1.getY() == p2.getY()) ||
                (p3.getX() == p2.getX() && p3.getY() == p2.getY())) {
            throw new IllegalArgumentException("Точки не должны быть одинаковыми");
        }
        this.p2 = p2;
    }

    public void setP3(Point p3) {
        if ((p1.getX() == p3.getX() && p1.getY() == p3.getY()) ||
                (p3.getX() == p2.getX() && p3.getY() == p2.getY())) {
            throw new IllegalArgumentException("Точки не должны быть одинаковыми");
        }
        this.p3 = p3;
    }

    @Override
    public double area() {
        // Формула Герона
        double a = distance(p1, p2);
        double b = distance(p2, p3);
        double c = distance(p3, p1);
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    public String toString() {
        return "Треугольник: p1=" + p1 + ", p2=" + p2 + ", p3=" + p3;
    }

    private double distance(Point p1, Point p2) {
        return Math.sqrt(Math.pow(p1.getX() - p2.getX(), 2) +
                Math.pow(p1.getY() - p2.getY(), 2));
    }
}
