public class Liquor implements Bar{ private  String name;
   private double price;
   private double volume;
   private String companyName;

   public Liquor(String name, double price, double volume, String companyName) {
       this.name = name;
       this.price = price;
       this.volume = volume;
       this.companyName = companyName;
   }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }
    public String getCompanyName() {
       return companyName;
    }
    public void setCompanyName(String companyName) {
       this.companyName = companyName;
    }


}
