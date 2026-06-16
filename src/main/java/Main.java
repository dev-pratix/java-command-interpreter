import java.io.File;
import java.util.Scanner;
import java.util.Set;

public class Main {

    private static final Set<String> BUILTINS =
            Set.of("echo", "type", "exit");

    private static String findExecutable(String command) {
        String pathEnv = System.getenv("PATH");

        if (pathEnv == null) {
            return null;
        }

        String[] directories = pathEnv.split(File.pathSeparator);

        for (String directory : directories) {
            File file = new File(directory, command);

            if (file.exists() && file.canExecute()) {
                return file.getAbsolutePath();
            }
        }

        return null;
    }

    private static void executeExternal(String[] parts){
        String command = parts[0];
        String path = findExecutable(command);
        if(path == null){
            System.out.println(command + ": command not found");
            return;
        }

        executeExternalProcess(parts);
    }

    private static void executeExternalProcess(String[] parts){
        ProcessBuilder processBuilder= new ProcessBuilder(parts);
        processBuilder.inheritIO();
        try{
            Process process = processBuilder.start();
            process.waitFor();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private static void handleType(String command) {
        if (BUILTINS.contains(command)) {
            System.out.println(command + " is a shell builtin");
            return;
        }

        String executablePath = findExecutable(command);

        if (executablePath != null) {
            System.out.println(command + " is " + executablePath);
        } else {
            System.out.println(command + ": not found");
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("$ ");

            String input = scanner.nextLine();

            String[] parts = input.split(" ");

            String command = parts[0];
            String argument = parts.length > 1 ? parts[1] : "";

            switch (command) {

                case "echo":
                    System.out.println(argument);
                    break;

                case "type":
                    handleType(argument);
                    break;

                case "exit":
                    return;

                default:
                    executeExternal(parts);
            }
        }
    }
}