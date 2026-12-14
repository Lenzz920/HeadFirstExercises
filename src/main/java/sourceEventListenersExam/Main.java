package sourceEventListenersExam;

public class Main {

    public static void main(String[] args) {

        //first create an event source - it's an object
        TestRunner runner = new TestRunner();

        //second, create a listener, it's an object as well
        Summary summary = new Summary();

        //add the listener that comes from Summary's inner class
        //to the list of the event source
        runner.addTestListener(summary.counter());

        //add a listener with anonymous class, to the list of the event source
        runner.addTestListener(new TestListener() {
            @Override
            public void onResult(String testName, boolean passed) {
                System.out.println(passed + " " + testName);
            }
        });

        //add a listener with lambda, to the list of the event source
        runner.addTestListener((testName, passed) -> {if(!passed) {
            System.out.println(testName);
        }});

        //send an event to all listeners in the list of the event source
        runner.report("login", true);
        System.out.println();

        runner.report("logout", false);
        System.out.println();

        runner.report("stats", false);
        System.out.println();

        //print the value of failed
        System.out.println("Failed: " + summary.failed());

    }

}
