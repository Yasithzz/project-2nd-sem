public class Kottu extends Bites{



    public Kottu(String name, double price,  String potion) {
        super(price, name, potion);

    }

    public void print_kottu(){
        System.out.println(" " + getName() + " " + getPotion() + " Rs. " + getPrice() );
    }

}
