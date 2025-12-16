package ru.stepup.payments;

public class Point implements Cloneable {
    int x;
    int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getY() {
        return y;
    }

    public int getX() {
        return x;
    }

    @Override
    public String toString() {
        return "{" + x + ", " + y + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        Point newPoint = (Point) obj;
        return this.x == newPoint.x && this.y == newPoint.y;
    }

    @Override
    public int hashCode() {
        return 31 * x + y;
    }

    @Override
    public Point clone() {
        return new Point(this.x, this.y);
    }
}
