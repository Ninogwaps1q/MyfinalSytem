
package Authentication;

import Main.Main;
import config.config;

public class Authentication {
    
    public static int loggedInUserId;
    public static String loggedInFullName;
    public static String loggedInRole;
    
    public void login(){
        System.out.println("\nLOGIN");
        
        config con = new config();
        con.addLogin();
    }
    
    public void register(){
        
        System.out.println("\nREGISTER ACCOUNT!");
        System.out.print("Enter Full Name: ");
        String fName = Main.inp.nextLine();
        
        System.out.print("Create Username: ");
        String uName = Main.inp.nextLine();
        
        System.out.print("Create Password: ");
        String pass = Main.inp.nextLine();
        
        System.out.print("Enter Email: ");
        String email = Main.inp.nextLine();
        
        System.out.print("Enter Contact: ");
        String contact = Main.inp.nextLine();
        
        System.out.print("Choose Role (1. Admin, 2. Cashier): ");
        int chooseRole = Main.inp.nextInt();
        
        String role = (chooseRole == 1) ? "Admin": "Cashier";
        System.out.println("Added Successfully role " +role+"!");
        
        config con = new config();
        String sql = "INSERT INTO tbl_user(u_fname, u_name, u_password, u_email, u_contact, u_role) VALUES (?, ?, ?, ?, ?, ?)";
        con.addRecord(sql, fName, uName, pass, email, contact, role);
    }
}