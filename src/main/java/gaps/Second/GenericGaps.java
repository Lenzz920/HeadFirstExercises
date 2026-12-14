package gaps.Second;

import java.util.ArrayList;
import java.util.List;

public class GenericGaps {


    static void addDouble(List<Number> list) {
        list.add(3.5);
    }

    static double total(List<? extends Number> list) {
        //list.add(5.5);
        return 5.5;
    }

    public static void main(String[] args) {
        List<Integer> ints = new ArrayList<>(List.of(1, 2));
        List<Double> doubles = new ArrayList<>(List.of(1.2, 2.5));

        //addDouble(doubles);

        List raw = ints;
        raw.add(3.5);
        Integer third = ints.get(2);

        System.out.println("------------");


    }

}
