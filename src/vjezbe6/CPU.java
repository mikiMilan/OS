package vjezbe6;

public class CPU extends Thread{

    ProcessMenager processMenager;

    CPU(ProcessMenager pm){

        processMenager = pm;
    }

    @Override
    public void run() {
        super.run();
    }
}
