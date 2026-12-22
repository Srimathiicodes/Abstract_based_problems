
abstract class Patient {

    final int patientId;
    String name;

    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    abstract double calculateTreatmentCharge();

    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
    }
}

class Inpatient extends Patient {

    double roomCharge;
    double treatmentFee;

    Inpatient(int patientId, String name,
              double roomCharge, double treatmentFee) {

        super(patientId, name);
        this.roomCharge = roomCharge;
        this.treatmentFee = treatmentFee;
    }

    @Override
    double calculateTreatmentCharge() {
        return roomCharge + treatmentFee;
    }
}

class Outpatient extends Patient {

    double consultationFee;
    double medicineFee;

    Outpatient(int patientId, String name,
               double consultationFee, double medicineFee) {

        super(patientId, name);
        this.consultationFee = consultationFee;
        this.medicineFee = medicineFee;
    }

    @Override
    double calculateTreatmentCharge() {
        return consultationFee + medicineFee;
    }
}

public class Hospital {
    public static void main(String[] args) {

        Inpatient in = new Inpatient(101, "Arun", 5000, 3000);

        Outpatient out = new Outpatient(102, "Priya", 500, 1000);

        System.out.println("Inpatient Details");
        in.displayDetails();
        System.out.println("Treatment Charge: " +
                           in.calculateTreatmentCharge());

        System.out.println();

        System.out.println("Outpatient Details");
        out.displayDetails();
        System.out.println("Treatment Charge: " +
                           out.calculateTreatmentCharge());
    }
}
