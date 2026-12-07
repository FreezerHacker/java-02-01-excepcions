package ConsoleFolder;

public class Main {
    public static void main(String[] args) {

        int edat = ConsoleReader.readInt("Introduce your age: ");
        System.out.println("Age: " + edat);

        byte bitee = ConsoleReader.readByte("Introduce a byte: ");
        System.out.println("Byte: " + bitee);

        float floatValor = ConsoleReader.readFloat("Introduce a float: ");
        System.out.println("Float: " + floatValor);

        double doubleValor = ConsoleReader.readDouble("Introduce a double: ");
        System.out.println("Double: " + doubleValor);

        char letter = ConsoleReader.readChar("Introduce a  letter: ");
        System.out.println("Letter: " + letter);

        String name = ConsoleReader.readString("Introduce a name: ");
        System.out.println("Name: " + name);

        boolean answer = ConsoleReader.readYesNo("U want continue? (s/n): ");
        System.out.println("Answer: " + answer);

    }
}