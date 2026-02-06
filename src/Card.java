import java.util.Arrays;
import java.util.Objects;

public class Card extends Payment{


    public static double calculatePayment(Billing_items[] billItem){
        double amount= 0;
        long count_bill_item = Arrays.stream(billItem).filter(Objects::nonNull).count();
        for (int i=0; i<count_bill_item; i++){
            amount= amount + billItem[i].getItemPrice();
        }
        amount=amount * serviceCharge + 20;
        return amount;
    }
}
