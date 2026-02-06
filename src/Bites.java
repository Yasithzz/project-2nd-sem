public class Bites implements Bar{
    private double price;
    private String name;
    private String potion;

    public Bites(double price, String name, String potion) {
        this.price = price;
        this.name = name;
        this.potion = potion;
    }
    public double getPrice() {
        return price;
    }
    public String getName() {
        return name;
    }
    public String getPotion() {
        return potion;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPotion(String potion) {
        this.potion = potion;
    }

}
