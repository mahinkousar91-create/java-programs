import java.util.*;
public class ConvertingParantezedInfixTOPostfix {



        public static String convert(String infix) {

            Stack<Character> stack = new Stack<>();

            String postfix = "";

            for (int i = 0; i < infix.length(); i++) {

                char ch = infix.charAt(i);

                // Operand
                if (Character.isLetterOrDigit(ch)) {

                    postfix += ch;
                }

                // Opening bracket
                else if (ch == '(') {

                    stack.push(ch);
                }

                // Closing bracket
                else if (ch == ')') {

                    while (!stack.isEmpty() && stack.peek() != '(') {

                        postfix += stack.pop();
                    }

                    if (!stack.isEmpty()) {
                        stack.pop();
                    }
                }

                // Operator
                else {

                    while (!stack.isEmpty()
                            && stack.peek() != '('
                            && precedence(stack.peek()) >= precedence(ch)) {

                        postfix += stack.pop();
                    }

                    stack.push(ch);
                }
            }

            // Empty remaining stack
            while (!stack.isEmpty()) {

                postfix += stack.pop();
            }

            return postfix;
        }

        public static int precedence(char ch) {

            switch (ch) {

                case '^':
                    return 3;

                case '*':
                case '/':
                case '%':
                    return 2;

                case '+':
                case '-':
                    return 1;

                default:
                    return 0;
            }
        }

        public static void main(String[] args) {

            String infix = "(A+B)*C";

            System.out.println("Infix: " + infix);

            System.out.println("Postfix: " + convert(infix));
        }
    }

