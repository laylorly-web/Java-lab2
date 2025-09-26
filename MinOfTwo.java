package qwert;
import java.util.Scanner;

public class MinOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите два числа: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a < b) {
            System.out.println("Меньшее число: " + a);
        } else {
            System.out.println("Меньшее число: " + b);
        }
    }
}
