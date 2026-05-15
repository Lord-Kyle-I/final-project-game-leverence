package leverencek;

import java.io.InputStream;
import java.util.Scanner;

public class IOFacade {
    private static Scanner input = new Scanner(System.in);

    public static char getLetter(String message) {
        System.out.println(message);
        return input.next().charAt(0);
    }

    public static String getString(String message) {
        System.out.println(message);
        return input.next();
    }

    public static void setInput(InputStream inputStream) {
        input = new Scanner(inputStream);
    }
}
