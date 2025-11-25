import java.util.Scanner;

public class FahrenheitConverter {

public static double convertToCelcius(double fahrenheitNumber) {
    double celciusEquivalent = (5 * (fahrenheitNumber - 32) / 9);
    return celciusEquivalent;

}

public static double inchesToMeters(double inches) {
    double metersEquivalent = (inches * 0.0254);
    return metersEquivalent;
}

public static int sumDigitsInInteger(int digits) {
    int n = Math.abs(digits);
    int sum = 0;
    while (n > 0) {
        sum += n % 10;
        n /= 10;
    }
    System.out.println("Sum of digits in " + digits + " is " + sum);
    return sum;
}

public static double minutesToYearsandDays(int minutes) {
    // 1 year -> 52 weeks; 1 week -> 7 days; 1 day -> 24 hours; 1 hour -> 60 minutes
    // 24 hours = 60 minutes * 24 = 1440 minutes
    // 7 days = 24 hours * 7 = 1440 * 7 = 10080 minutes
    // 52 weeks = 7 days * 52 = 10080 * 52 = 524160 minutes
    // Therefore 1 minute = 0.000001908 year
    // Hence x minutes = x = 0.000001908
    // 1 year = 365 days
    double yearEquivalent = minutes * 0.000001908;
    int year = (int) yearEquivalent;
    double remainder = yearEquivalent - Math.floor(yearEquivalent);
    int days = (int) Math.round(remainder * 365);
    // System.out.println(Math.round(remainder * 365));
    System.out.println(minutes + " minutes is approximately " + year + " years and " + days + " days");
    return yearEquivalent;
}

public static double betterMinutesToYearsandDays(int minutes){
    double minutesInYear = 60 * 24 * 365;

    long years = (long) (minutes / minutesInYear);
    int days = (int) (minutes / 60 /24) % 365;
    System.out.println(minutes + " minutes is approximately " + years + " years and " + days + " days");


    return years;

}

//  public static void main(String[] args) {
//     try (Scanner input = new Scanner(System.in)) {
//         System.out.print("Input a degree in Fahrenheit: ");
//         double fahrenheit = input.nextDouble();
//         double celcius = convertToCelcius(fahrenheit);
//         System.out.println(fahrenheit + " degree Fahrenheit is equal to " + celcius + " in celcius");
//     }
//  }   

// public static void main(String[] args) {
//     try (Scanner input = new Scanner(System.in)) {
//         System.out.print("Input a number in Inches: ");
//         double inches = input.nextDouble();
//         double meters = inchesToMeters(inches);
//         System.out.println(inches + " inches is equal to " + meters + " in meters");
//     }
// }   

public static void main(String[] args) {
    // sumDigitsInInteger(565);
    // minutesToYearsandDays(3456789);
    betterMinutesToYearsandDays(3456789);

}
}
