package vjezbe9;

public class MMU {

    private final RAM ram;
    private final SSD ssd;

    public MMU(RAM ram, SSD ssd) {
        this.ram = ram;
        this.ssd = ssd;
    }

    public void initializeRAM(){
        System.out.println("Inicijalizacija ram-a...");
        for (int i = 0; i < ram.getFrameCount(); i++) {
            if(ssd.containsPage(i)){
                ram.loadPageIntoFrame(ssd.getPage(i));
            }
        }
        ram.printFrames();
    }
}
