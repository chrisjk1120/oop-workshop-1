package se.lexicon;

public class Products {
    private String productName;
    int inStock=0;
    private double price;
    private int productId;

    ProductType type=ProductType.INVALIDTYPE;

    public String getProductName()
    {
        return this.productName;
    }

    public void setProductName(String productName){
        this.productName=productName;
    }
    public Products(String name,int inStock,double priceSek){
        this.setProductName(name);
        this.price=priceSek;
        this.inStock=inStock;

    }
    public int getId() { return this.productId; }
    public void setId(int id) { this.productId = id;}
    public void setPrice(double price)
    {
        this.price=price;
    }
    public double getPrice()
    {
        return this.price;
    }



    public void describe()
    {

    }




}
