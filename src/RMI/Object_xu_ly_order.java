
package RMI;
import java.util.*;
import java.rmi.*;
import java.rmi.registry.*;

public class Object_xu_ly_order {
    public static Order solve(Order o){
        Order rs = new Order();
        String orderCode ="";
        String dau= o.getShippingType().substring(0,2).toUpperCase();
        String giua=o.getCustomerCode().substring(o.getCustomerCode().length()-3);
        String [] ngay = o.getOrderDate().split("-");
        String cuoi = ngay[2]+ngay[1];
        rs.setId(o.getId());
        rs.setCustomerCode(o.getCustomerCode());
        rs.setOrderDate(o.getOrderDate());
        rs.setShippingType(o.getShippingType());
        rs.setOrderCode(dau+giua+cuoi);
        return rs;
    }
    public static void main(String[] args) throws Exception{
        Registry rg = LocateRegistry.getRegistry("203.162.10.109",1099);
        ObjectService os = (ObjectService)rg.lookup("RMIObjectService");
        String ma="B22DCCN851";
        String code="3RAsDZyj";
        Order o=(Order)os.requestObject(ma, code);
        Order rs =solve(o);
        os.submitObject(ma, code, rs);
    }
    
}
