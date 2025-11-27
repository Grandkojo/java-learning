public class StringManipulation {
    public static void main(String[] args) {
        String name = "Ernest is a software engineer, I am %d years old";
        System.out.println(name.length());
        System.out.println(name.toLowerCase());
        System.out.println(name.toUpperCase());
        System.out.println(name.indexOf("software"));
        int age = 21;
        System.out.printf(name, age);
    }
}  
