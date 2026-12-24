class Solution {
    public int evalRPN(String[] tokens) {
        Stack<String> stack = new Stack<>();
        for (String s : tokens) {
            if (canParseStringToInt(s)) {
                stack.push(s);
            } else {
                int b = Integer.parseInt(stack.pop());
                int a = Integer.parseInt(stack.pop());
                int res = performArithmetic(a, b, s);
                stack.push(Integer.toString(res));
            }
        }

        return Integer.parseInt(stack.peek());
    }

    private boolean canParseStringToInt(String s) {
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private int performArithmetic(int a, int b, String operation) {
        switch (operation) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                return a / b;
            default:
                return Integer.MIN_VALUE;
        }
    }
}
