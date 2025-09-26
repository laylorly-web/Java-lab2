package qwert;
import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите число: ");
        int num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println(num + " - четное");
        } else {
            System.out.println(num + " - нечетное");
        }
    }
}
