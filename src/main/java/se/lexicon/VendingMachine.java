package se.lexicon;
import java.util.Arrays;
import java.util.ArrayList;
public class VendingMachine
{
    ArrayList<Products> products = new ArrayList<>();
    public VendingMachine()
    {
        this.restock();
    }

    private void restock() {
        this.products.add(new Beverage("Coca Cola", 50,10,500));
        this.products.add(new Fruit("Apple",50,5,"SWEDEN"));
        this.products.add(new Snack("Popcorn",10,100,25));
    }

    public void listProducts()
    {
        IO.println("Welcome to Lexicon Vending Machine");
        IO.println("------------------------------------");
        for(Products product : this.products)
        {
            product.describe();
        }
        IO.println("------------------------------------");
    }
}
