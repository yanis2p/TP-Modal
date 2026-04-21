package TP4;

public class TestComposition {

    public static void main(String[] args) {

        ListeTransformableComposition<Integer> lt1 =
                new ListeTransformableComposition<>();

        for (int i = 0; i < 10; i++) {
            lt1.addLast(i);
        }

        System.out.println("Liste originale : " + lt1);

        ListeTransformableComposition<Integer> lt2 =
                lt1.transforme(new Transformation<Integer>() {
                    @Override
                    public Integer transfo(Integer x) {
                        return x * x;
                    }
                });

        System.out.println("Liste transformée : " + lt2);
    }
}