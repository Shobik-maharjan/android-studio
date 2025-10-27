package np.edu.kathford.recyclerviewexample;

public class ProductModel {
    private String productName;
    private String productDescription;
    private double productPrice;
    private int imageUrl;

    public ProductModel(String productName, String productDescription, double productPrice, int imageUrl) {
        this.productName = productName;
        this.productDescription = productDescription;
        this.productPrice = productPrice;
        this.imageUrl = imageUrl;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public int getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(int productUrl) {
        this.imageUrl = productUrl;
    }

    public void setProductName(String productName){
        this.productName = productName;
    }

    public String getProductName(){
        return productName;
    }

    public void setProductDescription(String productDescription){
        this.productDescription = productDescription;
    }

    public String getProductDescription(){
        return productDescription;
    }
}
