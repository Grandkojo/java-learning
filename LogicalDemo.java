public class LogicalDemo {

    // public static String reverseSentence(String input){
    //         //Programming is great -> great is Programming
    //         String[] words = input.split(" ");
    //         StringBuilder builder = new StringBuilder();
    //         for (int i = words.length - 1; i >= 0; i-- ){
    //             builder.append(words[i]).append(" ");
    //         }

    //         return builder.toString().trim();
    //     }
    public static void main(String[] args) {
        // System.out.println(reverseSentence("Programming is great"));
        boolean a = true;
        boolean b = false;

        System.out.println("a && b = " + (a && b)); // Logical AND
        System.out.println("a || b = " + (a || b)); // Logical OR
        System.out.println("!a = " + (!a));         // Logical NOT

        // Short-circuit evaluation
        int x = 5;
        int y = 10;
        System.out.println("x < 0 && y++ > 5 = " + (x < 0 && y++ > 5));
        System.out.println("y after evaluation: " + y);
        
    }
}
