package vjezbe6;

import java.util.Scanner;

public class OS {

    private boolean power = false;
    private String cmd;
    private ProcessMenager pm = new ProcessMenager();
    private CPU cpu = new CPU(pm);
    static volatile boolean waiting;

    OS(){

        this.power = true;
        cpu.start();

        Scanner scan = new Scanner(System.in);

        while(power){
            if(!waiting){
                System.out.print("cmd>");
                cmd = scan.next();
            }

            switch (cmd){
                case "exit":
                    power = false;
                    break;
                case "ps":
                    waiting = true;
                    pm.addProcess(new Process(1, "ps", 500, ""));
                    break;
                default:
                    break;

            }
            cmd = "";
        }
    }

    static void main() {
        OS os = new OS();
    }

}
