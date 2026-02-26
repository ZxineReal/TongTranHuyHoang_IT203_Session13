package baitap.baitapgioi.bai4;

import java.util.LinkedList;

public class EmergencyRoom {
    private LinkedList<String> patientList = new LinkedList<>();

    public void patientCheckIn(String name) {
        patientList.addLast(name);
    }

    public void emergencyCheckIn(String name) {
        patientList.addFirst(name);
    }

    public void treatPatient() {
        if (patientList.isEmpty()) {
            System.out.println("Không còn bệnh nhân.");
            return;
        }

        String patient = patientList.removeFirst();

        System.out.println("Đang khám: " + patient);
    }
}
