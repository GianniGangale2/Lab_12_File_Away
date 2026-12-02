import java.util.Scanner;

public class SafeInput
{
    /**
     * Gets a String of at least one character.
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";
        do
        {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        }
        while (retString.length() == 0);

        return retString;
    }

    /**
     * Gets an int within the inclusive range low to high.
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retVal = 0;
        boolean done = false;
        String trash = "";

        do
        {
            System.out.print("\n" + prompt + " [" + low + "-" + high + "]: ");
            if (pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                pipe.nextLine(); // clear the newline
                if (retVal >= low && retVal <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("Number is out of range [" + low + "-" + high + "]: " + retVal);
                }
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter an integer, not: " + trash);
            }
        }
        while (!done);

        return retVal;
    }

    /**
     * Gets a yes/no answer. Returns true for Y, false for N.
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String response = "";
        boolean gotAnswer = false;
        boolean retVal = false;

        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine().trim();
            if (response.equalsIgnoreCase("Y"))
            {
                retVal = true;
                gotAnswer = true;
            }
            else if (response.equalsIgnoreCase("N"))
            {
                retVal = false;
                gotAnswer = true;
            }
            else
            {
                System.out.println("Please enter Y or N, not: " + response);
            }
        }
        while (!gotAnswer);

        return retVal;
    }
}