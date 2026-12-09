package SourceEvenetsListeners;

public class DoorbellDemo {

    public static void main(String[] args) {
        DoorbellRings doorbell = new DoorbellRings();

        doorbell.ring("the milkman");

        doorbell.addRingListener(new Dog());
        doorbell.addRingListener(new Owner());

        doorbell.ring("the postman");

    }

}
