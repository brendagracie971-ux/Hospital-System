package model;

public class Patient {

    private int id;
    private String name;
    private int age;
    private String gender;
    private String contact;
    private int userId;

    public Patient(int id, String name, int age, String gender, String contact, int userId) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
        this.userId = userId;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getContact() { return contact; }
    public int getUserId() { return userId; }
}