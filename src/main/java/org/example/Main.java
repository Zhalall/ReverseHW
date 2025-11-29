package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ввод размера массива
        int a = sc.nextInt();
        int[] array = new int[a];

        // ввод элементов
        for (int i = 0; i < a; i++) {
            array[i] = sc.nextInt();
        }

        // разворот массива
        for (int i = 0; i < a / 2; i++) {
            int rev = array[i];
            array[i] = array[a - 1 - i];
            array[a - 1 - i] = rev;
        }

        // вывод
        System.out.println(Arrays.toString(array));
    }
}
