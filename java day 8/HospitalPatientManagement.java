abstract class Patient {
    private final String patientId;
    private final String name;

    Patient(String patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    abstract double calculateTreatmentCharge();

    void displayRecord() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient name: " + name);
        System.out.printf("Treatment charge: %.2f%n", calculateTreatmentCharge());
    }
}

class Inpatient extends Patient {
    private final int days;
    private final double dailyCharge;
    private final double roomCharge;

    Inpatient(String id, String name, int days, double dailyCharge, double roomCharge) {
        super(id, name);
        this.days = days;
        this.dailyCharge = dailyCharge;
        this.roomCharge = roomCharge;
    }

    @Override
    double calculateTreatmentCharge() {
        return days > 0 ? days * (dailyCharge + roomCharge) : 0;
    }
}

class Outpatient extends Patient {
    private final double consultationFee;
    private final double medicineFee;

    Outpatient(String id, String name, double consultationFee, double medicineFee) {
        super(id, name);
        this.consultationFee = consultationFee;
        this.medicineFee = medicineFee;
    }

    @Override
    double calculateTreatmentCharge() {
        return consultationFee + medicineFee;
    }
}

public class HospitalPatientManagement {
    public static void main(String[] args) {
        Patient inpatient = new Inpatient("P101", "Kumar", 3, 1500, 1000);
        Patient outpatient = new Outpatient("P102", "Meena", 500, 750);

        inpatient.displayRecord();
        System.out.println();
        outpatient.displayRecord();
    }
}
