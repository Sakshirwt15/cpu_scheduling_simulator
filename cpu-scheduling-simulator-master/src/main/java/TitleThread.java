import javax.swing.*;

public class TitleThread extends Thread {

    private JFrame frame;

    public TitleThread(JFrame frame) {
        this.frame = frame;
    }

    @Override
    public void run() {
        String[] titles = { "CPU Scheduler", "CPU Scheduler | Running", "CPU Scheduler | Done" };
        int i = 0;
        while (true) {
            try {
                frame.setTitle(titles[i % titles.length]);
                i++;
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}
