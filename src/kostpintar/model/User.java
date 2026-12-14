package kostpintar.model;

/**
 * Abstract class untuk seluruh aktor pengguna sistem Kost Pintar.
 */
public abstract class User {
    private final String userId;
    private String name;
    private String phone;

    public User(String userId, String name, String phone) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID tidak boleh kosong.");
        }
        setName(name);
        setPhone(phone);
        this.userId = userId.trim();
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong.");
        }
        this.name = name.trim();
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Nomor telepon tidak boleh kosong.");
        }
        this.phone = phone.trim();
    }

    public abstract String getRole();

    public String getProfileSummary() {
        return String.format("[%s] %s - %s (%s)", userId, getRole(), name, phone);
    }
}
