import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        while (true) {
            System.out.print("$ ");
            Scanner sc = new Scanner(System.in);
            String input = sc.nextLine();
            if(input.equals("exit"))break;

            if(input.indexOf("echo") == 0){
                System.out.println(input.substring(input.indexOf(" ")+1,input.length()));
                continue;
            }

            System.out.println(input + ": command not found");
        }
    }
}
