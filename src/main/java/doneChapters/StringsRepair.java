package doneChapters;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class StringsRepair {

    public static void main(String[] args) {
//        System.out.println("\\s+");
//        System.out.println();
//        System.out.println(Arrays.toString("one two \tthree".split("\\s+")));
//        System.out.println();
//        System.out.println(Arrays.toString("one   two".split(" ")));

        String line = "[INFO]: Started";

        System.out.println(line.indexOf(":"));
        System.out.println(line.indexOf(':'));
        System.out.println(line.indexOf(":") + 1);
        System.out.println(line.indexOf(":" + 1));
        System.out.println(line.substring(line.indexOf(":") + 1));
        //System.out.println(line.substring(line.indexOf(":" + 1)));

        String a = "hello";
        a = "no";

        System.out.println(a);

        String s = "hi";
        StringBuilder b = new StringBuilder("hi");

        shout(s, b);
        System.out.println(s + " " + b);

        reassign(s);
        System.out.println(s);

        s = s.toUpperCase(Locale.ROOT);
        System.out.println(s);

        System.out.println();

        Map<String, Integer> stock = new HashMap<>();
        System.out.println(stock.put("apples", 5));
        System.out.println(stock.put("apples", 8));
        System.out.println(stock.remove("apples"));
        System.out.println(stock.remove("apples"));
        System.out.println(stock.put("apples", 10));
        System.out.println(stock.put("bananas", stock.remove("apples")));
        System.out.println(stock.get("bananas"));

        System.out.println();

        String color = null;

        Map<String, String> aMap = new HashMap<>();
        aMap.put("name", "Study");
        aMap.put("color", color);
        System.out.println(aMap);

        Map<String, String> bMap = Map.of("name", "Study", "color", "red");
        System.out.println(bMap);

        System.out.println();

        int aInt = 3, bInt = 5;
        System.out.println(Integer.compare(aInt, bInt));

        Integer boxed = 5;
        System.out.println(boxed.compareTo(5));
        System.out.println("Ana".compareTo("Bob"));

        //System.out.println(aInt.compareTo(bInt)); primitives can't invoke methods on their own
    }

    static void shout(String s, StringBuilder sb) {
        s.toUpperCase(Locale.ROOT);
        sb.append("yo");
    }

    static void reassign(String s) {
        s = s.toUpperCase(Locale.ROOT);
    }


}
