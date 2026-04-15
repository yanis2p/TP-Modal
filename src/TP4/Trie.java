package TP4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Trie {

    public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);
            System.out.print("Donner n : ");
            int n = sc.nextInt();

            List<Integer> liste = new ArrayList<Integer>();
            Random rand = new Random();

            for(int i = 0; i < n; i++) {
                Integer nombre = rand.nextInt(1001); 
                liste.add(nombre);
            }

            Collections.sort(liste);

            System.out.println("Liste triée : ");
            for(Integer x : liste) {
                System.out.print(x + " ");
            }
    }

}