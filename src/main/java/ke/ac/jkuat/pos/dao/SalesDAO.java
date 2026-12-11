package ke.ac.jkuat.pos.dao;
import ke.ac.jkuat.pos.model.CartItem; import java.math.BigDecimal; import java.sql.*; import java.util.*;
public interface SalesDAO {
 long createSale(Connection c,BigDecimal total)throws SQLException;
 void addSaleItem(Connection c,long saleId,CartItem item)throws SQLException;
 void reduceStock(Connection c,int productId,int quantity)throws SQLException;
 void recordPayment(Connection c,long saleId,String method,BigDecimal amount,String reference)throws SQLException;
 List<Object[]> findSales()throws SQLException;
}