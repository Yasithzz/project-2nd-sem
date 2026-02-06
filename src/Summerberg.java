public class Summerberg extends Beer{
    private String flavour;

    public Summerberg(String flavour, String name, double price, double volume, String companyName) {
        super(name,price,volume,companyName);
        this.flavour = flavour;

    }
    public String getFlavour() {
        return flavour;
    }
    public void setFlavour(String flavour) {
        this.flavour = flavour;
    }

    public void print_summerberg(){
        System.out.println("     " + getName() + "    " + getFlavour() + "    Volume: " + getVolume() + "   " + getCompanyName()  + "          Rs. " + getPrice() );
    }
}

