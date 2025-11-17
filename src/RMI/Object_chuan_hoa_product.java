
package RMI;
import java.io.Serializable;
import java.util.*;
import java.rmi.*;
import java.rmi.registry.*;

public class Object_chuan_hoa_product {
    public static Product solve(Product p){
        Product rs = new Product();
        rs.setId(p.getId());
        rs.setImportPrice(p.getImportPrice());
        rs.setCode(p.getCode().toUpperCase());
        rs.setExportPrice(p.getImportPrice()*1.2);
        return rs;
    }
    public static void main(String[] args) throws Exception{
        Registry rg = LocateRegistry.getRegistry("203.162.10.109",1099);
        ObjectService os = (ObjectService)rg.lookup("RMIObjectService");
        String ma ="B22DCCN567";
        String code="XzWJu14v";
        Product p= (Product) os.requestObject(ma, code);
        Product rs = solve(p);
        os.submitObject(ma, code, (Serializable)(Product)rs);
    }
}
