package vjezbe6;

import java.util.LinkedList;
import java.util.Queue;

public class ProcessMenager implements Scheduler{

    private Queue<Process> queue;

    public ProcessMenager(){
        this.queue = new LinkedList<Process>();
        for (int i = 100; i < 110; i++) {
            this.queue.add(new Process(i, "Proces "+i, i*10, ""));
        }

    }

    public boolean addProcess(Process p){
        return queue.offer(p);
    }

    public boolean isEmpty(){
        return queue.isEmpty();
    }

    @Override
    public Process nextProcess() {
        return queue.poll();
    }

    @Override
    public String toString() {

        if (isEmpty())
            return "Lista procesa je prazna!\n";
        String output = "";
        for (Process p : queue) {
            output += p + "\n";
        }
        return output;
    }
}
