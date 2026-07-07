package se.lexicon;
import java.util.Arrays;
import java.util.ArrayList;
public class VendingMachine
{
    ArrayList<Products> products = new ArrayList<>();
    Payment payment = new Payment();
    public VendingMachine()
    {
        this.restock();
    }

   /* public  deposit(double deposit)
    {
        IO.print("Balance: " + this.balance + "SEK");
        IO.println();
        IO.print("> Insert coin:")
    }*/

    private void restock() {
        this.products.add(new Beverage("Coca Cola", 50,10,500));
        this.products.add(new Fruit("Apple",50,5,"SWEDEN"));
        this.products.add(new Snack("Popcorn",10,100,25));
    }
    public void operate()
    {
        this.listProducts();
    }
    public void listProducts() {
        boolean inLoop = true;
        while (inLoop) {

            IO.println("Welcome to Lexicon Vending Machine");
            IO.println("------------------------------------");
            int counter = 1;
            for (Products product : this.products) {
                IO.print("[" + counter + "] ");
                product.describe();
                counter++;
            }
            IO.println("------------------------------------");
            IO.println("BALANCE:" + payment.getBalance());
            if (payment.getBalance() < 10) {
                IO.println("You are low of funds, please deposit");
                try {
                    payment.handleDeposit();
                } catch (IllegalArgumentException e) {
                    IO.println("Valid values are 1,2,5,10,20,50. Negative values not allowed");
                }
            } else {
                inLoop=this.productSelection();
            }
        }
    }
    private boolean productSelection()
    {
        int selection=0;
        selection=Integer.parseInt(IO.readln("Enter selection (99 to exit)>"));
        if(selection==99)
        {
            return false; // Only return false if we want to quit the application.
        } else {
            if(selection > this.products.size()-1) {
                IO.println("ERROR: Invalid selection");
                return true;
            } else {
                Products selected = this.products.get(selection - 1);
                if(this.payment.getBalance() > selected.getPrice()) {
                    selected.setInStock(selected.getInStock() - 1);
                    this.payment.pay(selected.getPrice());
                } else {
                    IO.println("Sorry, you have insufficient funds, deposit?");
                    payment.handleDeposit();
                }
            }
        }
        return true;
    }
}
