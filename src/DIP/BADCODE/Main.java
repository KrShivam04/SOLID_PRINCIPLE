package DIP.BADCODE;

class MySQLDatabase {

    public void connect() {
        System.out.println("Connected to MySQL Database");
    }
}

class UserService {

    private MySQLDatabase database;

    public UserService() {

        // Tight coupling
        database = new MySQLDatabase();
    }

    public void saveUser() {

        database.connect();

        System.out.println("User saved to database");
    }
}

public class Main {

    public static void main(String[] args) {

        UserService userService = new UserService();

        userService.saveUser();
    }
}