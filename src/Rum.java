public class Rum extends Liquor {

    public Rum(String name, double price, double volume, String companyName) {
        super(name, price, volume, companyName);
    }

    public void print_rum(){
        System.out.println(" " + getName() + " Rs. " + getPrice() + "    Volume : " + getVolume() + "  " + getCompanyName());
    }
}
