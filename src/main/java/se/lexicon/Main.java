package se.lexicon;
import java.util.ArrayList;
import java.util.Arrays;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    ArrayList<Products> products = new ArrayList<>();
    static void main() {
        VendingMachine machine = new VendingMachine();
        machine.listProducts(); // This method is an while(true)-loop wich will continue until 99 is entered.
        }
    }

