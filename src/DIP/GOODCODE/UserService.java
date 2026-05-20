package DIP.GOODCODE;

class UserService {

    private final Database database;

    public UserService(Database database) {
        this.database = database;
    }

    public void saveUser() {
        database.connect();
        System.out.println("User Saved");
    }
}