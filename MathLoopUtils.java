package sit707_week6;

public class MathLoopUtils {
    
    // Part B (a): Conditional loop with simple instructions
    public static int sumNumbers(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total = total + i;
        }
        return total;
    }
    
    // Part B (b): Conditional loop with conditional statement
    public static int countEvenNumbers(int n) {
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                count = count + 1;
            }
        }
        return count;
    }
}