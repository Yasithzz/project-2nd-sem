import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;

public class Main  {

    static Rum[] rums = new Rum[10];
    static Vodka[] vodkas = new Vodka[10];
    static Summerberg[] summerbergs = new Summerberg[10];
    static Lion[] lions = new Lion[10];
    static Kottu[] kottus = new Kottu[10];
    static Rice[] rices = new Rice[10];
    static Fruits[] fruits = new Fruits[10];
    static Devilled[] devilleds = new Devilled[10];
    static Noncool[] noncools = new Noncool[10];
    static Cool[] cools = new Cool[10];
    static Billing_items[] bill_items =new Billing_items[10];
    static int choice;
    static int choice1;
    static int quantity=1;

    public static void main(String[] args) {

       // System.out.println("Hello world!");
        Scanner scanner = new Scanner(System.in);



        rums[0]=new Rum("TRum2",4000.00,40.00,"Rockland");
        rums[1]=new Rum("TRum3",3000.00,40.00,"Rockland");

        vodkas[0]=new Vodka("All blue",3900.00,39.5,"rockland","apple");
        vodkas[1]=new Vodka("Celebration",4200.00,40.00,"rockland","orange");

        summerbergs[0]=new Summerberg("Blue berry","summerberge",750.00,4.4,"abcd");
        summerbergs[1]=new Summerberg("Grapes","summerberge",1200.00,4.4,"abcd");

        lions[0]=new Lion("Lion stout",750.00,8.8,"lion");
        lions[1]=new Lion("lion strong",1200.00,8.8,"lion");

        kottus[0] = new Kottu("Chicken Koththu",1000.00,"Large");
        kottus[1] = new Kottu("Chicken Koththu",800.00,"Small");

        rices[0]=new Rice("Chicken mixed",1200.00,"large");
        rices[1]=new Rice("chicken mixed",850.00,"small");

        fruits[0]=new Fruits("Apple",500.00,"large");
        fruits[1]=new Fruits("Apple",300.00,"small");

        devilleds[0]=new Devilled("Chicken",1200.00,"large");
        devilleds[1]=new Devilled("chicken",800.00,"small");

        cools[0]=new Cool("Coca Cola",450,"2L");
        cools[1]=new Cool("Coca Cola",300,"1L");

        noncools[0]=new Noncool("Coca Cola",450,"2L");
        noncools[1]=new Noncool("Coca Cola",300,"1L");

        int index=0;
        
        while(true){


            int itemIndex;
            String itemName;
            double itemPrice;



            System.out.println("---------------WINE STORE----------------");
            System.out.println("       1:  Soft Drinks     ");
            System.out.println("       2:  Bites     ");
            System.out.println("       3:  Liquor   ");
            System.out.println("       4:  Print Bill   ");
            System.out.println("       0:  Exit   ");
            System.out.println("      What do you want to buy?");

            choice = scanner.nextInt();


            switch(choice){
                case 1:
                    System.out.println("    1:  Cool ");
                    System.out.println("    2:  Non Cool");
                    System.out.println("   Enter your choice");
                    choice = scanner.nextInt();
                    switch(choice){
                        case 1:
                            long count_cools = Arrays.stream(cools).filter(Objects::nonNull).count();
                            for (int i=0;i<count_cools;i++){
                                System.out.print(i+1 +" :");cools[i].print_cool();
                            }
                            System.out.println("Do you want to buy? yes : 1  / No : 0");
                            choice1 = scanner.nextInt();
                            if (choice1==1){

                                itemIndex=buy(scanner)-1;
                                getQuantity(scanner);
                                itemName=cools[itemIndex].getName();
                                itemPrice=cools[itemIndex].getPrice();
                                add_bill_item(itemName,itemPrice,index,quantity);
                                index++;

                            }
                            break ;





                        case 2:
                            long count_noncools = Arrays.stream(noncools).filter(Objects::nonNull).count();
                            for (int i=0;i<count_noncools;i++){
                                System.out.print(i+1 +" :");noncools[i].print_noncool();
                            }
                            System.out.println("Do you want to buy? yes : 1  / No : 0");
                            choice1 = scanner.nextInt();
                            if (choice1==1){

                                itemIndex=buy(scanner)-1;
                                getQuantity(scanner);
                                itemName=noncools[itemIndex].getName();
                                itemPrice=noncools[itemIndex].getPrice();
                                add_bill_item(itemName,itemPrice,index,quantity);
                                index++;
                            }

                            break ;


                        default:
                            System.out.println("    invalid input");

                    }

                break;
                case 2:
                    System.out.println("    1:  Rice ");
                    System.out.println("    2:  Koththu");
                    System.out.println("    3:  Deviled");
                    System.out.println("    4:  Fruits");
                    System.out.println("      What do you want to buy?");
                    choice = scanner.nextInt();
                        switch(choice){
                            case 1:
                                long count_rice = Arrays.stream(rices).filter(Objects::nonNull).count();
                                for (int i=0;i<count_rice;i++){
                                    System.out.print(i+1 +" :"); rices[i].print_rice();
                                }
                                System.out.println("\n");
                                System.out.println("Do you want to buy? yes : 1  / No : 0");
                                choice1 = scanner.nextInt();
                                if (choice1==1){

                                    itemIndex=buy(scanner)-1;
                                    getQuantity(scanner);
                                    itemName=rices[itemIndex].getName();
                                    itemPrice=rices[itemIndex].getPrice();
                                    add_bill_item(itemName,itemPrice,index,quantity);
                                    index++;
                                }

                                break ;



                            case 2:
                                long count_kottu = Arrays.stream(kottus).filter(Objects::nonNull).count();
                                for (int i=0;i< count_kottu;i++){
                                    System.out.print(i+1 +" :");kottus[i].print_kottu();
                                }
                                System.out.println("\n");
                                System.out.println("Do you want to buy? yes : 1  / No : 0");
                                choice1 = scanner.nextInt();
                                if (choice1==1){

                                    itemIndex=buy(scanner)-1;
                                    getQuantity(scanner);
                                    itemName=kottus[itemIndex].getName();
                                    itemPrice=kottus[itemIndex].getPrice();
                                    add_bill_item(itemName,itemPrice,index,quantity);
                                    index++;
                                }


                                break ;


                            case 3:
                                long count_devilled = Arrays.stream(devilleds).filter(Objects::nonNull).count();
                                for (int i=0;i< count_devilled;i++){
                                    System.out.print(i+1 +" :");devilleds[i].print_devilled();
                                }
                                System.out.println("\n");
                                System.out.println("Do you want to buy? yes : 1  / No : 0");
                                choice1 = scanner.nextInt();
                                if (choice1==1){

                                    itemIndex=buy(scanner)-1;
                                    getQuantity(scanner);
                                    itemName=devilleds[itemIndex].getName();
                                    itemPrice=devilleds[itemIndex].getPrice();
                                    add_bill_item(itemName,itemPrice,index,quantity);
                                    index++;
                                }



                                break;
                            case 4:
                                long count_fruits = Arrays.stream(fruits).filter(Objects::nonNull).count();
                                for (int i=0;i< count_fruits;i++){
                                    System.out.print(i+1 +" :");fruits[i].print_fruits();
                                }
                                System.out.println("\n");
                                System.out.println("Do you want to buy? yes : 1  / No : 0");
                                choice1 = scanner.nextInt();
                                if (choice1==1){

                                    itemIndex=buy(scanner)-1;
                                    getQuantity(scanner);
                                    itemName=fruits[itemIndex].getName();
                                    itemPrice=fruits[itemIndex].getPrice();
                                    add_bill_item(itemName,itemPrice,index,quantity);
                                    index++;
                                }

                                break;

                            default:
                                System.out.println("    invalid input");
                                break;
                        }
                break;

                case 3:
                    System.out.println("    1:  Rum");
                    System.out.println("    2:  Vodka");
                    System.out.println("    3:  Beer");
                    System.out.println("      What do you want to buy?");
                    choice = scanner.nextInt();
                        switch(choice){
                            case 1:
                                long count_rums = Arrays.stream(rums).filter(Objects::nonNull).count();
                                 for(int i=0; i<count_rums; i++){
                                     System.out.print(i+1 +" :");rums[i].print_rum();
                                 }
                                System.out.println("\n");
                                System.out.println("Do you want to buy? yes : 1  / No : 0");
                                choice1 = scanner.nextInt();
                                if (choice1==1){

                                    itemIndex=buy(scanner)-1;
                                    getQuantity(scanner);
                                    itemName=rums[itemIndex].getName();
                                    itemPrice=rums[itemIndex].getPrice();
                                    add_bill_item(itemName,itemPrice,index,quantity);
                                    index++;
                                }

                                 break;

                            case 2:
                                long count_vodkas = Arrays.stream(vodkas).filter(Objects::nonNull).count();
                                for(int i=0; i<count_vodkas; i++){
                                    System.out.print(i+1 +" :");vodkas[i].print_vodka();
                                }
                                System.out.println("\n");
                                System.out.println("Do you want to buy? yes : 1  / No : 0");
                                choice1 = scanner.nextInt();
                                if (choice1==1){

                                    itemIndex=buy(scanner)-1;
                                    getQuantity(scanner);
                                    itemName=vodkas[itemIndex].getName();
                                    itemPrice=vodkas[itemIndex].getPrice();
                                    add_bill_item(itemName,itemPrice,index,quantity);
                                    index++;
                                }

                                break;

                            case 3:
                                long count_summerbergs = Arrays.stream(summerbergs).filter(Objects::nonNull).count();
                                for (int i=0;i<count_summerbergs;i++){
                                    System.out.print(i+1 +" :");summerbergs[i].print_summerberg();
                                }
                                System.out.println("\n");

                                long count_lions = Arrays.stream(lions).filter(Objects::nonNull).count();
                                for (int i=0;i<count_lions;i++){
                                    System.out.print(i+1 +" :");lions[i].print_lion();
                                }
                                System.out.println("\n");
                                System.out.println("Do you want to buy summerbergs? yes : 1 \nDo you want to buy Lion?        yes : 2");
                                choice1 = scanner.nextInt();
                                if (choice1==1){

                                    itemIndex=buy(scanner)-1;
                                    getQuantity(scanner);
                                    itemName=summerbergs[itemIndex].getName();
                                    itemPrice=summerbergs[itemIndex].getPrice();
                                    add_bill_item(itemName,itemPrice,index,quantity);
                                    index++;
                                }
                                if (choice1==2){

                                    itemIndex=buy(scanner)-1;
                                    getQuantity(scanner);
                                    itemName=lions[itemIndex].getName();
                                    itemPrice=lions[itemIndex].getPrice();
                                    add_bill_item(itemName,itemPrice,index,quantity);
                                    index++;
                                }

                                break;

                            default:
                                System.out.println("    invalid input");
                                break;

                        }
                break;
                case 4:
                    System.out.println("Enter your payment type  :  cash-0  /  card-1");
                    int choice3 = scanner.nextInt();
                    double total;
                    switch(choice3){
                        case 0:
                            total = Cash.calculatePayment(bill_items);
                            printBillItems();
                            System.out.printf("---------------------------------------Total is       : %.2f\n" , total);
                            break;

                        case 1:
                            total = Card.calculatePayment(bill_items);
                            printBillItems();
                            System.out.printf("---------------------------------------Total is       : %.2f\n" , total);
                            break;
                    }

                break;
                case 0:
                    System.out.println("EXIT");
                    return;

            }

        }

    }

    public static void add_bill_item(String name ,double price,int index,int quantity){
        bill_items[index]= new Billing_items(name,price,quantity);

    }

    public static int buy(Scanner scanner){
                System.out.println(" What is you want to buy ? ");
                choice = scanner.nextInt();
                return choice;

    }

    public static void printBillItems(){
        long count_bill_items = Arrays.stream(bill_items).filter(Objects::nonNull).count();
        System.out.println(count_bill_items);
        for(int i=0; i<count_bill_items; i++){
            System.out.print("------------------------" +  ( i+1) +" :");bill_items[i].print_bill_items();
        }


    }

    public static void getQuantity(Scanner scanner){
        System.out.println(" Enter your quantity ? ");
        quantity = scanner.nextInt();

    }

}
