package vjezbe9;

public class Page {

    private int pageNumber;
    private String processId;
    private boolean inMemory;
    private long lastUsedTime;
    private byte[] data;

    public Page(int pageNumber, String processId) {
        this.pageNumber = pageNumber;
        this.processId = processId;
        this.inMemory = false; // nije na ram-u
        this.lastUsedTime = System.currentTimeMillis();
        this.data = new byte[4096]; //4KB
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(int pageNumber) {
        this.pageNumber = pageNumber;
    }

    public String getProcessId() {
        return processId;
    }

    public void setProcessId(String processId) {
        this.processId = processId;
    }

    public boolean isInMemory() {
        return inMemory;
    }

    public void setInMemory(boolean inMemory) {
        this.inMemory = inMemory;
    }

    public long getLastUsedTime() {
        return lastUsedTime;
    }

    public void updateLastUsedTime() {
        this.lastUsedTime = System.currentTimeMillis();;
    }

    @Override
    public String toString() {
        return "Page{" +
                "pageNumber=" + pageNumber +
                ", processId='" + processId + '\'' +
                ", inMemory=" + inMemory +
                ", lastUsedTime=" + lastUsedTime +
                '}';
    }
}
