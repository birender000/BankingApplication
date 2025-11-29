package bankingApp;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.*;


public class BankManagement {

    /* 1. Account creation
    2. Log in
    3. View Balance
    4. Transfer money to another customer.
     */

    private static final int NULL = 0;
    static Connection con = BankConnection.getConnection();
    static String sql;


    public static boolean createAccount(String name, int passCode){
        if(name.isEmpty() || passCode == NULL){
            System.out.println("All fields are required!");
            return false;
        }

        try{
            sql = "INSERT INTO customer(cname, balance, pass_code) VALUES(?,1000,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2,passCode);

            int rows = ps.executeUpdate();
            if (rows == 1){
                System.out.println("Account created successfully !! You can login.");
                return true;
            }
        }
        catch (SQLException e){
            System.out.println("Please try again with correct username or passcode. if not exist already." + e.getMessage());
        }
        return false;
    }

    public static boolean login(String name, int passCode){

        // validation of name and password
        // success msg for login
        // options after login  1. view balance, 2. transfer money, 3. logout.
        // enter choice
        // get the user account details for further.
        // if choose 1 : create a sql to select the account no. for that username.
        // view balance for that account no.
        // else if choose 2 : get receiver and sender account no and enter amt to transfer. return if transfer successful
        // else if choose 3 : break;

        int choice;
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        if(name.isEmpty() || passCode == NULL){
            System.out.println("All fields are required!");
            return false;
        }



        try{

            sql = "Select * from customer where cname = ? and pass_code = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, passCode);

            ResultSet rs = ps.executeQuery();



            if(rs.next()) {
                int userAccNo = rs.getInt("ac_no");
                System.out.println("Welcome " + name + ".");

                while (true) {

                    System.out.println("1. View Balance");
                    System.out.println("2. Transfer Money");
                    System.out.println("3. Logout");

                    System.out.print("Enter your choice : ");
                    choice = Integer.parseInt(reader.readLine());

                    if(choice == 1){
                        viewBalance(userAccNo);
                    }
                    else if (choice == 2){
                        System.out.print("Enter the receiver account : ");
                        int recvAcc = Integer.parseInt(reader.readLine());
                        System.out.print("Enter the amount :");
                        int amt = Integer.parseInt(reader.readLine());

                        if(transferAmnt(userAccNo, recvAcc, amt)){
                            System.out.println("Transaction successful");
                        }else{
                            System.out.println("Transaction Failed. ");
                        }
                    }else if(choice == 3){
                        System.out.println("Logged out successfully");
                        break;
                    }else{
                        System.out.println("Invalid choice");;
                    }
                }
                return true;
            } else{
                System.out.println("Invalid username and password.");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    public static void viewBalance(int accountNo){
        try{
            sql = "select * from customer where ac_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, accountNo);

            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                System.out.println(rs.getInt("balance"));
            }

        }catch (SQLException s){
            System.out.println(s.getMessage());
        }
    }

    public static boolean transferAmnt(int senderAcc, int receiverAcc, int amt){

        try{
            con.setAutoCommit(false);
            sql = "select * from customer where ac_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, senderAcc);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                if (amt <= rs.getInt("balance")){
                    String updateReceiver, updateSender;
                    updateSender = "update customer set balance = balance - ? where ac_no = ?";
                    updateReceiver = "update customer set balance = balance + ? where ac_no = ?";

                    PreparedStatement psSa, psRa;
                    psSa = con.prepareStatement(updateSender);
                    psRa = con.prepareStatement(updateReceiver);

                    psSa.setInt(1, amt);
                    psSa.setInt(2, senderAcc);
                    psRa.setInt(1, amt);
                    psRa.setInt(2, receiverAcc);

                    psSa.executeUpdate();
                    psRa.executeUpdate();
                }else{
                    System.out.println("Amount is higher than your balance. Please put less amount");
                    return false;
                }
            }
            con.commit();
            return true;

        }catch(SQLException s){
            System.out.println(s.getMessage());
        }
        return false;
    }
}
