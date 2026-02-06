public class Lion extends Beer{

    public Lion(String name, double price, double volume, String companyName) {
        super(name, price, volume, companyName);
    }
    public void print_lion(){
        System.out.println("     " + this.getName() + " Volume " + this.getVolume() + " " + this.getCompanyName() + " " + this.getPrice() + " " );
    }
}
