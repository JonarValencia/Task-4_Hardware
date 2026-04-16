abstract class Hardware {
    protected String brand;
    protected int spec;

    public Hardware(String brand, int spec) {
        this.brand = brand;
        this.spec = spec;
    }

    public abstract String getFormattedSpec();
}