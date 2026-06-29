import java.util.Scanner;

public class IRCTCAPP {

    private final Scanner scanner = new Scanner(System.in);

    private final UserService userService = new UserService();

    private final BookingService bookingService = new BookingService();


    public static void main(String[] args) {

        new IRCTCAPP().start();
    }

    public void start() {
        while (true) {
            System.out.println("Welcome to IRCTC app");
            if (!userService.isLoggedIn()) {
                System.out.println(" 1. register");
                System.out.println(" 2. Login");
                System.out.println(" 3. Exit");

                System.out.println("Enter your choice");

                int choice = scanner.nextInt();

                switch (choice) {

                    case 1 -> register();
                    case 2 -> login();
                    case 1 -> Exit();
                    default:
                        System.out.println("invalid choice");


                }
            }

        }
    }
    public  void register(){
        System.out.println("enter user name");
        String username= scanner.next();
        System.out.println("enter  password");
        String passwrod =scanner.next();
        System.out.println("enter full name");
        String fullName= scanner.nextLine();
        System.out.println("enter user contact");
        String contact =scanner.nextLine();

        UserService.registerUser(username,passwrod,fullName,contact);






    }
    public  void login(){
        System.out.print("enter the Username");
        String username=scanner.next();
        System.out.print("enter the password");
        String password=scanner.next();
        boolean UserService = userService.loginUser(username, password);





    }

}

