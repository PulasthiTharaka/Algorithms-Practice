package stack;

public class StackDemo {

    public static void main(String[] args) {

        CharStack stack = new CharStack(10);
        for (char letter : "stack".toCharArray()) {
            stack.push(letter);
        }

        System.out.print("Reversed: ");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
        }
        System.out.println();

        String[] expressions = {"3+((6*2)-3)", "3+((6*2-3))", "3+6*2-3", "3+(6*2", "3+6)*2"};
        for (String expression : expressions) {
            System.out.print(expression + " -> ");
            BracketChecker.checkParentheses(expression);
        }
    }
}
