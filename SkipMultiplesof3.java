package com.codegnan.Day10;
import java.util.*;
public class SkipMultiplesof3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0)
                continue; // skip multiples of 3
            System.out.print(i + " ");
        }
        sc.close();
    }
}
