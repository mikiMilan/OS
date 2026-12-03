package vjezbe8;


import java.util.ArrayList;

class ManagerMemory{
    private int total;
    private ArrayList<MemoryBlock> memory;

    public ManagerMemory(int total, int sizeBlock) {
        this.total = total;
        memory = new ArrayList<MemoryBlock>();
        for (int i = 0; i < total ; i += sizeBlock)
            memory.add(new MemoryBlock(i, sizeBlock, false));
    }

    public boolean allocate(int size){
        for(MemoryBlock mb : memory){
            if(!mb.isAllocated() && mb.getSize()>=size){
                mb.setAllocated(true);
                return true;
            }
        }
        return false;
    }

    public boolean deallocate(int address){
        for (MemoryBlock mb : memory){
            if(address == mb.getAdresa()){
                if (mb.isAllocated()){
                    mb.setAllocated(false);
                }else{
                    System.out.println("Memoriski blok " + mb + " je vec slobodan!");
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "ManagerMemory{" +
                "\ntotal=" + total +
                ", \nmemory=" + memory +
                "\n}\n";
    }
}

public class zadatak1 {
    static void main(String[] args) {
        ManagerMemory mm = new ManagerMemory(100, 20);
        System.out.print(mm);

        boolean status = mm.allocate(18);
        System.out.println(status);
        status = mm.allocate(15);
        System.out.println(status);
        status = mm.allocate(22);
        System.out.println(status);

        System.out.print(mm);

        mm.deallocate(0);
        mm.deallocate(40);

        System.out.print(mm);
    }
}
