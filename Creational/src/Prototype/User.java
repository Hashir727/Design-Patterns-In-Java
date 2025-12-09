package Prototype;

//Create objects by cloning existing ones.
//Use When:
//Object creation is expensive
//Want copies of similar objects

public class User implements Prototype {
    private String name;
    private String email;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @Override
    public User clone() {
        try {
            return (User) super.clone();
        } catch (CloneNotSupportedException e) {
            throw  new RuntimeException("Clone not supported");
        }
    }

    public class Main {
        public static void main(String[] args) {
            User u1 = new User("Hashir", "h@test.com");
            User u2 = u1.clone();  // new object created via copying

            System.out.println(u1 == u2); // false -> different object
        }
    }
}
