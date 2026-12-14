package gaps.Second;

public class StaticVsInstance {

    public static void main(String[] args) {
        Integer a = 5;
        Integer b = 9;

        System.out.println(a.compareTo(b));
        System.out.println(Integer.compare(a, b));
        System.out.println(a.compareTo(Integer.compare(a,b)));
        System.out.println(Integer.compare(a.compareTo(b), b));


    }

}
