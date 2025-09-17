public class ComputationThread extends Thread {

    private Job job;
    private int execTime;

    public ComputationThread(Job job, int execTime) {
        this.job = job;
        this.execTime = execTime;
    }

    @Override
    public void run() {
        try {
            // Simulate CPU burst
            Thread.sleep(execTime * 100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public Job getJob() {
        return job;
    }
}
