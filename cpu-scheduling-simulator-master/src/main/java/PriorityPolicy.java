import javax.swing.*;
import java.util.Arrays;
import java.util.Comparator;

public class PriorityPolicy implements Scheduler {

    @Override
    public void schedule(Job[] jobs, JTextArea textArea, JTextField selectedJob,
            JProgressBar[] bars, JLabel[] l1, JLabel[] l2, JLabel[] l3) {
        int time = 0;
        textArea.append("Scheduling using Priority...\n");

        Arrays.sort(jobs, Comparator.comparingInt(Job::getPriority).reversed());

        for (int i = 0; i < jobs.length; i++) {
            Job job = jobs[i];
            job.setWaitingTime(time);
            time += job.getBurstTime();
            job.setTurnaroundTime(time);

            textArea.append(job.getName() + " executed. Priority=" + job.getPriority() +
                    ", WT=" + job.getWaitingTime() + ", TAT=" + job.getTurnaroundTime() + "\n");

            if (i < bars.length) {
                bars[i].setValue(100);
                l2[i].setText("Wait: " + job.getWaitingTime());
                l3[i].setText("Turnaround: " + job.getTurnaroundTime());
            }
        }
    }
}
