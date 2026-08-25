package workshop.task02;

import java.lang.reflect.Field;

public class User {
    private int userID;
    private int age;
    private int height;
    private String  username;
    private String email;
    private Boolean hasDriversLicense;

    private User(UserBuilder builder) {
        this.userID = builder.userID;
        this.age = builder.age;
    }

    //Inner Class Builder
    public static class UserBuilder{
        private int userID;
        private int age;
        //...

        public UserBuilder(){
            //No-args constructor allows starting with no args, consider how this can be used to make mandatory and optional fields
        }

        public UserBuilder userID(int userID){
            this.userID = userID;
            return this;
        }

        public UserBuilder age(int age){
            this.age = age;
            return this;
        }

        //Finish adding the methods

        //Add Build method


    }


    public void printAllValues() {
        System.out.println("\n--- User Details ---");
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
