import java.sql.*;


public class DBC {
    public static void main(String[] args) {
        try{
            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://127.0.0.1:3306/table",
                    "root",
                    "s1ep102035"
            );

            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM USERS");
            while (resultSet.next()){
                System.out.println(resultSet.getString("username"));
                System.out.println(resultSet.getString("password"));
            }

//          String sql = "INSERT INTO USERS (username, password) VALUES ('john', '1234')";
//          int rows = statement.executeUpdate(sql);
//          System.out.println(rows + " row(s) inserted.");


//          String sql = "UPDATE USERS SET password = '5678' WHERE username = 'john'";
//          int rows = statement.executeUpdate(sql);
//          System.out.println(rows + " row(s) updated.");


//          String sql = "DELETE FROM USERS WHERE username = 'john'";
//          int rows = statement.executeUpdate(sql);
//          System.out.println(rows + " row(s) deleted.");





        }catch (SQLException e){
            e.printStackTrace();
        }

    }
}
