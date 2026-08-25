package workshop.task03;


/*

    ########################
    #      TASK 03         #
    ########################

    Context:
        In this task we would like you to build a Simple Builder Pattern from scratch. Feel free to jump to Task02 if you
        need reference. You can choose your own topic like PCBuilder, HouseBuilder etc, just do not use the User Topic Again.

        And the end of this we want you to extend the simple builder you have built, providing you have enough time, by
        adding a Director.


        What is the Director?:
        -----------------------
        The Builder Pattern Director is an Orchestration class that controls the exact sequence of builder steps.
        While the builder provides the tools and methods to build the object the Director knows the recipe to build specific,
        commonly used variants of that object.

        You use a director when you find yourself repeatedly writing the same builder chains.
        To do this you need a Director class, with no args constructor. It must contain a method per type of builder chain
        you wish to build, e.g.:

            """
            public User buildDefaultAdminUser(User.Builder builder){
                return builder
                    .userID(11)
                    .age(19)
                    ....
            }
            """

        To then use this Director class you would:

        UserDirector director = new UserDirector()

        User.Builder adminBuilder = new User.Builder()
        User admin = director.buildDefaultAdminUser(adminBuilder)

        admin.printAllValues()





    To-Do:
        - Build your own simple builder pattern for a selected topic (try to add optional and mandatory fields, a hint is in task02)
        - Extend your simple builder pattern to include Director Functionality (hints above)

        Note: Feel free to utilize the .printAllValues method from task01 or task02 to help you verify outputs in this task.

        Good Luck!

        Self Reflection:
            - How easy did you find it to build the simple builder?
            - Did you manage to get a Director working?
            - What problems did the Director solve? How is this helpful?
*/

public class Task03 {
    public static void main(String[] args){
        System.out.println("Task 3 Executed");
    }
}
