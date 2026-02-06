public class Billing_items implements Bar{
    private String itemName;
    private double itemPrice;
    private int itemQuantity;
    public Billing_items(String itemName, double itemPrice, int itemQuantity) {
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        this.itemQuantity = itemQuantity;
    }
    public String getItemName() {
        return itemName;
    }
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }
    public double getItemPrice() {
        return itemPrice;
    }
    public void setItemPrice(double itemPrice) {
        this.itemPrice = itemPrice;
    }

    public int getItemQuantity() {
        return itemQuantity;
    }
    public void setItemQuantity(int itemQuantity) {
        this.itemQuantity = itemQuantity;
    }

    public void print_bill_items(){
        System.out.printf("\n       Item Name:  %s            Item Price: %f",this.getItemName(),this.getItemPrice());
    }

}
