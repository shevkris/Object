package ru.stepup.payments;
public class Main {
    public static void main(String[] args) {
                Point p1 = new Point(0, 0);
                Point p2 = new Point(3, 4);
                Point p3 = new Point(6, 0);
                Point p4 = new Point(8, 2);


                PolyLine line1 = new PolyLine(p1, p2, p3);
                PolyLine line2 = new PolyLine(p1, p2, p3);
                PolyLine line3 = new PolyLine(p1, p3, p4);

                System.out.println("line1.equals(line2): " + line1.equals(line2));
                System.out.println("line1.equals(line3): " + line1.equals(line3));

                System.out.println("Длина line1: " + line1.length());
            }
        }
