package TP4;

public class TestListeTransformable {

    public static void main(String[] args) {

        ListeTransformable<Integer> lt1 = new ListeTransformable<>();

        for (int i = 0; i < 10; i++) {
            lt1.addLast(i);
        }

        System.out.println("Liste originale : " + lt1);

        ListeTransformable<Integer> lt2 = lt1.transforme(new Transformation<Integer>() {
            public Integer transfo(Integer o) {
                int x = (Integer) o;
                return x * x;
            }
        });

        System.out.println("Liste transformée : " + lt2);
    }
}