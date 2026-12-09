package SourceEvenetsListeners;

import java.util.ArrayList;
import java.util.List;

public class DoorbellRings {

    //create a list that will collect all RingListeners
    private final List<RingListener> listeners = new ArrayList<>();

    //add a listener to the list
    public void addRingListener(RingListener listener) {
        listeners.add(listener);
    }

    //send an event to all ring listeners
    public void ring(String who) {
        for(RingListener listener : listeners) {
            listener.onRing(who);
        }
    }



}
