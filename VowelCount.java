package qwert;
import java.util.Scanner;

public class VowelCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку: ");
        String str = sc.nextLine().toLowerCase();

        int count = 0;
        String vowels = "аеёиоуыэюя";

        for (int i = 0; i < str.length(); i++) {
            if (vowels.indexOf(str.charAt(i)) != -1) {
                count++;
            }
        }

        System.out.println("Количество гласных: " + count);
    }
}
