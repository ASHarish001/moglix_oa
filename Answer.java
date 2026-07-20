import java.util.*;

public class Answer {

    public static int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();

        // Sentinel index to handle the first valid substring
        stack.push(-1);

        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                // Store index of '('
                stack.push(i);
            } else {
                // Match one '(' if possible
                stack.pop();

                if (stack.isEmpty()) {
                    // Current ')' is unmatched
                    // Make it the new base
                    stack.push(i);
                } else {
                    // Valid substring length
                    maxLen = Math.max(maxLen, i - stack.peek());
                }
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input example:
        // )()())
        String s = sc.nextLine();

        System.out.println(longestValidParentheses(s));

        sc.close();
    }
}
