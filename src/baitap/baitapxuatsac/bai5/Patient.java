package baitap.baitapxuatsac.bai5;

public class Patient {
    private String id;
    private String fullName;
    private int age;
    private String diagnosis;

    public Patient() {
    }

    public Patient(String id, String fullName, int age, String diagnosis) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.diagnosis = diagnosis;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public void displayInfo(){
        System.out.println("ID: " + this.id + " | " + "Fullname: " + this.fullName + " | " + "Age: " + age + " | " + "Diagnosis: " + this.diagnosis);
    }
}
