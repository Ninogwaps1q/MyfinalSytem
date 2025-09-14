
package cashierManage;

import Authentication.Authentication;
import config.config;

public class createSale {
    
    public void createSale(){
        
        System.out.println("\n==CREATE SALE==");
        
        config con = new config();
        con.createSales(Authentication.loggedInUserId);
    }
}
