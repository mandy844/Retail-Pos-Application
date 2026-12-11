package ke.ac.jkuat.pos.model;
import java.math.BigDecimal;
public class Product {
 private int productId,quantity; private String productName,description; private Integer categoryId; private BigDecimal price;
 public Product(){} public Product(int id,String name,String description,Integer categoryId,BigDecimal price,int quantity){this.productId=id;this.productName=name;this.description=description;this.categoryId=categoryId;this.price=price;this.quantity=quantity;}
 public int getProductId(){return productId;} public void setProductId(int v){productId=v;}
 public String getProductName(){return productName;} public void setProductName(String v){productName=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public Integer getCategoryId(){return categoryId;} public void setCategoryId(Integer v){categoryId=v;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
 public int getQuantity(){return quantity;} public void setQuantity(int v){quantity=v;}
}