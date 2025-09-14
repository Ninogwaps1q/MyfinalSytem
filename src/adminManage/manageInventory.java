
package adminManage;

import Main.Main;
import config.config;

public class manageInventory {
    
    
    public void manageInventory(int adminId){
        
        String res;
        do{
            System.out.println("\n== MANAGE INVENTORY ==");
            System.out.println("1. Add Stock");
            System.out.println("2. Remove Stock");
            System.out.println("3. View Stock");
            System.out.println("4. View Inventory Adjustments");
            System.out.println("5. Back to admin Dashboard\n");

            System.out.print("Choose an option: ");
            int option = Main.inp.nextInt();

            switch(option){

                case 1:
                    addStock(adminId);
                    break;

                case 2:
                    removeStock(adminId);
                    break;

                case 3:
                    viewStock();
                    break;

                case 4:
                    viewInventoryAdjust();
                    break;

                case 5:
                    Main.adminDashboard();

                default: System.out.println("Invalid input, Try Again."); manageInventory(adminId);
            }
            System.out.print("\nDo you want to continue (yes / no): ");
            res = Main.inp.next();
        }while(res.equals("yes") || res.equals("1"));
        System.out.println("\nBack to admin dashboard");
        Main.adminDashboard();
    }
    
    public void addStock(int adminId){
       
        System.out.println("\n== ADD STOCK ==");
        config con = new config();
        con.addStocks(adminId);
    }
    
    public void removeStock(int adminId){
        
        System.out.println("\n== REMOVE STOCK ==");
        config con = new config();
        con.removeStock(adminId);
    }
    public void viewStock(){
        
        config con = new config();

        String[] columnHeaders = {"ID", "Product Name", "Stock"};
        String[] columnNames = {"p_id", "p_name", "p_stock"};

        String sql = "SELECT * FROM tbl_product ORDER BY p_name ASC";

        con.viewRecords(sql, columnHeaders, columnNames);
    }
    
    public void viewInventoryAdjust(){
        
        System.out.println("\n== VIEW INVENTORY ADJUSTMENTS ==");

        config con = new config();
        String[] columnHeaders = {"ID", "Product ID", "Admin ID", "Action", "Quantity", "Date"};
        String[] columnNames = {"i_id", "p_id", "u_id", "action_Type", "adjustQuantity", "date"};

        String sql = "SELECT * FROM tbl_inventory ORDER BY date DESC";
        con.viewRecords(sql, columnHeaders, columnNames);
    }
}