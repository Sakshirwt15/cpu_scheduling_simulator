import javax.swing.*;
import java.util.*;

public class StackPolicy implements Scheduler {

    @Override
    public void schedule(Job[] jobs, JTextArea outputArea,
            JTextField selectedJobField, JProgressBar[] jobBars,
            JLabel[] jobLabels1, JLabel[] jobLabels2, JLabel[] jobLabels3) {

        Stack<Job> stack = new Stack<>();

        // push jobs onto stack
        for (Job job : jobs) {
            stack.push(job);
        }

        int time = 0;
        while (!stack.isEmpty()) {
            Job current = stack.pop();
            selectedJobField.setText(current.getName());

            outputArea.append("Executing job: " + current.getName() + "\n");

            try {
                Thread.sleep(current.getBurstTime() * 200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            time += current.getBurstTime();
            current.setCompletionTime(time);

            int index = Arrays.asList(jobs).indexOf(current);
            if (index >= 0 && index < jobBars.length) {
                jobBars[index].setValue(100);
                jobLabels2[index].setText("Wait: " + current.getWaitingTime());
                jobLabels3[index].setText("TAT: " + current.getTurnaroundTime());
            }
        }
    }
}
