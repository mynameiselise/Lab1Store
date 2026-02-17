public class Arduino extends ElectronicItem {
    private String version;

    public Arduino(String name, String location, int price, String description,
                   int storageCapacity, String model, String make, String operatingSystem,
                   String version) {
        super(name, location, price, description, storageCapacity, model, make, operatingSystem);
        this.version = version;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    @Override
    public String toString() {
        return "Arduino{" +
                "version='" + version + '\'' +
                ", base=" + super.toString() +
                '}';
    }
}
