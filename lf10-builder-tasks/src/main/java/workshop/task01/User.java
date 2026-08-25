package workshop.task01;

import java.lang.reflect.Field;

public class User {
    private int userID;
    private int age;
    private int height;
    private String  username;
    private String email;
    private Boolean hasDriversLicense;

    public User(int userID, int age, int height, String username, String email, Boolean hasDriversLicense){
        this.userID = userID;
        this.age = age;
        this.height = height;
        this.username = username;
        this.email = email;
        this.hasDriversLicense = hasDriversLicense;
    }

    public void printAllValues() {
        System.out.println("\nUser Class Output:");
        for (Field field : this.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            try {
                System.out.println(field.getName() + " = " + field.get(this));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }
}
