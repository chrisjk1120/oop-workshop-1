package se.lexicon;

public class Products {
    private String productName;
    private int inStock=0;
    private int price;
    private int productId;

    ProductType type=ProductType.INVALIDTYPE;

    public String getProductName()
    {
        return this.productName;
    }

    public void setProductName(String productName){
        this.productName=productName;
    }
    public Products(String name,int inStock,int priceSek){
        this.setProductName(name);
        this.price=priceSek;
        this.inStock=inStock;

    }
    public int getId() { return this.productId; }
    public void setId(int id) { this.productId = id;}
    public void setPrice(int price)
    {
        this.price=price;
    }
    public int getPrice()
    {
        return this.price;
    }



    public void describe()
    {

    }


    public void setInStock(int inStock) {
        this.inStock = inStock;
    }

    public int getInStock() {
        return inStock;
    }
}
