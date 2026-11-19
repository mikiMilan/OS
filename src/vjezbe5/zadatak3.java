package vjezbe5;

import java.util.concurrent.Semaphore;

class Lift{

    Semaphore s = new Semaphore(3);

    public void ulazak(String ime) throws InterruptedException{
        System.out.println("Osoba " + ime + " ceka ulazak u lift");
        s.acquire();
        System.out.println("Osoba " + ime + " je usla u lift");
    }

    public void izlazak(String ime){
        System.out.println("Osoba " + ime + " je izasla iz lifta");
        s.release();

    }

}

class Osoba extends Thread{

    String ime;
    Lift lift;

    public Osoba(String ime, Lift l) {
        this.ime = ime;
        this.lift = l;
    }

    @Override
    public void run() {
        try {
            lift.ulazak(ime);
            sleep(6000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        lift.izlazak(ime);
    }
}

public class zadatak3 {

    public static void main(String[] args) {

        Lift l = new Lift();

        for (int i=0; i<10; i++){
            Osoba o = new Osoba("Miki " + (i + 1), l);
            o.start();
        }



    }

}
