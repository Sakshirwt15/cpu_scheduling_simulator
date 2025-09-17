import javax.swing.*;

public class FCFSPolicy implements Scheduler {

    @Override
    public void schedule(Job[] jobs, JTextArea textArea, JTextField selectedJob,
            JProgressBar[] bars, JLabel[] l1, JLabel[] l2, JLabel[] l3) {
        int time = 0;
        textArea.append("Scheduling using FCFS...\n");

        for (int i = 0; i < jobs.length; i++) {
            Job job = jobs[i];
            job.setWaitingTime(time);
            time += job.getBurstTime();
            job.setTurnaroundTime(time);

            textArea.append(job.getName() + " executed. Burst: " + job.getBurstTime() +
                    ", WT=" + job.getWaitingTime() + ", TAT=" + job.getTurnaroundTime() + "\n");

            if (i < bars.length) {
                bars[i].setValue(100);
                l2[i].setText("Wait: " + job.getWaitingTime());
                l3[i].setText("Turnaround: " + job.getTurnaroundTime());
            }
        }
    }
}
