package DIP.GOODCODE;

public class MySQLDatabaseConnector implements Database{
    @Override
    public void connect() {
        System.out.println("Connected to MySQL database...");
    }
}
