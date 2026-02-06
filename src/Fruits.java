public class Fruits extends Bites{

    public Fruits(String name,double price, String potion) {
        super(price, name, potion);
    }

    public void print_fruits(){
        System.out.println("       " + getName() + "   " + getPotion()+ "     Rs " + getPrice() );
    }
}
