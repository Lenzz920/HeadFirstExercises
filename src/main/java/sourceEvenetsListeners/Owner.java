package sourceEvenetsListeners;

public class Owner implements RingListener{

    @Override
    public void onRing(String who) {
        System.out.println("Coming!");
    }

}
