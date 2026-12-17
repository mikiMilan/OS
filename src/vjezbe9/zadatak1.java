package vjezbe9;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class zadatak1 {


    static public void simulacijaFIFO(int[] stranice, int kapacitet){
        Queue<Integer> red = new LinkedList<Integer>();

        int brojac = 0;

        for(int stranica : stranice){
            if(!red.contains(stranica)){
                if(red.size()==kapacitet){
                    int obrisani = red.poll();
                    //System.out.println("Uklanjamo " + obrisani);
                    brojac++;
                }
                red.offer(stranica);
                //System.out.println("Dodali smo stranicu " + stranica);
            }else{
                //System.out.println("Staniva " + stranica + " je vecu u redu");
            }
        }
        System.out.println("Ukupno zamjena " + brojac);
        
    }

    static public void simulacijaLRU(int[] stranice, int kapacitet){
        Queue<Integer> red = new LinkedList<Integer>();

        int brojac = 0;

        for(int stranica : stranice){
            if(!red.contains(stranica)){
                if(red.size()==kapacitet){
                    int obrisani = red.poll();
                    //System.out.println("Uklanjamo " + obrisani);
                    brojac++;
                }
                red.offer(stranica);
                //System.out.println("Dodali smo stranicu " + stranica);
            }else{
                //System.out.println("Staniva " + stranica + " je vecu u redu");
                red.remove((Integer) stranica);
                red.offer(stranica);
            }
        }
        System.out.println("Ukupno zamjena " + brojac);

    }

    static void main(String[] args) {
        Random rand = new Random();
        int[] stranice = new int[10000];
        for (int i = 0; i < 10000; i++) {
            stranice[i] = rand.nextInt(10);
        }
        simulacijaFIFO(stranice, 8);
        simulacijaLRU(stranice, 8);
    }
}
