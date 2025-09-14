
package adminManage;

import Main.Main;
import cashierManage.createSale;
import config.config;

public class manageSale {
    
    public void manageSale(){
        
        createSale cs = new createSale();
        String res;
        
        do{
            System.out.println("\n==MANAGE SALE==");
            System.out.println("1. Create Sale");
            System.out.println("2. View All Sale");
            System.out.println("3. View Sales by Date Range");
            System.out.println("4. View Sales by Product");
            System.out.println("5. Back to Admin Dashboard\n");

            System.out.print("Choose an option: ");
            int option = Main.inp.nextInt();
            Main.inp.nextLine();

            switch(option){

                case 1:
                    cs.createSale();
                    break;

                case 2:
                    viewAllSale();
                    break;

                case 3:
                    viewSaleByDate();
                    break;

                case 4:
                    viewSaleByProduct();
                    break;

                case 5:
                    Main.adminDashboard();
                    return;

                default: System.out.println("Invalid input, Try Again."); manageSale();

            }
            System.out.print("\nDo you want continue (yes / no): ");
            res = Main.inp.next();
            
        }while(res.equals("yes") || res.equals("1"));
        System.out.println("\nBack to admin dashboard");
        Main.adminDashboard();
    }
    
    public void viewAllSale(){
        
        System.out.println("\n==VIEW ALL SALE==");
        config con = new config();
        con.viewAllSales();
    }
    
    public void viewSaleByDate(){
        
        System.out.println("\n==VIEW SALE BY DATE==");
        System.out.print("Enter start date (YYYY-MM-DD): ");
        String sDate = Main.inp.nextLine();
        
        System.out.print("Enter end date (YYYY-MM-DD): ");
        String eDate = Main.inp.nextLine();
        
        config con = new config();
        con.viewSalesByDateRange(sDate, eDate);
    }
    
    public void viewSaleByProduct(){
        
        System.out.println("\n==VIEW SALE BY PRODUCT==");
        System.out.print("Enter Product ID: ");
        int productId = Main.inp.nextInt();
        Main.inp.nextLine();
        
        config con = new config();
        con.viewSalesByProductId(productId);
    }
}