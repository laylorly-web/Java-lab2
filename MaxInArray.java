package qwert;
import java.util.Scanner;

public class MaxInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите массив чисел через пробел: ");
        String[] input = sc.nextLine().split(" ");

        int max = Integer.parseInt(input[0]);
        for (String s : input) {
            int num = Integer.parseInt(s);
            if (num > max) {
                max = num;
            }
        }

        System.out.println("Максимум = " + max);
    }
}
