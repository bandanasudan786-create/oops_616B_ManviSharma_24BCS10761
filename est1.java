import java.util.*;
import java.sql.
public class mains{
    private static final String Url = "jdbc:mysql://localhost:3306/est1";
    private static final String User = "root";
    private static final String Pass = "password";

    try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(Url,User,Pass);
        System.out.println("connected to database");

        int id;
        String name;    
        int marks;

        preparedStatement ps = con.prepareStatement("UPDATE students SET name=?, marks=? WHERE id=?");
        ps.setString(1, name);
        ps.setInt(2, marks);
        ps.setInt(3, id);
        resultSet rs = ps.executeQuery();
        while(rs.next()){
            System.out.println("id: " + rs.getInt("id"));
            System.out.println("name: " + rs.getString("name"));
            System.out.println("marks: " + rs.getInt("marks"));
        }

        System.out.println("data updated successfully");
        con.close();
    } catch (ClassNotFoundException | SQLException e) {
        e.printStackTrace();
    }
}