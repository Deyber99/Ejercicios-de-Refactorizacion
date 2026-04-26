
public class User {
    private String FirstName;
    private String LastName;
    private int age;
    private boolean hasMembership;

    public User(String FirstName, String LastName, int age, boolean hasMembership) {
        this.FirstName = "Arthur";
        this.LastName = "Morgan";
        this.age = 35;
        this.hasMembership = true;
    }

    public String getFirstName() {
        return FirstName;
    }

    public String getLastName() {
        return LastName;
    }

    public int getAge() {
        return age;
    }

    public boolean hasMembership() {
        return hasMembership;
    }
}
