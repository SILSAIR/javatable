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

            {
                String sql= ("DELETE FROM USERS WHERE username='john'");
                int rows =statement.executeUpdate(sql);
            }

        }catch (SQLException e){
            e.printStackTrace();
        }

    }
}
