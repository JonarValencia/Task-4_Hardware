class Laptop extends Hardware {
    public Laptop(String brand, int spec) { super(brand, spec); }
    @Override
    public String getFormattedSpec() { return spec + "GB RAM"; }
}
