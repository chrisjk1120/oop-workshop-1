package se.lexicon;

public class Fruit extends Products {
    private String origin="";

    public Fruit(String name, int inStock,int priceSek,String origin)
    {
        super(name,inStock,priceSek);
        this.origin=origin;
        super.type=ProductType.FRUITS;
    }

    public void describe()
    {
        IO.println( super.getProductName() +"FRUIT from:" + origin + "\t" + super.getPrice() +"- InStock: " + super.getInStock() );
    }


}
