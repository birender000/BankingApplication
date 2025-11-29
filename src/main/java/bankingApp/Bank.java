package bankingApp;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Bank {
    public static void main(String[] args){

        // reader is created
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int choice;
        String userName;
        int passCode;

        // input choice .
        // create account, login and exit

        // option to ask if true.
        while(true){
            // input validation : empty or wrong datatype.
            try{
                System.out.println("Enter the choice: ");
                System.out.println("1) Create an account");
                System.out.println("2) Login");
                System.out.println("3) Exit");

                choice = Integer.parseInt(reader.readLine());
                switch(choice){
                    case 1 :
                        System.out.print("Enter username: ");
                        userName = reader.readLine();

                        System.out.print("Enter passcode : ");
                        passCode = Integer.parseInt(reader.readLine());

                        if(BankManagement.createAccount(userName, passCode)){
                            System.out.println("You can now login from main menu.");
                        }

                        break;


                    case 2 :
                        System.out.print("Enter username: ");
                        userName = reader.readLine();

                        System.out.print("Enter passcode : ");
                        passCode = Integer.parseInt(reader.readLine());

                        if(!BankManagement.login(userName, passCode)){
                            System.out.println("Failed to login.");
                        }

                        break;

                    case 3:
                        System.out.println("Thank you for banking with us.");
                        System.exit(0);

                        break;

                    default:
                        System.out.println("Invalid choice. Try again");

                }
            }catch (Exception e){
                System.out.println("Invalid input.");
            }

        }
    }

}
