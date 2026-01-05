package Java.Applications;
import java.util.Stack;

public class postfixEvaluator {
    public static int evaluate(String expression){
        Stack<Integer> stack = new Stack<>();

        for(char c : expression.toCharArray()){
            if(Character.isDigit(c)){
                stack.push(c - '0');
            } else{
                int b = stack.pop();
                int a = stack.pop();
                switch(c){
                    case '+':
                        stack.push(a + b);
                        break;
                    case '-':
                        stack.push(a - b);
                        break;
                    case '*':
                        stack.push(a * b);
                        break;
                    case '/':
                        stack.push(a / b);
                        break;
                }
            }
        }

        return stack.pop();
    }

    public static void main(String[] args) {
        String expression = "23*54+9-4"; // Example postfix expression
        System.out.println("Result: " + evaluate(expression));
        int Sum = 23*54+9-4;
        System.out.println("Sum: " + Sum);
}
}
