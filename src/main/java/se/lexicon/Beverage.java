package se.lexicon;

public class Beverage  extends Products {
    private int volumeMl=0;
    public Beverage(String name,int inStock,int priceSek, int volume)
    {
        super(name,inStock,priceSek);
        super.type=ProductType.Beverages;
        this.volumeMl=volume;
    }
    public void describe()
    {
        IO.println( super.getProductName() +"BEVERAGE " + this.volumeMl + "ml" + "\t" + super.getPrice()+"SEK - InStock:" + super.getInStock());
    }
}
