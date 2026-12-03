package vjezbe8;


import java.util.ArrayList;

class ManagerMemory2{
    private int total;
    private ArrayList<MemoryBlock> memory;

    public ManagerMemory2(int total) {
        this.total = total;
        memory = new ArrayList<MemoryBlock>();
        memory.add(new MemoryBlock(0, total, false));
    }

    public void allocate(int size){
        for (MemoryBlock mb : memory){
            if(!mb.isAllocated() && mb.getSize()>=size){
                mb.setAllocated(true);

                if(mb.getSize()>size){
                    memory.add(new MemoryBlock(
                            mb.getAdresa() + size,
                            mb.getSize() - size,
                            false
                    ));
                    mb.setSize(size);
                }
                System.out.println("Rezervisali smo memoriju na adresi " + mb.getAdresa());
                return;
            }
        }
        System.out.println("Nemamo slobodne memorije!");
    }

    public void deallocate(int address){
        for (MemoryBlock mb : memory){
            if (mb.getAdresa() == address){
                mb.setAllocated(false);
                margeFree();
                return;
            }
        }
    }

    private void margeFree(){
        for (int i = memory.size()-2; i >= 0 ; i--) {
            MemoryBlock mb1 = memory.get(i);
            MemoryBlock mb2 = memory.get(i+1);
            if (!mb1.isAllocated() && !mb2.isAllocated()){
                mb1.setSize(mb1.getSize() + mb2.getSize());
                memory.remove(i+1);
            }
        }
    }

    @Override
    public String toString() {
        return "ManagerMemory{" +
                "\ntotal=" + total +
                ", \nmemory=" + memory +
                "\n}\n";
    }
}

public class zadatak2 {

    static void main(String[] args) {
        ManagerMemory2 mm2 = new ManagerMemory2(100);
        System.out.print(mm2);

        mm2.allocate(15);
        mm2.allocate(12);
        mm2.allocate(40);
        mm2.allocate(89);
        mm2.allocate(8);

        System.out.print(mm2);

        mm2.deallocate(15);
        mm2.deallocate(27);
        mm2.deallocate(0);
        mm2.deallocate(67);

        System.out.print(mm2);

    }
}
