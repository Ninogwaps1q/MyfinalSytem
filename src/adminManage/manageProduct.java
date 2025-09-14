
package adminManage;

import Main.Main;
import config.config;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class manageProduct {
    
    public void manageProduct(){
        
        String res;
        do{
            System.out.println("\n==MANAGE PRODUCT==");
            System.out.println("1. Add Product");
            System.out.println("2. View Product");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Back to Admin Dashboard\n");

            System.out.print("Choose an option: ");
            int option = Main.inp.nextInt();
            Main.inp.nextLine();

            switch(option){

                case 1:
                    addProduct();
                    break;

                case 2:
                    viewProduct();
                    break;

                case 3:
                    updateProduct();
                    break;

                case 4:
                    deleteProduct();
                    break;
                    
                case 5:
                    Main.adminDashboard();
                    return;
                    
                default: System.out.println("Invalid input, Try again.");manageProduct();
            }
            System.out.print("\nDo you want to continue? (yes / no): ");
            res = Main.inp.next();
        }while(res.equals("yes") || res.equals("1"));
        System.out.println("\nBack to admin dashboard");
        Main.adminDashboard();
    }
    
    public void addProduct(){
        
        System.out.println("\n==ADD PRODUCT==");
        System.out.print("Enter Product Name: ");
        String pName = Main.inp.nextLine();
        
        System.out.print("Product Category: ");
        String category = Main.inp.nextLine();
        
        System.out.print("Product Price: ");
        float price = Main.inp.nextFloat();
        
        System.out.print("Product stock: ");
        int stock = Main.inp.nextInt();
        Main.inp.nextLine();
        
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String addDate = currentDate.format(formatter);
        
        System.out.println("Product " +pName+ " Added successfully on " +addDate);
        
        config con = new config();
        String sql = "INSERT INTO tbl_product(p_name, p_category, price, p_stock, addDate) VALUES (?, ?, ?, ?, ?)";
        con.addRecord(sql, pName, category, price, stock, addDate);
    }
    
    public void viewProduct(){
        
        String mtradingQuery = "SELECT * FROM tbl_product";
        String[] mtradingHeaders = {"PID", "PRODUCT NAME", "CATEGORY", "PRICE", "STOCK", "DATE ADDED"};
        String[] mtradingColumns = {"p_id", "p_name", "p_category", "price", "p_stock", "addDate"};
        
        config con = new config();
        con.viewRecords(mtradingQuery, mtradingHeaders, mtradingColumns);
    }
    
    public void updateProduct(){
        
        System.out.println("\n==UPDATE PRODUCT==");
        System.out.print("Enter Product ID to Update: ");
        int pidUpdate = Main.inp.nextInt();
        Main.inp.nextLine();
        
        System.out.print("Enter New Product Name: ");
        String newPname = Main.inp.nextLine();
        
        System.out.print("New Product Category: ");
        String newCategory = Main.inp.nextLine();
        
        System.out.print("New Product Price: ");
        float newPrice = Main.inp.nextFloat();
        
        System.out.print("New Product Stock: ");
        int newStock = Main.inp.nextInt();
        
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String newAddDate = currentDate.format(formatter);
        
        config con = new config();
        String sqlUpdate = "UPDATE tbl_product SET p_name = ?, p_category = ?, price = ?, p_stock = ?, addDate = ? WHERE p_id = ?";
        con.updateRecord(sqlUpdate, newPname, newCategory, newPrice, newStock, newAddDate, pidUpdate);
            
    }
    
    public void deleteProduct(){
        
        System.out.println("\n==UPDATE PRODUCT==");
        System.out.print("Enter Product ID to Delete: ");
        int pidDelete = Main.inp.nextInt();
        Main.inp.nextLine();
        
        config con = new config();
        String sqlDelete = "DELETE FROM tbl_product WHERE p_id = ?";
        con.deleteRecord(sqlDelete, pidDelete);
    }
}