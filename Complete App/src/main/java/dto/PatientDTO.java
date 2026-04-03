package dto;

public class PatientDTO {

    private String name;
    private int age;
    private String medicalData;

    public PatientDTO() {}

    public PatientDTO(String name, int age, String medicalData) {
        this.name = name;
        this.age = age;
        this.medicalData = medicalData;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getMedicalData() { return medicalData; }
    public void setMedicalData(String medicalData) { this.medicalData = medicalData; }
}