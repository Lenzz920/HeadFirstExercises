package sourceEvenetsListeners;

public class Dog implements RingListener {

    @Override
    public void onRing(String who) {
        System.out.println("Woof at " + who);
    }

}
