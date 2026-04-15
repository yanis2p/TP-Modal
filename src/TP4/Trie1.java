package TP4;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

public class Trie1 {

    public static void main(String[] args) {
        int n = 10;


        Set<Integer> ensemble = new TreeSet<>();
        Random rand = new Random();

        for (int i = 0; i < n; i++) {
            ensemble.add(rand.nextInt(1001));
        }

        System.out.println("Set trié : " + ensemble);
    }

}

