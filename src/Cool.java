public class Cool extends Soft_drink{

    public Cool(String name, double price,String ltr) {
        super(name, price,ltr);
    }

    public void print_cool(){
        System.out.println("   "+ getName() + "  " +getLtr() + "    Rs. "+ getPrice());
    }
    @Override
    public double getPrice() {
        return super.getPrice() + 50;
    }
}

