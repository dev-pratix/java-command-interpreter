import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        while (true) {
            System.out.print("$ ");
            Scanner sc = new Scanner(System.in);
            String input = sc.nextLine();
            if (input.equals("exit")) break;

            if (input.startsWith("echo")) {
                System.out.println(input.substring(5));
                continue;
            }

            if (input.startsWith("type")) {
                boolean isCommand = false;
                String cmd = input.substring(5);
                switch (cmd) {
                    case "echo" : isCommand =true;break;
                    case "type": isCommand =true;break;
                    case "exit" : isCommand=true;break;
                }
                if (isCommand) {
                System.out.println(input.substring(5) + " is a shell builtin");
                }
                else
                    System.out.println(input.substring(5)+": command not found");
                continue;
            }

            System.out.println(input + ": command not found");
        }
    }
}
