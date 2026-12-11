package ke.ac.jkuat.pos.service;
import ke.ac.jkuat.pos.config.DatabaseConnection; import ke.ac.jkuat.pos.dao.SalesDAO; import ke.ac.jkuat.pos.dao.impl.SalesDAOImpl; import ke.ac.jkuat.pos.model.CartItem; import java.math.BigDecimal; import java.sql.*; import java.util.*;
public class SalesService {
 private final SalesDAO dao=new SalesDAOImpl();
 public BigDecimal calculateTotal(List<CartItem> items){return items.stream().map(CartItem::getSubtotal).reduce(BigDecimal.ZERO,BigDecimal::add);}
 public long checkout(List<CartItem> items,String method,String reference)throws SQLException{
  if(items==null||items.isEmpty())throw new IllegalArgumentException("Cart is empty.");
  BigDecimal total=calculateTotal(items);
  try(Connection c=DatabaseConnection.getConnection()){c.setAutoCommit(false);try{
   long id=dao.createSale(c,total);
   for(CartItem item:items){if(item.getQuantity()<1)throw new IllegalArgumentException("Quantity must be positive.");dao.reduceStock(c,item.getProduct().getProductId(),item.getQuantity());dao.addSaleItem(c,id,item);}
   dao.recordPayment(c,id,method,total,reference);c.commit();return id;
  }catch(Exception e){c.rollback();if(e instanceof SQLException x)throw x;if(e instanceof RuntimeException x)throw x;throw new SQLException("Checkout failed.",e);}finally{c.setAutoCommit(true);}}
 }
}