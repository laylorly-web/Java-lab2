package qwert;

import java.util.Scanner;

public class SearchInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите массив чисел через пробел: ");
        String[] input = sc.nextLine().split(" ");

        System.out.print("Введите число X: ");
        int x = sc.nextInt();

        boolean found = false;
        for (String s : input) {
            if (Integer.parseInt(s) == x) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Число " + x + " найдено в массиве.");
        } else {
            System.out.println("Число " + x + " не найдено в массиве.");
        }
    }
}
