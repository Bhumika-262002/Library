public class User {
    String name;
    int userId;

    public User(String name, int userId) {
        this.name = name;
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "User [Name=" + name + ", ID=" + userId + "]";
    }
}