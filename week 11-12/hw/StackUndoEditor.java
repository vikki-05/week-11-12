import java.util.*;

public class StackUndoEditor {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Command (TYPE <word> / UNDO / SHOW / EXIT): ");
            String cmd = sc.next();

            if (cmd.equalsIgnoreCase("TYPE")) {
                String word = sc.next();
                stack.push(word);
                System.out.println("Typed: " + word);
            }
            else if (cmd.equalsIgnoreCase("UNDO")) {
                if (!stack.isEmpty()) {
                    System.out.println("Undo: " + stack.pop());
                } else {
                    System.out.println("Nothing to undo!");
                }
            }
            else if (cmd.equalsIgnoreCase("SHOW")) {
                System.out.print("Current Text: ");
                for (String w : stack) {
                    System.out.print(w + " ");
                }
                System.out.println();
            }
            else if (cmd.equalsIgnoreCase("EXIT")) {
                break;
            }
        }
        sc.close();
    }
}