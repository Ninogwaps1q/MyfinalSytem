
package Main;

import Authentication.Authentication;
import adminManage.manageInventory;
import adminManage.manageProduct;
import adminManage.manageSale;
import java.util.Scanner;
import adminManage.manageUser;
import cashierManage.createSale;
import cashierManage.viewMySale;


public class Main {
    
    public static Scanner inp = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        Authentication aut = new Authentication();
        
        System.out.println("\nWELCOME TO MY SYSTEM!");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit\n");
        
        System.out.print("Choose an option: ");
        int option = inp.nextInt();
        inp.nextLine();
        
            switch(option){

                case 1:
                    aut.login();
                    break;

                case 2:
                    aut.register();
                    break;

                case 3:
                    System.out.println("Exit......");
                    break;

                default: System.out.println("Invalid inputed, Try Again.");
                    main(null);
                    
            }
    }
    
    public static void adminDashboard(){

        int aId = Authentication.loggedInUserId;
        manageUser mu = new manageUser();
        manageProduct mp = new manageProduct();
        manageSale ms = new manageSale();
        manageInventory mi = new manageInventory();
        
        
        System.out.println("==ADMIN DASHBOARD==");
        System.out.println("1. Manage Users");
        System.out.println("2. Manage Product");
        System.out.println("3. Manage Sale");
        System.out.println("4. Manage Inventory");
        System.out.println("5. Logout\n");
        
        System.out.print("Choose an option: ");
        int option = inp.nextInt();
        inp.nextLine();
        
        switch(option){
            
            case 1:
                mu.manageUser();
                break;
                
            case 2:
                mp.manageProduct();
                break;
                
            case 3:
                ms.manageSale();
                break;
                
            case 4:
               mi.manageInventory(aId);
                break;
                
            case 5:
                main(null);
                return;
                
            default: System.out.println("\nInvalid input, Try again.");
            adminDashboard();
        
      
        }
        
    }
    
    public static void cashierDashboard(){
        
        createSale cs = new createSale();
        manageProduct mp = new manageProduct();
        viewMySale vs = new viewMySale();
        
        String res;
        do{
            System.out.println("==CASHIER DASHBOARD==");
            System.out.println("1. Sell Product");
            System.out.println("2. View Products");
            System.out.println("3. View My Sales");
            System.out.println("4. Logout\n");

            System.out.print("Choose an option: ");
            int option = inp.nextInt();
            inp.nextLine();

            switch(option){

                case 1:
                    cs.createSale();
                    break;

                case 2:
                    mp.viewProduct();
                    break;

                case 3:
                    vs.viewSale();
                    break;

                case 4:
                    main(null);

                default: System.out.println("\nInvalid input, Try again.");
                cashierDashboard();
            }
            System.out.print("\nDo You Want To Continue (yes / no): ");
            res = Main.inp.next();
        }while(res.equals("yes") || res.equals("1"));
        System.out.println("Back to Main");
        main(null);
    }
}