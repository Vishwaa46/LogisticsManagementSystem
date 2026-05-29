public class Driver {

    private int driverId;
    private String name;
    private String licenseNumber;
    private String phone;
    private int experience;

    // Constructor
    public Driver(String name, String licenseNumber,
                  String phone, int experience) {

        this.name = name;
        this.licenseNumber = licenseNumber;
        this.phone = phone;
        this.experience = experience;
    }

    // GETTERS

    public int getDriverId() {
        return driverId;
    }

    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public String getPhone() {
        return phone;
    }

    public int getExperience() {
        return experience;
    }

    // SETTERS

    public void setDriverId(int driverId) {
        this.driverId = driverId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }
}