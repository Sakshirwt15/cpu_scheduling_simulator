import javax.swing.*;
import java.awt.*;

public class CalcSimulation extends JFrame {

    private Job[] jobBatch;
    private JTextArea jTextArea1;
    private JTextField selectedJob;
    private JProgressBar[] jProgressBars;
    private JLabel[] jLabels1;
    private JLabel[] jLabels2;
    private JLabel[] jLabels3;

    private JTextField avgWaitField;
    private JTextField avgTurnField;
    private JTextField totalExecField;

    private long startTime;
    private String selectedAlgo;

    public CalcSimulation() {
        setTitle("CPU Scheduling Simulator");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Initialize components
        jTextArea1 = new JTextArea();
        selectedJob = new JTextField();
        avgWaitField = new JTextField();
        avgTurnField = new JTextField();
        totalExecField = new JTextField();

        jProgressBars = new JProgressBar[5];
        jLabels1 = new JLabel[5];
        jLabels2 = new JLabel[5];
        jLabels3 = new JLabel[5];

        JPanel progressPanel = new JPanel(new GridLayout(5, 2));
        for (int i = 0; i < 5; i++) {
            jProgressBars[i] = new JProgressBar();
            jLabels1[i] = new JLabel("Job " + (i + 1));
            jLabels2[i] = new JLabel("Wait: 0");
            jLabels3[i] = new JLabel("Turnaround: 0");

            JPanel row = new JPanel(new GridLayout(1, 4));
            row.add(jLabels1[i]);
            row.add(jProgressBars[i]);
            row.add(jLabels2[i]);
            row.add(jLabels3[i]);
            progressPanel.add(row);
        }

        add(new JScrollPane(jTextArea1), BorderLayout.CENTER);
        add(progressPanel, BorderLayout.SOUTH);

        startTime = System.nanoTime();
        selectedAlgo = "FCFS"; // default
    }

    public void startSimulation() {
        Scheduler fifo = new FCFSPolicy();
        Scheduler rr = new RoundRobinPolicy();
        Scheduler pp = new PriorityPolicy();
        Scheduler stack = new StackPolicy();

        // Use selected scheduler
        CPUScheduler scheduler = new CPUScheduler(
                jobBatch,
                fifo,
                jTextArea1,
                selectedJob,
                jProgressBars,
                jLabels1,
                jLabels2,
                jLabels3,
                this);
        scheduler.runSimulation();
    }

    // ====== REQUIRED GETTERS for CPUScheduler ======

    public String getAlgo() {
        return selectedAlgo;
    }

    public long getStartTime() {
        return startTime;
    }

    public JTextField getAvgWaitField() {
        return avgWaitField;
    }

    public JTextField getAvgTurnField() {
        return avgTurnField;
    }

    public JTextField getTotalExecField() {
        return totalExecField;
    }

    // Setter for algorithm selection
    public void setAlgorithm(String algo) {
        this.selectedAlgo = algo;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalcSimulation sim = new CalcSimulation();
            sim.setVisible(true);
            sim.startSimulation();
        });
    }
}