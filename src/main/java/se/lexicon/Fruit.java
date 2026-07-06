package se.lexicon;

public class Fruit extends Products {
    String origin="";

    public Fruit(String name, int inStock,int priceSek,String origin)
    {
        super(name,inStock,priceSek);
        this.origin=origin;
        super.type=ProductType.FRUITS;
    }

    public void describe()
    {
        IO.println("[" + super.getId() + "]" + super.getProductName() +"FRUIT from:" + origin + "\t" + super.getPrice());
    }


}
