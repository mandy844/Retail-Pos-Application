package ke.ac.jkuat.pos.config;
import java.sql.*;
public final class DatabaseConnection {
 private static final String URL=System.getenv().getOrDefault("POS_DB_URL","jdbc:postgresql://localhost:5432/retail_pos");
 private static final String USER=System.getenv().getOrDefault("POS_DB_USER","postgres");
 private static final String PASSWORD=System.getenv().getOrDefault("POS_DB_PASSWORD","postgres");
 private DatabaseConnection(){}
 public static Connection getConnection() throws SQLException { return DriverManager.getConnection(URL,USER,PASSWORD); }
}