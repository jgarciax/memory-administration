
public class Partition {

    private int id;
    private int capacity;
    private boolean occupied;
    private String task;

    public Partition(int id, int capacity) {
        this.id = id;
        this.capacity = capacity;
        this.occupied = false;
        this.task = "";
    }

    public int getId() {
        return id;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
        this.occupied = true;
    }
}