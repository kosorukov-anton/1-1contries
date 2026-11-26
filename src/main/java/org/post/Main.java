package org.post;
import java.util.Scanner;
import java.util.Arrays;
import java.util.InputMismatchException;


public class Main {

    public static void main(String[] args) {
        //зачем массив??? если динамика
        Country[] countries = new Country[5];
        countries[0] = new Country("Russia", 17100000, 146700000, "Moscow", 12600000);
        countries[1] = new Country("Finland", 338000, 5500000, "Helsinki", 655000);
        countries[2] = new Country("France", 643800, 67800000, "Paris", 2100000);
        countries[3] = new Country("Andorra", 467, 85400, "Andorra la Vella", 22600);
        countries[4] = new Country("Singapore", 2, 5700000);
        //************

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("\nВведите команду (create, print, exit): ");
            String command = scanner.nextLine().trim();

            switch (command) {
                case "create":
                    Country newCountry = createCountry(scanner);
                    countries = addCountry(countries, newCountry);
                    System.out.println("Страна добавлена: " + newCountry.getName() + ".");
                    break;
                case "print":
                    printAll(countries);
                    break;
                case "exit":
                    System.out.println("Программа завершена.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неизвестная команда. Доступные: create, print, exit.");
                    break;
            }
        }
    }

    private static Country createCountry(Scanner scanner) {
        String name;
        while (true) {
            System.out.println("Введите название страны:");
            name = scanner.nextLine().trim();
            if (!name.isEmpty()) {break;}
            System.out.println("Ошибка: название страны не может быть пустым.");
        }

        double area = readPositiveDouble(scanner, "Введите площадь (км²):");
        long population = readNonNegativeLong(scanner, "Введите население:");

        boolean hasCapital;
        while (true) {
            System.out.println("Есть ли столица? (y/n):");
            String answer = scanner.nextLine().trim().toLowerCase();
            if (answer.equals("y")) {
                hasCapital = true;
                break;
            } else if (answer.equals("n")) {
                hasCapital = false;
                break;
            } else {
                System.out.println("Пожалуйста, введите 'y' или 'n'.");
            }
        }

        if (hasCapital) {
            String capitalName;
            while (true) {
                System.out.println("Введите название столицы:");
                capitalName = scanner.nextLine().trim();
                if (!capitalName.isEmpty()) {
                    break;
                }
                System.out.println("Ошибка: название столицы не может быть пустым.");
            }
            long capitalPopulation = readNonNegativeLong(scanner, "Введите население столицы:");
            return new Country(name, area, population, capitalName, capitalPopulation);
        } else {
            return new Country(name, area, population);
        }
    }

    public static void printAll(Country[] countries) {
        if (countries == null || countries.length == 0) {
            return;
        }
        for (Country country : countries) {
            if (country != null) {
                System.out.println(country);
            }
        }
    }

    // Безопасное чтение числа double (> 0)
    private static double readPositiveDouble(Scanner scanner, String task) {
        while (true) {
            System.out.println(task);
            try {
                double value = scanner.nextDouble();
                scanner.nextLine();
                if (value > 0) {
                    return value;
                }
                System.out.println("Ошибка: значение должно быть строго больше нуля.");
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: введите положительное число.");
                scanner.nextLine();
            }
        }
    }

    private static long readNonNegativeLong(Scanner scanner, String task) {
        while (true) {
            System.out.println(task);
            try {
                long value = scanner.nextLong();
                scanner.nextLine();
                if (value >= 0) {
                    return value;
                }
                System.out.println("Ошибка: значение не может быть отрицательным.");
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: введите положительное целое число.");
                scanner.nextLine();
            }
        }
    }


    private static Country[] addCountry(Country[] oldArray, Country newCountry) {
        Country[] newArray = Arrays.copyOf(oldArray, oldArray.length + 1);
        newArray[newArray.length - 1] = newCountry;
        return newArray;
    }
}
