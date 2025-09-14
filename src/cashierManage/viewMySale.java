
package cashierManage;

import Authentication.Authentication;
import config.config;

public class viewMySale {
    
    public void viewSale(){
        
        System.out.println("\n==VIEW MY SALE==");
        config con = new config();
        con.viewMySales(Authentication.loggedInUserId);
    }
    
}
