
package adminManage;

import Main.Main;
import config.config;

public class manageUser {
    
    public void manageUser(){
        
        String res;
        do{
            System.out.println("\n==MANAGE USER==");
            System.out.println("1. Add User");
            System.out.println("2. View User");
            System.out.println("3. Update User");
            System.out.println("4. Delete User");
            System.out.println("5. Back to Admin Dashboard\n");

            System.out.print("Choose an option: ");
            int option = Main.inp.nextInt();
            Main.inp.nextLine();

            switch(option){

                case 1:
                    addUser();
                    break;

                case 2:
                    viewUser();
                    break;

                case 3:
                    updateUser();
                    break;

                case 4:
                    deleteUser();
                    break;

                case 5:
                    Main.adminDashboard();
                    return;

                default: System.out.println("\nInvalid input, Try again.");
                manageUser();

            }
            
            System.out.print("\nDo you want to Continue: (yes / no): ");
            res = Main.inp.next();
        }while(res.equals("yes") || res.equals("1"));
        System.out.println("\nBack to admin dashboard");
        Main.adminDashboard();

    }
    
    public void addUser(){
        
        System.out.println("\n==ADD USER==");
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
    
    public void viewUser(){
        
        String mtradingQuery = "SELECT * FROM tbl_user";
        String[] mtradingHeaders = {"UID", "FULLNAME", "USERNAME", "PASSWORD", "EMAIL", "CONTACT", "ROLE"};
        String[] mtradingColumns = {"u_id", "u_fname", "u_name", "u_password", "u_email", "u_contact", "u_role"};
        
        config con = new config();
        System.out.println("\n==VIEW USER==");
        con.viewRecords(mtradingQuery, mtradingHeaders, mtradingColumns);
    }
    
    public void updateUser(){
        
        System.out.println("\n==UPDATE USER==");
        System.out.print("Enter User ID to Update: ");
        int idUpdate = Main.inp.nextInt();
        Main.inp.nextLine();
        
        System.out.println("Choose Want to Update!");
        System.out.println("1. Full Name");
        System.out.println("2. Username");
        System.out.println("3. Password");
        System.out.println("4. Email");
        System.out.println("5. contact");
        System.out.println("6. Role");
        System.out.println("7. All");
        System.out.println("8. Back\n");
        
        System.out.print("Coose an option: ");
        int option = Main.inp.nextInt();
        Main.inp.nextLine();
        
        String column = "";
        String column1 = "";
        switch(option){
            
            case 1: column = "u_fname"; break;
            case 2: column = "u_name"; break;
            case 3: column = "u_password"; break;
            case 4: column = "u_email"; break;
            case 5: column = "u_contact"; break;
            case 6: column1 = "u_role"; break;
            case 7: upadteAll(idUpdate); break;
            case 8: manageUser(); break;
            default: System.out.println("Invalid Input, Try again.");updateUser();
        }
        
        if(!column.isEmpty()){
            System.out.print("Enter new " +column+ " to Update: ");
            String newValue = Main.inp.nextLine();
            
            config con = new config();
            String sqlUpdate = "UPDATE tbl_user SET " + column + " = ? WHERE u_id = ?";
            con.updateRecord(sqlUpdate, newValue, idUpdate);
        }else if(!column1.isEmpty()){
            System.out.print("Enter new " +column1+ " to Update (1. Admin, 2.Cashier): ");
            int newValue = Main.inp.nextInt();
            
            String newRole = (newValue == 1) ? "Admin": "Cashier";
            System.out.println("Added Successfully role " +newRole+"!");
              
            config con = new config();
            String sqlUpdate = "UPDATE tbl_user SET " + column1 + " = ? WHERE u_id = ?";
            con.updateRecord(sqlUpdate, newRole, idUpdate);
        }
    }
    
    public void deleteUser(){
        
        System.out.println("\n==UPDATE USER==");
        System.out.print("Enter User ID to Delete: ");
        int idDelete = Main.inp.nextInt();
        
        config con = new config();
        String sqlDelete = "DELETE FROM tbl_user WHERE u_id = ?";
        con.deleteRecord(sqlDelete, idDelete);
    }
    
    public void upadteAll(int idUpdate){
        System.out.println("\n==ALL DATA UPDATE==");
        
        System.out.print("Enter new Full Name: ");
        String newFullName = Main.inp.nextLine();
            
        System.out.print("Enter new Username: ");
        String newUname = Main.inp.nextLine();
            
        System.out.print("Enter new Password: ");
        String newPass = Main.inp.nextLine();
            
        System.out.print("Enter new Email: ");
        String newEmail = Main.inp.nextLine();
            
        System.out.print("Enter new Contact: ");
        String newContact = Main.inp.nextLine();
            
        System.out.print("Enter new Role (1. Admin, 2. Cashier): ");
        int role = Main.inp.nextInt();
            
        String newRole = (role == 1) ? "Admin": "Cashier";
        System.out.println("Update Successfully role " +newRole+"!");
            
        config con = new config();
        String sqlUpdate = "UPDATE tbl_user SET u_fname = ?, u_name = ?, u_password = ?, u_email = ?, u_contact = ?, u_role = ? WHERE u_id = ?";
        con.updateRecord(sqlUpdate, newFullName, newUname, newPass, newEmail, newContact, newRole, idUpdate);
    }
}