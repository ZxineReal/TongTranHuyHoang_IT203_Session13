package baitap.baitapgioi.bai4;

public class Main {
    static void main() {
        EmergencyRoom hospital = new EmergencyRoom();
        hospital.emergencyCheckIn("A");
        hospital.emergencyCheckIn("B");
        hospital.emergencyCheckIn("C");

        hospital.treatPatient();
        hospital.treatPatient();
        hospital.treatPatient();
    }
}
