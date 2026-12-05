package Streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Streams2 {

    public static void main(String[] args) {
        Optional<Integer> sum = List.of(1, 2, 3, 4).stream()
                .reduce((soFar, next) -> {
                    System.out.println(soFar + " + " + next);
                    return soFar + next;
                });
        System.out.println(sum);

        List<String> names = List.of("Study", "Work", "Meeting");

        //print how many names contain the letter "e" / return integer 1
        System.out.println(names.stream().filter(x -> x.contains("e")).count());


//        is any name shorter than 5 letters (anyMatch); return integer 1
        System.out.println(names.stream().anyMatch(x -> x.length() < 5));

//        the first name alphabetically (sorted, then findFirst); / return String Meeting
        System.out.println(names.stream().sorted().findFirst());

//        all names joined with ", " (reduce); / return List with Strings Study, Work, Meeting
        System.out.println(names.stream().reduce((a, b) -> a + ", " + b));

//        the longest name (reduce). / return String Meeting
        System.out.println(names.stream().reduce((a, b) -> a.length() > b.length() ? a : b));

        List<Integer> numbers = List.of(1, 2, 3, 4);

//        reduce on List.of(1, 2, 3, 4) with a print inside the lambda, then with *, then with Math.max;
//        It will always return Optional<Integer> / 10, 24, 4
//        the first time it will print a + b, then it will print the result of the last result with the next number
//        / can I use another lambda inside reduce?

        System.out.println(numbers.stream().reduce((a, b) -> {
                    System.out.println(a + b);
                    return a + b;
                }
        ));

        System.out.println(numbers.stream().reduce((a, b) -> {
            System.out.println(a * b);
            return a * b;
        }));

        System.out.println(numbers.stream().reduce((a, b) -> {
            System.out.println(Math.max(a, b));
            return Math.max(a,b);
        }));

//        the same on an empty list, then with .orElse(0);
        List<Integer> emptyList = new ArrayList<>();

        System.out.println(emptyList.stream().reduce((a, b) -> {
            System.out.println(a + b);
            return a + b;
        }).orElse(0));

        System.out.println(emptyList.stream().reduce((a, b) -> {
            System.out.println(a * b);
            return a * b;
        }).orElse(0));

        System.out.println(emptyList.stream().reduce((a, b) -> {
            System.out.println(Math.max(a, b));
            return Math.max(a, b);
        }).orElse(0));

//        flatMap on List.of(List.of("A", "B"), List.of("B", "C")). First try map and see why it isn't enough,
//        then use flatMap and collect with Collectors.toSet().
        List<Set<String>> lists = List.of(Set.of("A", "B"), Set.of("B", "C"));
        System.out.println("-------------------------");

        // collect each Set into one Set that contains all values exactly ones
        System.out.println(lists.stream().map(a -> a.toString()).collect(Collectors.toSet()));

        System.out.println(lists.stream().flatMap(a -> a.stream()).collect(Collectors.toSet()));

        System.out.println("------------------------");

        System.out.println(numbers.stream().reduce(0, (a, b) -> a * b));
    }

}
