public class Doctor {

    private String doctorId;
    private String name;
    private String specialization;
    private String availableTime;
    private double consultationFee;

    public Doctor(String doctorId, String name,
                  String specialization,
                  String availableTime,
                  double consultationFee) {

        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.availableTime = availableTime;
        this.consultationFee = consultationFee;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getAvailableTime() {
        return availableTime;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Override
    public String toString() {

        return "Doctor ID: " + doctorId +
                ", Name: " + name +
                ", Specialization: " + specialization +
                ", Available Time: " + availableTime +
                ", Consultation Fee: Rs. " + consultationFee;
    }
}