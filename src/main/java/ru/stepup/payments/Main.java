package ru.stepup.payments;

public class Main {
    public static void main(String[] args) {

        Sauce s1 = new Sauce("Шрирача", SpiceLevel.VERY_SPICY);
        Sauce s2 = new Sauce("Кетчуп", SpiceLevel.NOT_SPICY);
        Sauce s3 = new Sauce("Аджика", SpiceLevel.SPICY);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
    }
}
