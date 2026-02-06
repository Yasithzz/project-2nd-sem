public class Soft_drink implements Bar{
    private String name;
    private double price;
    private String ltr;

    public Soft_drink(String name, double price, String ltr) {
        this.name = name;
        this.price = price;
        this.ltr = ltr;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getLtr() {
        return ltr;
    }
    public void setLtr(String ltr) {
        this.ltr = ltr;
    }
}
