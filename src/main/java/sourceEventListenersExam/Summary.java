package sourceEventListenersExam;

public class Summary {

    private int failed = 0;

    class FailureCounter implements TestListener {
        @Override
        public void onResult(String testName, boolean passed) {
            if (!passed) {
                failed++;
            }
        }
    }

    TestListener counter() {
        return new FailureCounter();
    }

    int failed() {
        return failed;
    }

}
