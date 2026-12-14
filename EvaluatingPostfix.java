import java.util.*;
public class EvaluatingPostfix {
    public static int evaluate(String postfix) {

            Stack<Integer> stack = new Stack<>();

            for (char ch : postfix.toCharArray()) {

                if (Character.isDigit(ch)) {

                    stack.push(ch - '0');
                }

                else {

                    int b = stack.pop();
                    int a = stack.pop();

                    switch (ch) {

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

            String postfix = "234*+";

            int result = evaluate(postfix);

            System.out.println("Postfix Expression: " + postfix);

            System.out.println("Result: " + result);
        }
    }


