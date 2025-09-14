
package config;

import Authentication.Authentication;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import Main.Main;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



public class config {
    
     public static Connection connectDB() {
        Connection con = null;
        try {
            Class.forName("org.sqlite.JDBC");
            con = DriverManager.getConnection("jdbc:sqlite:mtrading.db");

            try (Statement stmt = con.createStatement()) {
                stmt.execute("PRAGMA busy_timeout = 5000"); // wait 5 seconds if busy
                stmt.execute("PRAGMA journal_mode=WAL"); // allow concurrent read/write
            }

            System.out.println("\nConnection Successful");
        } catch (Exception e) {
            System.out.println("Connection Failed: " + e);
        }
        return con;
    }
    
    public void addRecord(String sql, Object... values) {
    try (Connection conn = this.connectDB(); // Use the connectDB method
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        // Loop through the values and set them in the prepared statement dynamically
        for (int i = 0; i < values.length; i++) {
            if (values[i] instanceof Integer) {
                pstmt.setInt(i + 1, (Integer) values[i]); // If the value is Integer
            } else if (values[i] instanceof Double) {
                pstmt.setDouble(i + 1, (Double) values[i]); // If the value is Double
            } else if (values[i] instanceof Float) {
                pstmt.setFloat(i + 1, (Float) values[i]); // If the value is Float
            } else if (values[i] instanceof Long) {
                pstmt.setLong(i + 1, (Long) values[i]); // If the value is Long
            } else if (values[i] instanceof Boolean) {
                pstmt.setBoolean(i + 1, (Boolean) values[i]); // If the value is Boolean
            } else if (values[i] instanceof java.util.Date) {
                pstmt.setDate(i + 1, new java.sql.Date(((java.util.Date) values[i]).getTime())); // If the value is Date
            } else if (values[i] instanceof java.sql.Date) {
                pstmt.setDate(i + 1, (java.sql.Date) values[i]); // If it's already a SQL Date
            } else if (values[i] instanceof java.sql.Timestamp) {
                pstmt.setTimestamp(i + 1, (java.sql.Timestamp) values[i]); // If the value is Timestamp
            } else {
                pstmt.setString(i + 1, values[i].toString()); // Default to String for other types
            }
        }

        pstmt.executeUpdate();
        System.out.println("Record added successfully!");
    } catch (SQLException e) {
        System.out.println("Error adding record: " + e.getMessage());
    }
}
     public void addLogin() {
        int attempts = 3;
        boolean loggedIn = false;

        while (attempts > 0 && !loggedIn) {
            System.out.print("Enter Username: ");
            String uname = Main.inp.nextLine();

            System.out.print("Enter Password: ");
            String pass = Main.inp.nextLine();

            String sql = "SELECT * FROM tbl_user WHERE u_name = ? AND u_password = ?";

            try (Connection conn = this.connectDB();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, uname);
                pstmt.setString(2, pass);

                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {
                    Authentication.loggedInUserId = rs.getInt("u_id");         
                    Authentication.loggedInFullName = rs.getString("u_fname"); 
                    Authentication.loggedInRole = rs.getString("u_role");

                    System.out.println("\nLogin Successful! (Role: " + Authentication.loggedInRole + ")");
                    System.out.println("Welcome back, " + Authentication.loggedInFullName + "!\n");

                    // 🚀 Route to dashboards
                    if (Authentication.loggedInRole.equalsIgnoreCase("Admin")) {
                        Main.adminDashboard();
                    } else if(Authentication.loggedInRole.equalsIgnoreCase("Cashier")){
                        Main.cashierDashboard();
                    }

                    loggedIn = true;
                } else {
                    attempts--;
                    System.out.println("Invalid Username or Password!\n");
                    if (attempts > 0) {
                        System.out.println("Attempts left: " + attempts);
                    } else {
                        System.out.println("Maximum login attempts reached. Returning to main menu...");
                        Main.main(null);
                        return;
                    }
                }

            } catch (Exception e) {
                System.out.println("Login Error: " + e.getMessage());
            }
        }
    }
     
     public void viewRecords(String sqlQuery, String[] columnHeaders, String[] columnNames) {

        if (columnHeaders.length != columnNames.length) {
            System.out.println("Error: Mismatch between column headers and column names.");
            return;
        }

        try (Connection conn = this.connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sqlQuery);
             ResultSet rs = pstmt.executeQuery()) {

            // Print the headers dynamically
            StringBuilder headerLine = new StringBuilder();
            headerLine.append("--------------------------------------------------------------------------------\n| ");
            for (String header : columnHeaders) {
                headerLine.append(String.format("%-20s | ", header)); // Adjust formatting as needed
            }
            headerLine.append("\n--------------------------------------------------------------------------------");

            System.out.println(headerLine.toString());

            // Print the rows dynamically based on the provided column names
            while (rs.next()) {
                StringBuilder row = new StringBuilder("| ");
                for (String colName : columnNames) {
                    String value = rs.getString(colName);
                    row.append(String.format("%-20s | ", value != null ? value : "")); // Adjust formatting
                }
                System.out.println(row.toString());
            }
            System.out.println("--------------------------------------------------------------------------------");

        } catch (SQLException e) {
            System.out.println("Error retrieving records: " + e.getMessage());
        }
    }
     
     public void updateRecord(String sql, Object... values) {
        try (Connection conn = this.connectDB(); // Use the connectDB method
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Loop through the values and set them in the prepared statement dynamically
            for (int i = 0; i < values.length; i++) {
                if (values[i] instanceof Integer) {
                    pstmt.setInt(i + 1, (Integer) values[i]); // If the value is Integer
                } else if (values[i] instanceof Double) {
                    pstmt.setDouble(i + 1, (Double) values[i]); // If the value is Double
                } else if (values[i] instanceof Float) {
                    pstmt.setFloat(i + 1, (Float) values[i]); // If the value is Float
                } else if (values[i] instanceof Long) {
                    pstmt.setLong(i + 1, (Long) values[i]); // If the value is Long
                } else if (values[i] instanceof Boolean) {
                    pstmt.setBoolean(i + 1, (Boolean) values[i]); // If the value is Boolean
                } else if (values[i] instanceof java.util.Date) {
                    pstmt.setDate(i + 1, new java.sql.Date(((java.util.Date) values[i]).getTime())); // If the value is Date
                } else if (values[i] instanceof java.sql.Date) {
                    pstmt.setDate(i + 1, (java.sql.Date) values[i]); // If it's already a SQL Date
                } else if (values[i] instanceof java.sql.Timestamp) {
                    pstmt.setTimestamp(i + 1, (java.sql.Timestamp) values[i]); // If the value is Timestamp
                } else {
                    pstmt.setString(i + 1, values[i].toString()); // Default to String for other types
                }
            }

            pstmt.executeUpdate();
            System.out.println("Record updated successfully!");
        } catch (SQLException e) {
            System.out.println("Error updating record: " + e.getMessage());
        }
    }
     
    public void deleteRecord(String sql, Object... values) {
        try (Connection conn = this.connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (int i = 0; i < values.length; i++) {
                if (values[i] instanceof Integer) {
                    pstmt.setInt(i + 1, (Integer) values[i]);
                } else {
                    pstmt.setString(i + 1, values[i].toString()); 
                }
            }

            pstmt.executeUpdate();
            System.out.println("Record deleted successfully!");
        } catch (SQLException e) {
            System.out.println("Error deleting record: " + e.getMessage());
        }
    }
    
    public void createSales(int userId) {

        String selectProduct = "SELECT p_name, price, p_stock FROM tbl_product WHERE p_id = ?";
        String insertSale = "INSERT INTO tbl_sale(p_id, u_id, quantity, subtotal, s_date) VALUES (?, ?, ?, ?, ?)";
        String updateStock = "UPDATE tbl_product SET p_stock = ? WHERE p_id = ?";

        List<Map<String, Object>> cart = new ArrayList<>();

        try (Connection conn = this.connectDB()) {
            while (true) {
                System.out.print("\nEnter Product ID (0 to finish): ");
                int productId = Main.inp.nextInt();
                if (productId == 0) break;

                System.out.print("Enter Quantity: ");
                int quantity = Main.inp.nextInt();

                try (PreparedStatement pstmtSelect = conn.prepareStatement(selectProduct)) {
                    pstmtSelect.setInt(1, productId);
                    ResultSet rs = pstmtSelect.executeQuery();

                    if (rs.next()) {
                        String pName = rs.getString("p_name");
                        float price = rs.getFloat("price");
                        int stock = rs.getInt("p_stock");

                        if (quantity > stock) {
                            System.out.println("Not enough stock! Available: " + stock);
                        } else {
                            Map<String, Object> item = new HashMap<>();
                            item.put("id", productId);
                            item.put("name", pName);
                            item.put("qty", quantity);
                            item.put("price", price);
                            item.put("subtotal", price * quantity);
                            cart.add(item);

                            try (PreparedStatement pstmtUpdate = conn.prepareStatement(updateStock)) {
                                pstmtUpdate.setInt(1, stock - quantity);
                                pstmtUpdate.setInt(2, productId);
                                pstmtUpdate.executeUpdate();
                            }
                            System.out.println("Added " + pName + " x" + quantity + " to cart.");
                        }
                    } else {
                        System.out.println("Product not found!");
                    }
                }
            }

            if (!cart.isEmpty()) {
                String date = java.time.LocalDateTime.now()
                        .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

                float grandTotal = 0;

                for (Map<String, Object> item : cart) {
                    try (PreparedStatement pstmtInsert = conn.prepareStatement(insertSale)) {
                        pstmtInsert.setInt(1, (int) item.get("id"));
                        pstmtInsert.setInt(2, userId);
                        pstmtInsert.setInt(3, (int) item.get("qty"));
                        pstmtInsert.setFloat(4, (float) item.get("subtotal"));
                        pstmtInsert.setString(5, date);
                        pstmtInsert.executeUpdate();
                    }
                    grandTotal += (float) item.get("subtotal");
                }

                System.out.println("\n====== RECEIPT ======");
                for (Map<String, Object> item : cart) {
                   System.out.printf("%s x%s : %.2f = %.2f%n", item.get("name"), item.get("qty"), item.get("price"), item.get("subtotal"));
                }
                System.out.println("---------------------");
                System.out.printf("TOTAL: %.2f\n", grandTotal);
                System.out.println("Date: " + date);
                System.out.println("Cashier/User ID: " + userId);
                System.out.println("======================\n");
            } else {
                System.out.println("No items in cart.");
            }

        } catch (SQLException e) {
            System.out.println("Error in creating sales: " + e.getMessage());
        }
    }
    
    public void viewMySales(int userId) {
        String sql = "SELECT s.s_id, p.p_name, s.quantity, s.subtotal " +
                     "FROM tbl_sale s " +
                     "JOIN tbl_product p ON s.p_id = p.p_id " +
                     "WHERE s.u_id = ?";

        try (Connection conn = this.connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("-------------------------------------------------------------");
            System.out.printf("%-8s | %-15s | %-5s | %-10s |\n", "Sale ID", "Product Name", "Qty", "Subtotal");
            System.out.println("-------------------------------------------------------------");

            float total = 0;
            while (rs.next()) {
                int saleId = rs.getInt("s_id");
                String productName = rs.getString("p_name");
                int qty = rs.getInt("quantity");
                float subtotal = rs.getFloat("subtotal");

                System.out.printf("%-8d | %-15s | %-5d | %10.2f |\n", saleId, productName, qty, subtotal);
                total += subtotal;
            }

            System.out.println("-------------------------------------------------------------");
            System.out.printf("Total Sales by %s: %.2f\n", Authentication.loggedInFullName, total);

        } catch (SQLException e) {
            System.out.println("Error retrieving sales: " + e.getMessage());
        }
    }
    
    public void viewAllSales() {
        String sql = "SELECT s.s_id, p.p_name, u.u_fname, s.quantity, s.subtotal, s.s_date " +
                     "FROM tbl_sale s " +
                     "JOIN tbl_product p ON s.p_id = p.p_id " +
                     "JOIN tbl_user u ON s.u_id = u.u_id " +
                     "ORDER BY s.s_date DESC";

        try (Connection conn = this.connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("------------------------------------------------------------------------------------------");
            System.out.printf("%-8s | %-15s | %-20s | %-5s | %-12s | %-20s |\n", 
                              "Sale ID", "Product Name", "Cashier", "Qty", "Subtotal", "Date");
            System.out.println("------------------------------------------------------------------------------------------");

            float total = 0;
            while (rs.next()) {
                int saleId = rs.getInt("s_id");
                String productName = rs.getString("p_name");
                String cashier = rs.getString("u_fname");
                int qty = rs.getInt("quantity");
                float subtotal = rs.getFloat("subtotal");
                String date = rs.getString("s_date");

                System.out.printf("%-8d | %-15s | %-20s | %-5d | %-10.2f | %-20s |\n", 
                                  saleId, productName, cashier, qty, subtotal, date);
                total += subtotal;
            }

            System.out.println("------------------------------------------------------------------------------------------");
            System.out.printf("Total Sales (ALL): %.2f\n", total);

        } catch (SQLException e) {
            System.out.println("Error retrieving all sales: " + e.getMessage());
        }
    }
    public void viewSalesByDateRange(String startDate, String endDate) {
        String sql = "SELECT s.s_id, p.p_name, u.u_fname, s.quantity, s.subtotal, s.s_date " +
                     "FROM tbl_sale s " +
                     "JOIN tbl_product p ON s.p_id = p.p_id " +
                     "JOIN tbl_user u ON s.u_id = u.u_id " +
                     "WHERE s.s_date BETWEEN ? AND ? " +
                     "ORDER BY s.s_date ASC";

        try (Connection conn = this.connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, startDate + " 00:00:00");
            pstmt.setString(2, endDate + " 23:59:59");

            ResultSet rs = pstmt.executeQuery();

            System.out.println("-------------------------------------------------------------");
            System.out.printf("%-8s | %-15s | %-20s | %-5s | %-10s | %-20s |\n",
                              "Sale ID", "Product", "Cashier", "Qty", "Subtotal", "Date");
            System.out.println("-------------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-8d | %-15s | %-20s | %-5d | %-10.2f | %-20s |\n",
                                  rs.getInt("s_id"),
                                  rs.getString("p_name"),
                                  rs.getString("u_fname"),
                                  rs.getInt("quantity"),
                                  rs.getFloat("subtotal"),
                                  rs.getString("s_date"));
            }

            System.out.println("-------------------------------------------------------------");

        } catch (SQLException e) {
            System.out.println("Error fetching sales: " + e.getMessage());
        }
    }
    
    public void viewSalesByProductId(int productId) {
        String sql = "SELECT s.s_id, p.p_name, u.u_fname, s.quantity, s.subtotal, s.s_date " +
                     "FROM tbl_sale s " +
                     "JOIN tbl_product p ON s.p_id = p.p_id " +
                     "JOIN tbl_user u ON s.u_id = u.u_id " +
                     "WHERE s.p_id = ? " +
                     "ORDER BY s.s_date ASC";

        try (Connection conn = this.connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, productId);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("-------------------------------------------------------------");
            System.out.printf("%-8s | %-15s | %-20s | %-5s | %-10s | %-20s |\n",
                              "Sale ID", "Product", "Cashier", "Qty", "Subtotal", "Date");
            System.out.println("-------------------------------------------------------------");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("%-8d | %-15s | %-20s | %-5d | %-10.2f | %-20s |\n",
                                  rs.getInt("s_id"),
                                  rs.getString("p_name"),
                                  rs.getString("u_fname"),
                                  rs.getInt("quantity"),
                                  rs.getFloat("subtotal"),
                                  rs.getString("s_date"));
            }

            if (!hasData) {
                System.out.println("No sales found for Product ID " + productId);
            }

            System.out.println("-------------------------------------------------------------");

        } catch (SQLException e) {
            System.out.println("Error fetching sales by Product ID: " + e.getMessage());
        }
    }
    
    public void addStocks(int adminId) {  
        System.out.print("Enter Product ID: ");
        int pid = Main.inp.nextInt();
        System.out.print("Enter Quantity to Add: ");
        int qty = Main.inp.nextInt();

        String select = "SELECT p_stock FROM tbl_product WHERE p_id=?";
        String update = "UPDATE tbl_product SET p_stock=? WHERE p_id=?";
        String insert = "INSERT INTO tbl_inventory(p_id, u_id, action_Type, adjustQuantity, date) VALUES(?,?,?,?,?)";

        try (Connection conn = this.connectDB();
             PreparedStatement psSel = conn.prepareStatement(select)) {

            psSel.setInt(1, pid);
            ResultSet rs = psSel.executeQuery();

            if (rs.next()) {
                int stock = rs.getInt("p_stock");
                int newStock = stock + qty;

                try (PreparedStatement psUp = conn.prepareStatement(update);
                     PreparedStatement psIn = conn.prepareStatement(insert)) {

                    // Update product stock
                    psUp.setInt(1, newStock);
                    psUp.setInt(2, pid);
                    psUp.executeUpdate();

                    // Insert inventory record with current date/time
                    String now = java.time.LocalDateTime.now()
                                    .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    psIn.setInt(1, pid);
                    psIn.setInt(2, adminId);
                    psIn.setString(3, "ADD");
                    psIn.setInt(4, qty);
                    psIn.setString(5, now); // Pass current datetime
                    psIn.executeUpdate();

                    System.out.println("Stock added successfully!");
                }
            } else {
                System.out.println("Product not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error adding stock: " + e.getMessage());
        }
    }
    public void removeStock(int adminId) { 
        
        System.out.print("Enter Product ID: ");
        int pid = Main.inp.nextInt();
        
        System.out.print("Enter Quantity to Remove: ");
        int qty = Main.inp.nextInt();

        String select = "SELECT p_stock FROM tbl_product WHERE p_id=?";
        String update = "UPDATE tbl_product SET p_stock=? WHERE p_id=?";
        String insert = "INSERT INTO tbl_inventory(p_id, u_id, action_Type, adjustQuantity, date) VALUES(?,?,?,?,?)";

        try (Connection conn = this.connectDB();
             PreparedStatement psSel = conn.prepareStatement(select)) {

            psSel.setInt(1, pid);
            ResultSet rs = psSel.executeQuery();

            if (rs.next()) {
                int stock = rs.getInt("p_stock");

                if (qty > stock) {
                    System.out.println("Cannot remove more than current stock! Available: " + stock);
                    return;
                }

                int newStock = stock - qty;

                try (PreparedStatement psUp = conn.prepareStatement(update);
                     PreparedStatement psIn = conn.prepareStatement(insert)) {

                    // Update product stock
                    psUp.setInt(1, newStock);
                    psUp.setInt(2, pid);
                    psUp.executeUpdate();

                    // Insert inventory adjustment record
                    String now = java.time.LocalDateTime.now()
                                    .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    psIn.setInt(1, pid);
                    psIn.setInt(2, adminId);
                    psIn.setString(3, "REMOVE");
                    psIn.setInt(4, qty);
                    psIn.setString(5, now);
                    psIn.executeUpdate();

                    System.out.println("Stock removed successfully!");
                }

            } else {
                System.out.println("Product not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error removing stock: " + e.getMessage());
        }
    }
}