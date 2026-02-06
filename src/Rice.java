public class Rice extends Bites{

    public Rice(String name, double price, String potion ) {
        super(price, name, potion);

    }

    public void print_rice(){
        System.out.println(" " + getName() + "  " + getPotion() + " Rs. " + getPrice());
    }
}
