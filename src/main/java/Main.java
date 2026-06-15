import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Set<String> listOfCommand = Set.of("echo", "type", "exit");
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("$ ");
            String input = sc.nextLine();

            String[] parts = input.split(" ", 2);
            String command = parts[0];
            String commandArgument = parts.length > 1 ? parts[1] : "";
            switch (command) {
                case "echo": {
                    System.out.println(commandArgument);
                    break;
                }
                case "type": {
                    if (commandArgument.isEmpty()) {
                        System.out.println("type: missing argument");
                        break;
                    }
                    if (listOfCommand.contains(commandArgument)) {
                        System.out.println(commandArgument + " is a shell builtin");
                    } else
                        System.out.println(commandArgument + ": not found");
                    break;
                }
                case "exit":
                    System.exit(0);
                    break;
                default:
                    System.out.println(command + ": command not found");
            }

        }
    }
}
