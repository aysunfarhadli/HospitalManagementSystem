package hospital;

public class Patient {
    private int id;
    private String name;
    private String illness;

    public Patient(int id, String name, String illness) {
        this.id = id;
        this.name = name;
        this.illness = illness;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getIllness() {
        return illness;
    }

    public void setIllness(String illness) {
        this.illness = illness;
    }

    @Override
    public  String toString() {
        return  "Patient [ID=" + id + ", Name=" + name + ", Illness=" + illness + "]";}
}


