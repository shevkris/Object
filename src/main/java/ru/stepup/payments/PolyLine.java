package ru.stepup.payments;

public class PolyLine {
    Point[] points;

    public PolyLine(Point... points) {

        this.points = points;

    }

    public
    double length(){
        double sum = 0;
        for (int i = 1; i < points.length; i++) {
            double dx = points[i].getX() - points[i-1].getX();
            double dy = points[i].getY() - points[i-1].getY();
            sum += Math.sqrt(dx * dx + dy * dy);
        }
        return sum;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        PolyLine other = (PolyLine) obj;
        if (points.length != other.points.length) return false;
        for (int i = 0; i < points.length; i++) {
            if (!points[i].equals(other.points[i])) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        int result = 1;
        for (Point p : points) {
            result = 31 * result + (p == null ? 0 : p.hashCode());
        }
        return result;
    }
}
