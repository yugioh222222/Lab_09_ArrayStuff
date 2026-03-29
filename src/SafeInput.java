import java.util.Scanner;

public class SafeInput
{


    Scanner in = new Scanner(System.in);
    Scanner pipe = new Scanner(System.in);
    {

        String regEx = "[a-zA-Z0-(]+";
        String name = getRegExString(in,"Enter your name", regEx);
        System.out.println("Your name is: " + name);

        String SSN_regEx = "^[0-9]{3}-[0-9]{2}-[0-9]{4}-$";
        String SSN = getRegExString(in,"Enter your SSN", regEx);
        System.out.println("Your SSN is: " + SSN);


        int favNum = getInt(in, "What is your favorite number?");
        System.out.println("Your favorite number is: " + favNum);

    }
    /**
     *A method to make sure the input is more than 0 chachers
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = ""; // Set this to zero length. Loop runs until it isn't
        do
        {
            System.out.print("\n" +prompt + ": "); // show prompt add space
            retString = pipe.nextLine();
        }while(retString.length() == 0);

        return retString;

    }
    /**
     *A method to make sure the input is a double
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return an int value from user
     */
    public static double getDouble(Scanner pipe, String prompt)
    {
        boolean done = false;
        double val = 0;
        do {
            System.out.print(prompt+": ");
            if(pipe.hasNextDouble())
            {
                val = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            }
            else {
                String trash = pipe.nextLine();
                System.out.print("Not a valid option. " + trash + ". ");
            }

        }while(!done);
        return val;

    }




    /**
     * Gets yes or no from user
     * @param pipe
     * @param prompt
     * @return
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        boolean done = false;
        String val = "";
        boolean retVal = false;
        do{
            System.out.print(prompt + "[Y/N]: ");
            val = pipe.nextLine();
            if(val.equalsIgnoreCase("Y")||val.equalsIgnoreCase("N"))
                done = true;
            else
                System.out.println("Enter Y or N");
        }while (!done);
        return val.equalsIgnoreCase("y");
    }

    /**A method to make sure the input fits the RegEx
     *
     * @param pipe
     * @param prompt
     * @param regEx
     * @return
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        boolean done = false;
        String val = "";
        boolean retVal = false;
        do{
            System.out.print(prompt + ": ");
            val = pipe.nextLine();
            if(val.matches(regEx))
                done = true;
            else
                System.out.println("Enter a value that matches the pattern: " + regEx + " Not: " + val);
        }while (!done);
        return val;

    }

    /**A method to make sure the input is a Int
     *
     * @param pipe
     * @param prompt
     * @return
     */
    public static int getInt(Scanner pipe, String prompt)
    {
        boolean done = false;
        int val = 0;
        do {
            System.out.print(prompt+": ");
            if(pipe.hasNextInt())
            {
                val = pipe.nextInt();
                pipe.nextLine();
                done = true;
            }
            else {
                String trash = pipe.nextLine();
                System.out.print("Not a valid option. " + trash + ". ");
            }

        }while(!done);
        return val;

    }

    /**A method to make sure the input a double with in a range
     *
     * @param pipe
     * @param prompt
     * @return
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        boolean done = false;
        double val = 0;


        do {
            System.out.print(prompt+": ");
            if(pipe.hasNextDouble())
            {
                val = pipe.nextDouble();
                pipe.nextLine();

                if (val >= low && val <= high)
                    done = true;
                else
                    System.out.println("Double must be between "+ low + " and " + high);
            }
            else {
                String trash = pipe.nextLine();
                System.out.print("Not a valid option. " + trash + ". ");
            }

        }while(!done);
        return val;

    }

    /**A method to make sure the input a int with in a range
     *
     * @param pipe
     * @param prompt
     * @return
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        boolean done = false;
        int val = 0;


        do {
            System.out.print(prompt+": ");
            if(pipe.hasNextInt())
            {
                val = pipe.nextInt();
                pipe.nextLine();

                if (val>=low && val<=high)
                    done = true;
                else
                    System.out.println("Int must be between "+ low + " and " + high);
            }
            else {
                String trash = pipe.nextLine();
                System.out.print("Not a valid option. " + trash + ". ");
            }

        }while(!done);
        return val;

    }
    public static double CtoFConverter(Scanner pipe, String prompt)
    {
        double celcius = 0;
        double farenheit = 0;
        boolean done = false;
        String trash;
        int val = 0;
        int sum = 0;
        do {
            System.out.print(prompt + ": ");

            if (pipe.hasNextDouble()) {
                System.out.printf("     Celsius       Farenheit\n");


                celcius = pipe.nextDouble();
                pipe.nextLine();
                done = true;

            } else {
                trash = pipe.nextLine();
                System.out.println("Invalid input: " + trash + " please try again");
            }
        } while (!done);
        done = false;


        do {
            farenheit = (celcius * 9 / 5) + 32;
            System.out.printf("     %.2f          %.2f\n",celcius,farenheit);
            celcius++;
            sum++;
            if (sum == 100)
                done = true;


        }while (!done);
        return val;

    }
}





