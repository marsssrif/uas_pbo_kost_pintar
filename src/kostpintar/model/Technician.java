package kostpintar.model;

/**
 * Merepresentasikan teknisi atau penjaga kos yang menangani tiket perbaikan fasilitas.
 */
public class Technician extends User {
    private String specialty;

    public Technician(String userId, String name, String phone, String specialty) {
        super(userId, name, phone);
        this.specialty = specialty;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    @Override
    public String getRole() {
        return "Teknisi (" + specialty + ")";
    }
}
