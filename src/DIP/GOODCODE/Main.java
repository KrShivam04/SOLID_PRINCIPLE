package DIP.GOODCODE;

public class Main {

    public static void main(String[] args) {
        UserService us = new UserService(new MySQLDatabaseConnector());
        us.saveUser();
    }

}
