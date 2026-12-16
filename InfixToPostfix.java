
    import java.util.*;

    public class InfixToPostfix {

        String infix;
        String postfix = "";

        public void convert() {

            Stack<Character> stack = new Stack<>();

            for (char ch : infix.toCharArray()) {

                if (Character.isLetterOrDigit(ch)) {

                    postfix += ch;
                }

                else {

                    while (!stack.isEmpty()) {

                        if (precedence(stack.peek()) >= precedence(ch)) { //Stack ke top operator ki priority current operator se greater ya equal hai toh usko pop kar do.

                            postfix += stack.pop();
                        }

                        else {

                            break;
                        }
                    }

                    stack.push(ch);
                }
            }

            while (!stack.isEmpty()) {

                postfix += stack.pop();
            }
        }

        public int precedence(char op) {

            switch (op) {

                case '$':
                    return 3;

                case '/':
                case '*':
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

            InfixToPostfix obj = new InfixToPostfix();

            obj.infix = "A+B*C";

            obj.convert();

            System.out.println("Infix Expression: " + obj.infix);

            System.out.println("Postfix Expression: " + obj.postfix);
        }
    }

