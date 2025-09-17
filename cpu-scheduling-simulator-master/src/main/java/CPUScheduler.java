import javax.swing.*;
import java.util.concurrent.TimeUnit;

public class CPUScheduler {

    private Job[] jobs;
    private Scheduler scheduler;
    private JTextArea textArea;
    private JTextField selectedJob;
    private JProgressBar[] bars;
    private JLabel[] l1;
    private JLabel[] l2;
    private JLabel[] l3;
    private CalcSimulation gui;

    public CPUScheduler(Job[] jobs, Scheduler scheduler, JTextArea textArea,
            JTextField selectedJob, JProgressBar[] bars,
            JLabel[] l1, JLabel[] l2, JLabel[] l3, CalcSimulation gui) {
        this.jobs = jobs;
        this.scheduler = scheduler;
        this.textArea = textArea;
        this.selectedJob = selectedJob;
        this.bars = bars;
        this.l1 = l1;
        this.l2 = l2;
        this.l3 = l3;
        this.gui = gui;
    }

    public void runSimulation() {
        // Pick correct scheduler based on GUI selection
        switch (gui.getAlgo()) {
            case "FCFS":
                scheduler = new FCFSPolicy();
                break;
            case "RR":
                scheduler = new RoundRobinPolicy();
                break;
            case "PRIORITY":
                scheduler = new PriorityPolicy();
                break;
            case "STACK":
                scheduler = new StackPolicy();
                break;
            default:
                scheduler = new FCFSPolicy();
                break;
        }

        // Start scheduling
        scheduler.schedule(jobs, textArea, selectedJob, bars, l1, l2, l3);

        // Compute execution stats
        long totalExec = TimeUnit.NANOSECONDS.toSeconds(System.nanoTime() - gui.getStartTime());

        String avgWait = String.format("%.2f", Job.getAverageWaitTime());
        String avgTurn = String.format("%.2f", Job.getAverageTurnaroundTime());

        gui.getAvgWaitField().setText(avgWait + "s");
        gui.getAvgTurnField().setText(avgTurn + "s");
        gui.getTotalExecField().setText(totalExec + "s");

        textArea.append("Simulation finished with " + gui.getAlgo() + "\n");
    }
}
