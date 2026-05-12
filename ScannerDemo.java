import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter boolean (true/false):");
        boolean b = sc.nextBoolean();
        System.out.println("You entered: " + b);

        System.out.println("Enter byte:");
        byte by = sc.nextByte();
        System.out.println("You entered: " + by);

        System.out.println("Enter short:");
        short s = sc.nextShort();
        System.out.println("You entered: " + s);

        System.out.println("Enter int:");
        int i = sc.nextInt();
        System.out.println("You entered: " + i);

        System.out.println("Enter long:");
        long l = sc.nextLong();
        System.out.println("You entered: " + l);

        System.out.println("Enter float:");
        float f = sc.nextFloat();
        System.out.println("You entered: " + f);

        System.out.println("Enter double:");
        double d = sc.nextDouble();
        System.out.println("You entered: " + d);

        // Important: consume the leftover newline after nextDouble()
        sc.nextLine();

        System.out.println("Enter a full line of text:");
        String line = sc.nextLine();
        System.out.println("You entered: " + line);

        System.out.println("Enter a single word:");
        String word = sc.next();
        System.out.println("You entered: " + word);

        sc.close();
    }
}