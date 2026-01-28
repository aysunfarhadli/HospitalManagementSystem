package hospital;

public class EmergencyPatient extends Patient {
    private int priorityLevel;

    public EmergencyPatient(int id, String name, String illness, int priorityLevel) {
        super(id, name, illness);
        this.priorityLevel = priorityLevel;
    }

    public int getPriorityLevel() {
        return priorityLevel ;
    }

    @Override
    public String toString() {
        return " Emergency Patient [ID=" + getId()
                + ", Priority=" + priorityLevel            +
                ", Illness=" + getIllness() + "]";}
}

