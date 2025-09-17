import javax.swing.*;

public class RoundRobinPolicy implements Scheduler {

    private int quantum = 2; // default time slice

    @Override
    public void schedule(Job[] jobs, JTextArea textArea, JTextField selectedJob,
            JProgressBar[] bars, JLabel[] l1, JLabel[] l2, JLabel[] l3) {
        int time = 0;
        boolean done;

        textArea.append("Scheduling using Round Robin (q=" + quantum + ")...\n");

        int[] remaining = new int[jobs.length];
        for (int i = 0; i < jobs.length; i++) {
            remaining[i] = jobs[i].getBurstTime();
        }

        do {
            done = true;
            for (int i = 0; i < jobs.length; i++) {
                if (remaining[i] > 0) {
                    done = false;
                    int exec = Math.min(quantum, remaining[i]);
                    remaining[i] -= exec;
                    time += exec;

                    if (remaining[i] == 0) {
                        jobs[i].setTurnaroundTime(time);
                        jobs[i].setWaitingTime(jobs[i].getTurnaroundTime() - jobs[i].getBurstTime());
                    }

                    textArea.append(
                            jobs[i].getName() + " executed " + exec + " units. Remaining: " + remaining[i] + "\n");

                    if (i < bars.length) {
                        bars[i].setValue(
                                (int) (((double) (jobs[i].getBurstTime() - remaining[i]) / jobs[i].getBurstTime())
                                        * 100));
                        l2[i].setText("Wait: " + jobs[i].getWaitingTime());
                        l3[i].setText("Turnaround: " + jobs[i].getTurnaroundTime());
                    }
                }
            }
        } while (!done);
    }
}
