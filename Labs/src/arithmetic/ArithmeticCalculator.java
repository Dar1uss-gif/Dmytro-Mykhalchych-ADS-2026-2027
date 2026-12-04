package arithmetic;

import java.io.*;

public class ArithmeticCalculator {

    public static String getString() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        return reader.readLine();
    }

    public static float getFloat() throws IOException {
        return Float.parseFloat(getString());
    }

    public static void main(String[] args) throws IOException {
        System.out.print("Введіть перше число: ");
        float first = getFloat();

        System.out.print("Введіть друге число: ");
        float second = getFloat();

        System.out.println("--- Результати обчислень ---");
        System.out.println("Сума: " + (first + second));
        System.out.println("Різниця: " + (first - second));
        System.out.println("Добуток: " + (first * second));

        if (second != 0) {
            System.out.println("Частка: " + (first / second));
        } else {
            System.out.println("Частка: Ділення на нуль неможливе!");
        }
    }
}