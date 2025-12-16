package ru.stepup.payments;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Point p1 = new Point(5, 10);
        Point p2 = new Point(5, 10);
        Point p3 = new Point(3, 7);

        System.out.println("Точка 1: " + p1);
        System.out.println("Точка 2: " + p2);
        System.out.println("Точка 3: " + p3);

        System.out.println("\nСравнение точек:");
        System.out.println("p1 равно p2? " + p1.equals(p2)); // true
        System.out.println("p1 равно p3? " + p1.equals(p3)); // false

        System.out.println("\nКлонирование точки 1:");
        Point p1Clone = p1.clone();
        System.out.println("p1.2.0: " + p1Clone);
        System.out.println("p1 равно p1.2.0? " + p1.equals(p1Clone));
        System.out.println("p1 и p1.2.0 - один объект? " + (p1 == p1Clone));

    }
}
