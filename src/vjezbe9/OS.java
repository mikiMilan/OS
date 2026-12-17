package vjezbe9;

public class OS {

    static void main(String[] args) {
        RAM ram = new RAM(3); // RAM sa 3 frejma
        SSD ssd = new SSD(10); // SSD sa 10 stranica

        MMU mmu = new MMU(ram, ssd);

        mmu.initializeRAM();
        CPU cpu = new CPU(mmu);

        cpu.accessPage(1);
        cpu.accessPage(2);
        cpu.accessPage(3);
        cpu.accessPage(1);
        cpu.accessPage(4);
    }
}
