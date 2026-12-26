/*Problem statement:

15. A hospital management system maintains information at different levels.
Hospital contains:
• Hospital name
• Location
Doctor contains:
• Doctor ID
• Doctor name
• Specialization
Surgeon contains:
• Surgery type
• Operation theatre number
Create a Surgeon object and display information inherited from all levels.
Test Case:
----- Hospital Information -----
Hospital Name: Apollo Hospital
Location: Kolkata
----- Doctor Information -----
Doctor ID: 101
Doctor Name: Dr. Anirban Sen
Specialization: Cardiology
----- Surgeon Information -----
Surgery Type: Heart Bypass Surgery
Operation Theatre Number: 3*/

//Source Code:

class Hospital {
    String hospitalName;
    String location;

    Hospital(String hospitalName, String location) {
        this.hospitalName = hospitalName;
        this.location = location;
    }

    void displayHospitalInfo() {
        System.out.println("Hospital Information");
        System.out.println("Hospital Name: " + hospitalName);
        System.out.println("Location: " + location);
    }
}

class Doctor extends Hospital {
    int doctorId;
    String doctorName;
    String specialization;

    Doctor(String hospitalName, String location, int doctorId, String doctorName, String specialization) {
        super(hospitalName, location);
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.specialization = specialization;
    }

    void displayDoctorInfo() {
        System.out.println("Doctor Information");
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Doctor Name: " + doctorName);
        System.out.println("Specialization: " + specialization);
    }
}

class Surgeon extends Doctor {
    String surgeryType;
    int operationTheatreNumber;

    Surgeon(String hospitalName, String location, int doctorId, String doctorName, String specialization, String surgeryType, int operationTheatreNumber) {
        super(hospitalName, location, doctorId, doctorName, specialization);
        this.surgeryType = surgeryType;
        this.operationTheatreNumber = operationTheatreNumber;
    }

    void displaySurgeonInfo() {
        displayHospitalInfo();
        displayDoctorInfo();
        System.out.println("Surgeon Information");
        System.out.println("Surgery Type: " + surgeryType);
        System.out.println("Operation Theatre Number: " + operationTheatreNumber);
    }
}

public class Main {
    public static void main(String[] args) {
        Surgeon s = new Surgeon(
            "Apollo Hospital",
            "Kolkata",
            101,
            "Dr. Anirban Sen",
            "Cardiology",
            "Heart Bypass Surgery",
            3
        );
        s.displaySurgeonInfo();
    }
}
