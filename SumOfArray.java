package qwert;
import java.util.Scanner;

public class SumOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите массив чисел через пробел: ");
        String[] input = sc.nextLine().split(" ");

        int sum = 0;
        for (String s : input) {
            sum += Integer.parseInt(s);
        }

        System.out.println("Сумма элементов массива = " + sum);
    }
}
