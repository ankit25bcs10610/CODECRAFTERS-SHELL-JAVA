import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        System.out.print("$ ");
        System.out.flush();

        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextLine()) {
            String command = scanner.nextLine();
            System.out.println(command + ": command not found");
        }
    }
}
