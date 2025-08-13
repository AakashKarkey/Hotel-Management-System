package HotelManagementSystem;


import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Connect{
    java.sql.Connection connection;
    Statement statement;
    public Connect() throws SQLException {
        try {
            connection = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3308/hotel_MS", "root","aakash");

            statement = (Statement) connection.createStatement();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
