import java.io.File;
import java.util.Scanner;
import java.util.Set;

public class Main {

    private static final Set<String> BUILTINS =
            Set.of("echo", "type", "exit", "pwd", "cd");

    private static String currentDirectory = System.getProperty("user.dir");

    private static void handlePwd() {
        System.out.println(currentDirectory);
    }

    private static void changeDirectory(String[] parts) {
        if (parts.length == 1) {
            return;
        }
        String directoryPath = parts[1];

        if (directoryPath.equals("~")) {
            directoryPath = System.getProperty("user.home");
        }

        File pathDirectory;
        if (new File(directoryPath).isAbsolute()) {
            pathDirectory = new File(directoryPath);
        } else {
            pathDirectory = new File(currentDirectory, directoryPath);
        }
        if (pathDirectory.exists() &&
                pathDirectory.isDirectory()) {
            currentDirectory = pathDirectory.getAbsolutePath();
        } else {
            System.out.println("cd: " + parts[1] + ": No such file or directory");
        }
    }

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

    private static void executeExternal(String[] parts) {

        String command = parts[0];

        String path = findExecutable(command);

        if (path == null) {
            System.out.println(command + ": command not found");
            return;
        }

        executeExternalProcess(parts);
    }

    private static void executeExternalProcess(String[] parts) {

        ProcessBuilder processBuilder =
                new ProcessBuilder(parts);

        processBuilder.directory(new File(currentDirectory));

        processBuilder.inheritIO();

        try {

            Process process = processBuilder.start();

            process.waitFor();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    private static void handleEcho(String[] parts) {

        for (int i = 1; i < parts.length; i++) {

            System.out.print(parts[i]);

            if (i != parts.length - 1) {
                System.out.print(" ");
            }
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.print("$ ");

            String input = scanner.nextLine();

            String[] parts = input.split(" ");

            String command = parts[0];

            switch (command) {

                case "echo": {
                    handleEcho(parts);
                    break;
                }
                case "type": {

                    if (parts.length > 1) {
                        handleType(parts[1]);
                    }

                    break;
                }
                case "pwd": {
                    handlePwd();
                    break;
                }

                case "cd": {
                    changeDirectory(parts);
                    break;
                }

                case "exit":
                    return;

                default:
                    executeExternal(parts);
            }
        }
    }
}