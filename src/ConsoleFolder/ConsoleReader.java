package ConsoleFolder;
import java.util.InputMismatchException;
import java.util.Scanner;
public class ConsoleReader {

    static Scanner scanner = new Scanner(System.in);


    public static int readInt(String message) {

        int number = 0;
        boolean valid = false;
        while (!valid) {
            System.out.print(message);

            try {

                number = scanner.nextInt();
                valid = true;

            }

            catch (InputMismatchException e) {

                System.out.println("U need to introduce a valid number:");

            }

            finally {

                scanner.nextLine();

            }

        }

        return number;
    }

    public static byte readByte(String message) {

        byte bitee = 0;
        boolean valid = false;
        while (!valid) {
            System.out.print(message);

            try {

                bitee = scanner.nextByte();
                valid = true;

            }

            catch (InputMismatchException e) {

                System.out.println("U need to introduce a valid byte:");

            }

            finally {

                scanner.nextLine();

            }

        }

        return bitee;
    }

    public static float readFloat(String message) {

        float floatValor = 0;
        boolean valid = false;
        while (!valid) {
            System.out.print(message);

            try {

                floatValor = scanner.nextFloat();
                valid = true;

            }

            catch (InputMismatchException e) {

                System.out.println("U need to introduce a valid float valor:");

            }

            finally {

                scanner.nextLine();

            }

        }

        return floatValor;
    }

    public static double readDouble(String message) {

        double doubleValor = 0;
        boolean valid = false;
        while (!valid) {
            System.out.print(message);

            try {

                doubleValor = scanner.nextDouble();
                valid = true;

            }

            catch (InputMismatchException e) {

                System.out.println("U need to introduce a valid double valor:");

            }

            finally {

                scanner.nextLine();

            }

        }

        return doubleValor;
    }

    public static char readChar(String message) {

        char letter = ' ';
        boolean valid = false;
        while (!valid) {
            System.out.print(message);

            try {

                String text = scanner.nextLine();

                if (text.length() != 1) {
                    throw new InvalidInputException("U need to introduce only one character:");
                }

                letter = text.charAt(0);
                valid = true;

            }

            catch (InvalidInputException e) {

                System.out.println(e.getMessage());

            }

        }

        return letter;
    }

    public static String readString(String message) {

        String text = "";
        boolean valid = false;
        while (!valid) {
            System.out.print(message);

            try {

                text = scanner.nextLine();

                if (text.isEmpty()) {
                    throw new InvalidInputException("The text can't be empty:");
                }

                valid = true;

            }

            catch (InvalidInputException e) {

                System.out.println(e.getMessage());

            }

        }

        return text;
    }

    public static boolean readYesNo(String message) {

        boolean answer = false;
        boolean valid = false;
        while (!valid) {
            System.out.print(message);

            try {

                String text = scanner.nextLine();

                if (text.equals("s")) {
                    answer = true;
                    valid = true;
                }
                else if (text.equals("n")) {
                    answer = false;
                    valid = true;
                }
                else {
                    throw new InvalidInputException("U need to introduce s or n:");
                }

            }

            catch (InvalidInputException e) {

                System.out.println(e.getMessage());

            }

        }

        return answer;
    }



}