public class Job {
    private String name;
    private int burstTime;
    private int priority;
    private int waitingTime;
    private int turnaroundTime;

    private static double totalWaitTime = 0;
    private static double totalTurnaroundTime = 0;
    private static int jobCount = 0;

    public Job(String name, int burstTime, int priority) {
        this.name = name;
        this.burstTime = burstTime;
        this.priority = priority;
        this.waitingTime = 0;
        this.turnaroundTime = 0;
        jobCount++;
    }

    public String getName() {
        return name;
    }

    public int getBurstTime() {
        return burstTime;
    }

    public int getPriority() {
        return priority;
    }

    public int getWaitingTime() {
        return waitingTime;
    }

    public void setWaitingTime(int wt) {
        this.waitingTime = wt;
        totalWaitTime += wt;
    }

    public int getTurnaroundTime() {
        return turnaroundTime;
    }

    public void setTurnaroundTime(int tat) {
        this.turnaroundTime = tat;
        totalTurnaroundTime += tat;
    }

    public static double getAverageWaitTime() {
        return jobCount == 0 ? 0 : totalWaitTime / jobCount;
    }

    public static double getAverageTurnaroundTime() {
        return jobCount == 0 ? 0 : totalTurnaroundTime / jobCount;
    }

    public static void resetStats() {
        totalWaitTime = 0;
        totalTurnaroundTime = 0;
        jobCount = 0;
    }
}
