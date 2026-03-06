package ru.samsonov.main;

// Для коротких имен статических методов
import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class PowerCalculator {

    public static double power(String xStr, String yStr) {
        System.out.println("Входные параметры: X = \"" + xStr + "\", Y = \"" + yStr + "\"");

        try {
            int x = parseInt(xStr);
            int y = parseInt(yStr);
            System.out.println("Преобразованные числа: X = " + x + ", Y = " + y);
            System.out.print("Результат " + x + " ^ " + y + " = ");

            return pow(x, y);
        } catch (NumberFormatException e) {
            System.err.println("Ошибка преобразования чисел: " + e.getMessage());
            return Double.NaN;
        }
    }

}
