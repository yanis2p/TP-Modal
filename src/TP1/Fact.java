package TP1;

import java.util.Scanner;

class Fact {

    public static int fact_recursive(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * fact_recursive(n - 1);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Entrez un entier : ");
                int n = Integer.parseInt(sc.nextLine());

                if (n < 0) {
                    throw new ExceptionNegatif("Nombre négatif");
                }

                if (n > 12) { 
                    throw new ExceptionGrand("Nombre trop grand");
                }

                System.out.println("Factorielle de " + n + " : " + fact_recursive(n));
                break; 

            } catch (NumberFormatException e) {
                System.out.println("Le paramètre doit être un entier");

            } catch (ExceptionNegatif e) {
                System.out.println("Nombre négatif : la factorielle n'est pas définie");

            } catch (ExceptionGrand e) {
                System.out.println("Nombre trop grand : dépassement de capacité");
            }
        }

        sc.close();
    }
}