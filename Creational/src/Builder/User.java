package Builder;

// Used to construct complex objects step by step
// Use When: Objects have many optional parameters
// Also When you have to avoid long constructor parameter lists
public class User {
     private String name;
     private int age;
     private String email;

     public static class Builder {
          private String name;
          private int age;
          private String email;

          public Builder name(String name) {
               this.name = name;
               return this;
          }

          public Builder age(int age) {
               this.age = age;
               return this;
          }

          public Builder email(String email) {
               this.email = email;
               return this;
          }

          public User build() {
               User user = new User();
               user.name = this.name;
               user.age = this.age;
               user.email = this.email;
               return user;
          }
     }
}
