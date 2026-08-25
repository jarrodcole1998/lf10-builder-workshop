package workshop.task01;

import java.lang.reflect.Field;

public class OverloadedUser {
    private int userID;
    private int age;
    private int height;
    private String  username;
    private String email;
    private Boolean hasDriversLicense;

    public OverloadedUser(int userID){
        this.userID = userID;
    }

    public OverloadedUser(int userID, int age){
        this.userID = userID;
        this.age = age;
    }

    //... Finish the other overloaded Methods here
    //...

    public void printAllValues() {
        System.out.println("\nOverloaded User Class Output:");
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
