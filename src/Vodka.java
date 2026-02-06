public class Vodka extends Liquor {
    private String flavour;


    public Vodka(String name, double price, double volume, String companyName, String flavour) {
        super(name, price, volume,companyName);
        this.flavour = flavour;
    }
    public String getFlavour() {
        return flavour;
    }
    public void setFlavour(String flavour) {
        this.flavour = flavour;
    }

    public void print_vodka(){
      System.out.println("     " + getName() + " Volume: " + getVolume() + "Flavour: " + getFlavour() +"   Rs. " + getPrice()  );
    }
}
