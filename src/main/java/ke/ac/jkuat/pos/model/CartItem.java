package ke.ac.jkuat.pos.model;
import java.math.BigDecimal;
public class CartItem {
 private final Product product; private int quantity;
 public CartItem(Product p,int q){product=p;quantity=q;}
 public Product getProduct(){return product;} public int getQuantity(){return quantity;} public void setQuantity(int q){quantity=q;}
 public BigDecimal getSubtotal(){return product.getPrice().multiply(BigDecimal.valueOf(quantity));}
}