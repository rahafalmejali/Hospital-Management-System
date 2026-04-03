package model;

public class Patient {

    private int id;
    private String name;
    private int age;
    private String encryptedData;

    public Patient() {}

    public Patient(int id, String name, int age, String encryptedData) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.encryptedData = encryptedData;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getEncryptedData() { return encryptedData; }
    public void setEncryptedData(String encryptedData) { this.encryptedData = encryptedData; }
}