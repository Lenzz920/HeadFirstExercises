package doneChapters.RepairSessions;

import java.util.*;

public class Repair1 {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(4, 8, 15, 16, 23, 42);
        //how many numbers are even? Return an int 4
        System.out.println(numbers.stream().filter(x -> x % 2 == 0).count());

        List<String> names = List.of("anna", "bob", "civic", "dave");
        // return Optional<Integer> 16
        System.out.println(names.stream().map(name -> name.length()).reduce((first, next) -> first + next));
        System.out.println(names.stream().map(String::length).reduce(Integer::sum));

        List<List<Integer>> numbersLists = List.of(List.of(1, 2), List.of(3), List.of());
        //list with every number doubled, 2, 4, 6
        System.out.println(numbersLists.stream().flatMap(Collection::stream).map(x -> x * 2).toList());

        System.out.println("-------------------");


        Map<String, String> body = new HashMap<>();
        body.put("title", null);
        System.out.println(body);
        System.out.println(body.size());

        Map<String, String> body2 = Map.of("title", null);

        System.out.println("------------------");



    }

}
