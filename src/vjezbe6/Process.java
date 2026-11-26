package vjezbe6;

public class Process {

    private int id;
    private String name;
    private ProcessState state;
    private float burstTime;
    private float remainingTime;
    private String code;

    public Process(int id, String name) {
        this.id = id;
        this.name = name;
        state = ProcessState.NEW;
    }

    public Process(int id, String name, float burstTime, String code) {
        this.id = id;
        this.name = name;
        this.burstTime = burstTime;
        this.remainingTime = burstTime;
        this.code = code;
    }

    public int getId(){
        return this.id;
    }

    public ProcessState getState() {
        return state;
    }

    public void setState(ProcessState state) {
        this.state = state;
    }

    public float getBurstTime() {
        return burstTime;
    }

    public void setBurstTime(float burstTime) {
        this.burstTime = burstTime;
    }

    public float getRemainingTime() {
        return remainingTime;
    }

    public void setRemainingTime(float remainingTime) {
        this.remainingTime = remainingTime;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return  "Proces: " + id + ", name: " + name + ", remaining time: " + remainingTime;
    }
}
