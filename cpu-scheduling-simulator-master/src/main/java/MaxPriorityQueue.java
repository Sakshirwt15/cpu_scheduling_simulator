public class MaxPriorityQueue {
    private Node head;

    public MaxPriorityQueue() {
        this.head = null;
    }

    public void insert(Job job) {
        Node newNode = new Node(job);
        if (head == null || job.getPriority() > head.job.getPriority()) {
            newNode.next = head;
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null && current.next.job.getPriority() >= job.getPriority()) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
    }

    public Job removeMax() {
        if (head == null)
            return null;
        Job maxJob = head.job;
        head = head.next;
        return maxJob;
    }

    public boolean isEmpty() {
        return head == null;
    }
}
