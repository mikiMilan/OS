package vjezbe8;

public class MemoryBlock {
    private int adresa;
    private int size;
    private boolean allocated;

    public MemoryBlock(int adresa, int size, boolean allocated) {
        this.adresa = adresa;
        this.size = size;
        this.allocated = allocated;
    }

    public int getAdresa() {
        return adresa;
    }

    public void setAdresa(int adresa) {
        this.adresa = adresa;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public boolean isAllocated() {
        return allocated;
    }

    public void setAllocated(boolean allocated) {
        this.allocated = allocated;
    }

    @Override
    public String toString() {
        return "\n\tMemoryBlock{" +
                "adresa=" + adresa +
                ", size=" + size +
                ", allocated=" + allocated +
                '}';
    }
}
