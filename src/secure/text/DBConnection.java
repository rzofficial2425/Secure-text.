package secure.text;
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;
public class DBConnection
{
   public static Connection getConnection()
   {
      try
      {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/secure_text_db";
        String user = "root";
        String password = "r@j127777";
        return DriverManager.getConnection(url, user, password);
      }
   catch (Exception e)
   {
      JOptionPane.showMessageDialog(null, "Database Error: " + e.getMessage());
      return null;
   }
  }       
}