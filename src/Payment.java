//import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Objects;

public class Payment implements Bar{

    static final double serviceCharge= 110.00/100;

    public static double calculatePayment(Billing_items[] billItem){
        double amount= 0;
        long count_bill_item = Arrays.stream(billItem).filter(Objects::nonNull).count();
        for (int i=0; i<count_bill_item; i++){
            amount= amount + billItem[i].getItemPrice() * billItem[i].getItemQuantity();
        }
        amount=amount * serviceCharge;
        return amount;
    }
}
