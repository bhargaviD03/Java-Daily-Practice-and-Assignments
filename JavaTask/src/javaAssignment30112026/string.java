package javaAssignment30112026;

import java.util.Scanner;

public class string {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String str = sc.nextLine();

        int vowels = 0;
        int consonants = 0;
        int spaces = 0;

        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z') {

                if (ch == 'a' || ch == 'e' ||
                    ch == 'i' || ch == 'o' ||
                    ch == 'u') {

                    vowels++;

                } else {

                    consonants++;
                }

            } else if (ch == ' ') {

                spaces++;
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Spaces: " + spaces);

        sc.close();
        

        StringBuffer sb1 = new StringBuffer("Java");

        sb1.reverse();

        System.out.println("Reversed String: " + sb1);


        StringBuilder sb2 = new StringBuilder("Hello");

        sb2.append(" World");

        System.out.println("Appended String: " + sb2);

    }
}
