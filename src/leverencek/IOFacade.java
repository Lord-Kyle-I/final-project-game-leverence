package leverencek;

import java.util.Scanner;

public class IOFacade {
    private final static Scanner input = new Scanner(System.in);

    public static char getLetter(String message) {
        System.out.println(message);
        return input.next().charAt(0);
    }

    public static String getString(String message) {
        System.out.println(message);
        return input.next();
    }
}
