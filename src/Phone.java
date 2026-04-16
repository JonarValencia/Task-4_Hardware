class Phone extends Hardware {
    public Phone(String brand, int spec) { super(brand, spec); }
    @Override
    public String getFormattedSpec() { return spec + " Megapixels"; }
}