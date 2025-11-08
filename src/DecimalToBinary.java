import java.util.Stack;

public class DecimalToBinary {
    public static void main(String[] args) {
        int decimalNumber = 30;
        Stack<Integer> stack = new Stack<>();
        System.out.println("Start exchange " + decimalNumber + "...");
        while (decimalNumber > 0) {
            int remainder = decimalNumber % 2; 
            stack.push(remainder);            
            
            System.out.println(decimalNumber + " / 2 = " + (decimalNumber / 2) + ", remainder " + remainder + " -> (Push " + remainder + " to Stack)");
            
            decimalNumber = decimalNumber / 2; 
        }

        System.out.println("\nResult from Stack (LIFO):");
        StringBuilder binaryString = new StringBuilder();
        while (!stack.isEmpty()) {
            int bit = stack.pop(); 
            binaryString.append(bit);
        }
        System.out.println("\nResult: " + binaryString.toString());
    }
}