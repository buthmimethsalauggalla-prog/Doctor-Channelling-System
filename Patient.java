public class Patient {

    private String name;
    private String mobileNumber;
    private String email;
    private String city;
    private int age;
    private String medicalHistory;

    public Patient(String name, String mobileNumber, String email,
                   String city, int age, String medicalHistory) {

        this.name = name;
        this.mobileNumber = mobileNumber;
        this.email = email;
        this.city = city;
        this.age = age;
        this.medicalHistory = medicalHistory;
    }

    public String getName() {
        return name;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getCity() {
        return city;
    }

    public int getAge() {
        return age;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    @Override
    public String toString() {

        return "Name: " + name +
                ", Mobile: " + mobileNumber +
                ", Email: " + email +
                ", City: " + city +
                ", Age: " + age +
                ", Medical History: " + medicalHistory;
    }
}