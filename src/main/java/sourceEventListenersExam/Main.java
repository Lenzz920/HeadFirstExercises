package sourceEventListenersExam;

public class Main {

    public static void main(String[] args) {

        TestRunner runner = new TestRunner();
        Summary summary = new Summary();

        runner.addTestListener(summary.counter());

        runner.addTestListener(new TestListener() {
            @Override
            public void onResult(String testName, boolean passed) {
                System.out.println(passed + " " + testName);
            }
        });

        runner.addTestListener((testName, passed) -> {if(!passed) {
            System.out.println(testName);
        }});

        runner.report("login", true);
        System.out.println();

        runner.report("logout", false);
        System.out.println();

        runner.report("stats", false);
        System.out.println();

        System.out.println("Failed: " + summary.failed());

    }

}
