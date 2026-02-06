public class Noncool extends Soft_drink{
    public Noncool(String name, double price, String ltr) {
        super(name, price,ltr);
    }

    public void print_noncool(){
        System.out.println("  " + getName() + " " + getLtr() + "   Rs. " + getPrice() );
    }
}
