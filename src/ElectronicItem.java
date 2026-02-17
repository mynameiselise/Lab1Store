public class ElectronicItem extends CISItem {
    private int storageCapacity;
    private String model;
    private String make;
    private String operatingSystem;

    public ElectronicItem(String name, String location, int price, String description,
                          int storageCapacity, String model, String make, String operatingSystem) {
        super(name, location, price, description);
        this.storageCapacity = storageCapacity;
        this.model = model;
        this.make = make;
        this.operatingSystem = operatingSystem;
    }

    public int getStorageCapacity() {
        return storageCapacity;
    }

    public String getModel() {
        return model;
    }

    public String getMake() {
        return make;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    public void setStorageCapacity(int storageCapacity) {
        this.storageCapacity = storageCapacity;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public void setOperatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
    }

    @Override
    public String toString() {
        return "ElectronicItem{" +
                "storageCapacity=" + storageCapacity +
                ", model='" + model + '\'' +
                ", make='" + make + '\'' +
                ", operatingSystem='" + operatingSystem + '\'' +
                ", base=" + super.toString() +
                '}';
    }
}
