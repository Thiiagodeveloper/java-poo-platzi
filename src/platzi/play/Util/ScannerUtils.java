package platzi.play.Util;

import java.util.Scanner;

public class ScannerUtils {
    public static Scanner scanner = new Scanner(System.in);

    public static String captureText(String message){
        System.out.println(message + ": ");
        return scanner.nextLine();
    }

    public static int captureInt(String message){
        System.out.println(message + ": ");

        int dato = scanner.nextInt();
        scanner.nextLine();
        return dato;
    }

    public static double captureDouble(String message){
        System.out.println(message + ": ");

        double dato = scanner.nextDouble();
        scanner.nextLine();
        return dato;
    }


}
