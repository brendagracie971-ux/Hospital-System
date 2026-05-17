package model;

public class Doctor {

    private int id;
    private String name;
    private String specialization;
    private String schedule;
    private int userId;

    public Doctor(int id, String name, String specialization, String schedule, int userId) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.schedule = schedule;
        this.userId = userId;
    }
    
    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public String getSchedule() { return schedule; }
    public int getUserId() { return userId; }

    @Override
    public String toString() {
        return name;
    }
}