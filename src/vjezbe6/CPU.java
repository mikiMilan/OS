package vjezbe6;

public class CPU extends Thread{

    ProcessMenager processMenager;
    float quantum = 500;

    CPU(ProcessMenager pm){
        processMenager = pm;
    }

    @Override
    public void run() {
        while (true){
            if(!processMenager.isEmpty()){
                Process p = processMenager.nextProcess();
                System.out.println(p);

                float sleepProcess = Math.min(quantum, p.getRemainingTime());

                try {
                    Thread.sleep((int)sleepProcess);
                    p.setRemainingTime(p.getRemainingTime() - sleepProcess);

                    if(p.getId() == 1) {
                        System.out.print(processMenager);
                        OS.waiting = false;
                    }

                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                if (p.getRemainingTime()>0)
                    processMenager.addProcess(p);
            }
        }



    }
}
