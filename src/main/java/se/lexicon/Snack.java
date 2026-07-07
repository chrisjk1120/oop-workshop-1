package se.lexicon;

public class Snack extends Products {
    int weightGrams;
            public Snack(String name,int inStock, int weightGrams,int priceSek)
            {
                super(name,inStock,priceSek);
                super.type=ProductType.Snacks;

            }
    public void describe()
    {
        IO.println(super.getProductName() +"SNACK "+ this.weightGrams + "grams" + "\t" + super.getPrice()+"SEK - InStock:" + super.getInStock());
    }
}
