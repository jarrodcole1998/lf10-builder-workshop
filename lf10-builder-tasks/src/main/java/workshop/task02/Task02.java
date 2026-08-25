package workshop.task02;

/*
    ########################
    #      TASK 02         #
    ########################

    Context:
        In this task you will help fix/build the simple Builder Pattern. Review the output, ease of use, ease of expansion and make
        comparisons to the tasks before. The basic structure is already provided but is missing vital information/implementation on
        one or two places! Get it working.

        Hint: In languages that allow inner classes like java, it is often best to use them for simplicity (and often extended features)

    To-Do:

        - Fix the implementation of the builder (most of the structure is already there for you, just debug)
        - To test it and get the output for Task02 run `./run.sh 2`

        Self Reflection:
            - What did you do to fix it and why?
            - How does the simple builder pattern appear to work?
            - How easy was it to extend the class?
            - What happened to existing calls that did not receive the new class vars? did it break?
            - How easy is it to instantiate the class in comparison to the other tasks?
            - What benefits and cons do you see to this pattern?

*/



public class Task02 {
    public static void main(String[] args){
        System.out.println("Task 2 Executed");

        User user = new User.UserBuilder()
                .userID(1245)
                .age(19)
                .height(166)
                .build();


        user.printAllValues();

    }
}
