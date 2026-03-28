import java.time.LocalDateTime;
import java.util.Scanner;

public class Login {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String login = "ali";
        String password = "1234";
        int count = 0;
        LocalDateTime blocktime = null;

        while (true) {
            if (blocktime != null && LocalDateTime.now().isBefore(blocktime)) {
                System.out.println("You are blocked");
                continue;
            }

            System.out.print("Login: ");
            String login1 = sc.nextLine();

            System.out.print("Password: ");
            String pas = sc.nextLine();
            if (login1.equals(login) && pas.equals(password)) {
                System.out.println("Welcome!");
                break;
            } else {
                count++;
                System.out.println("Wrong" + count );
            }
            if (count == 3) {
                System.out.println("You are blocked an Hour");
                blocktime = LocalDateTime.now().plusHours(1);
                count = 0;
            }
        }
    }
}