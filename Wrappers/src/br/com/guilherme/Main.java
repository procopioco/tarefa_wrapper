package br.com.guilherme;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the value of the int variable:  ");
        int numb1 = scanner.nextInt();
        Integer numb2 = numb1;
        System.out.println("The variable `int` was converted to `Integer`.");
        System.out.println(numb2);

    }
}