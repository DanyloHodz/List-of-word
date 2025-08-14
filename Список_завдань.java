package org.example.проекти_мої;

import java.util.LinkedList;
import java.util.Scanner;

class Список_завдань {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        LinkedList<String> список = new LinkedList<>();
        System.out.println("Введіть слова(напишіть stop щоб завершити)");
        while (true) {
            String слово = scanner.nextLine();
            if (слово.equalsIgnoreCase("stop")){
                break;
            }
            список.add(слово);
        }
        System.out.println("Ваш список слів>");
        for (String s : список) {
            System.out.println("- " + s);
        }

        scanner.close();

    }
}
