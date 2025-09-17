import javax.swing.*;
import org.netbeans.lib.awtextra.*;

public class SchedulingGUI extends JFrame {

    private JTextArea outputArea;
    private JButton fcfsBtn, rrBtn, priorityBtn, stackBtn;
    private JTextField quantumField, selectedJobField;
    private JProgressBar[] jobBars;
    private JLabel[] jobLabels1, jobLabels2, jobLabels3;

    public SchedulingGUI() {
        initComponents();
    }

    private void initComponents() {
        setLayout(new AbsoluteLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        outputArea = new JTextArea(10, 40);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        add(scrollPane, new AbsoluteConstraints(20, 20, 400, 200));

        fcfsBtn = new JButton("FCFS");
        rrBtn = new JButton("Round Robin");
        priorityBtn = new JButton("Priority");
        stackBtn = new JButton("Stack");

        add(fcfsBtn, new AbsoluteConstraints(450, 20, 150, 30));
        add(rrBtn, new AbsoluteConstraints(450, 60, 150, 30));
        add(priorityBtn, new AbsoluteConstraints(450, 100, 150, 30));
        add(stackBtn, new AbsoluteConstraints(450, 140, 150, 30));

        JLabel quantumLabel = new JLabel("Quantum:");
        add(quantumLabel, new AbsoluteConstraints(450, 200, 80, 30));

        quantumField = new JTextField("2");
        add(quantumField, new AbsoluteConstraints(520, 200, 80, 30));

        JLabel selLabel = new JLabel("Selected Job:");
        add(selLabel, new AbsoluteConstraints(450, 250, 100, 30));

        selectedJobField = new JTextField();
        add(selectedJobField, new AbsoluteConstraints(550, 250, 100, 30));

        // Job bars
        jobBars = new JProgressBar[4];
        jobLabels1 = new JLabel[4];
        jobLabels2 = new JLabel[4];
        jobLabels3 = new JLabel[4];

        for (int i = 0; i < 4; i++) {
            jobBars[i] = new JProgressBar();
            jobBars[i].setMinimum(0);
            jobBars[i].setMaximum(100);
            add(jobBars[i], new AbsoluteConstraints(20, 300 + i * 50, 300, 20));

            jobLabels1[i] = new JLabel("Job" + (i + 1));
            jobLabels2[i] = new JLabel("Wait: ");
            jobLabels3[i] = new JLabel("TAT: ");

            add(jobLabels1[i], new AbsoluteConstraints(340, 300 + i * 50, 80, 20));
            add(jobLabels2[i], new AbsoluteConstraints(420, 300 + i * 50, 100, 20));
            add(jobLabels3[i], new AbsoluteConstraints(520, 300 + i * 50, 100, 20));
        }

        pack();
        setSize(700, 600);
        setVisible(true);

        // Hook actions
        fcfsBtn.addActionListener(e -> runScheduler(new FCFSPolicy()));
        rrBtn.addActionListener(e -> runScheduler(new RRPolicy(Integer.parseInt(quantumField.getText()))));
        priorityBtn.addActionListener(e -> runScheduler(new PriorityPolicy()));
        stackBtn.addActionListener(e -> runScheduler(new StackPolicy()));
    }

    private void runScheduler(Scheduler scheduler) {
        outputArea.setText("");
        Job.resetStats();
        Job[] jobs = {
                new Job("A", 5, 2),
                new Job("B", 3, 4),
                new Job("C", 8, 1),
                new Job("D", 6, 3)
        };

        scheduler.schedule(jobs, outputArea, selectedJobField, jobBars, jobLabels1, jobLabels2, jobLabels3);

        outputArea.append("\nAverage Waiting Time: " + Job.getAverageWaitTime());
        outputArea.append("\nAverage Turnaround Time: " + Job.getAverageTurnaroundTime());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SchedulingGUI::new);
    }
}
