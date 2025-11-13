import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double Celsius = scanner.nextDouble();
        
        double Fahrenheit = (Celsius * 9/5) + 32;
        double Kelvin = Celsius + 273.15;

        System.out.println("Temperatura em Celsius: " + Celsius + " °C");
        System.out.println("Temperatura em Fahrenheit: " + Fahrenheit +" °F");
        System.out.println("Temperatura em Kelvin: " + Kelvin + " K");
    }
}