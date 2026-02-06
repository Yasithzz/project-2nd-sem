public class Devilled extends Bites{

    public Devilled( String name, double price, String potion) {
        super(price, name, potion);
    }
    public void print_devilled(){
        System.out.println("       " + getName() + "   " + getPotion() + "       Rs " + getPrice());
    }
}
