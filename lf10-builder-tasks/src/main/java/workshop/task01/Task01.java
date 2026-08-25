package workshop.task01;

/*
    ########################
    #      TASK 01         #
    ########################

    Context:
        In this task you see a simple Object with X parameters and some simple implementation. Your job is to be a
        simple-minded hobby Dev and extend the class to include the parameters below and note down the effect:

            - totalOrderCount
            - highestOrderValue
            - preferredPaymentType

        After which you will use Constructor Overloading to solve SOME of the issues with traditional classes. You will
        extend the prepared and started OverloadedUser to contain all necessary constructors to fulfill all class vars and
        reflect on the pros and cons with a comparison to the traditional class.

    To-Do:

        Part #1 ~ Class Expansion
        -------------------------

        - Run this task using `./run.sh 1` and proof the output
        - Add the new parameters to the "User" Class and Constructor
        - Observe and note down the errors / behavior changes / points of contact needed for necessary changes
        - Fix said Errors
        - Rerun `./run.sh 1` and check if your script runs and the User output displays the new parameters.
        - Make sure to do the self-reflection in the workbook.md ;)
            - What was annoying?
            - What would be difficult as the class grows?
            - How many contact points did you have to touch to get it working with new class vars?


        Part #2 ~ Overloaded Constructors
        ---------------------------------

        - Uncomment the oUser1 call
        - Rerun `./run.sh 1`
        - Evaluate the difference between the outputs of User and oUser classes and compare the passed parameters

        - Extend the OverloadedUser class to have overloaded methods for each class variable
        - Try to instantiate some new objects of this class: oUser2, oUser3 etc with different combination of passed params
        - Note down and evaluate:
            - What was annoying or frustrating when extending the class methods?
            - What drawbacks do you see as the class grows?
            - What happens if you scramble the order of the passed params?
            - What are the positive and negatives compared to the first User class?
*/


public class Task01 {
    public static void main(String[] args){
        System.out.println("Task 1 Executed");

        // #########################
        // # Simple User Section:  #
        // #########################

        User user1 = new User(12345, 19, 160, "user1", "user1@test.com", false);
        User user2 = new User(12345, 19, 160, "user1", "user1@test.com", false);

        user1.printAllValues();

        // ################################################
        // # Constructor/Method overloaded User section:  #
        // ################################################

        OverloadedUser oUser1 = new OverloadedUser(155);
        OverloadedUser oUser2 = new OverloadedUser(155, 18);
        //You can add other combinations here or adapt the ones above.

        // oUser1.printAllValues(); -> ToDo: uncomment this for part 2 output

    }
}