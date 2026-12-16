package sourceEventListenersExam;

public class MainRebuild {
    public static void main(String[] args) {
        TestRunner runner = new TestRunner();
        Summary summary = new Summary();

        runner.addTestListener(summary.counter());

        runner.addTestListener(new TestListener() {
            @Override
            public void onResult(String testName, boolean passed) {
                System.out.println(testName + " has " + passed);
            }
        });

        runner.addTestListener((testName, passed) -> {
            if(!passed) {
                System.out.println(testName);
            }
        });

        runner.report("login", false);
        runner.report("logout", false);
        runner.report("stats", false);

        System.out.println("Failed: " + summary.failed());
    }

}
