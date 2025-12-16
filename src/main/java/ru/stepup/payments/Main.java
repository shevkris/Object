package ru.stepup.payments;
public class Main {
    public static void main(String[] args) {
        Point start1 = new Point(1, 1);
        Point end1 = new Point(10, 10);
        Point start2 = new Point(1, 1);
        Point end2 = new Point(10, 10);
        Point start3 = new Point(0, 0);
        Point end3 = new Point(5, 5);

        Line line1 = new Line(start1, end1);
        Line line2 = new Line(start2, end2);
        Line line3 = new Line(start3, end3);
        System.out.println("Линия 1: " + line1);
        System.out.println("Линия 2: " + line2);
        System.out.println("Линия 3: " + line3);

        System.out.println("линия 1 равна линии 2? " + line1.equals(line2));
        System.out.println("линия 2 равна линии 3? " + line1.equals(line3));

        Line line1Clone = line1.clone();
        System.out.println("line1.2.0 != line1: " + (line1Clone != line1));
        System.out.println("line1.2.0.equals(line1): " + line1Clone.equals(line1));

    }
}
