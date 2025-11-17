
package RMI;
import java.util.*;
import java.rmi.*;
import java.rmi.registry.*;

public class Data_dong_xu_toi_thieu {
    public static List<String> solve(int amount){
        List<String> sb = new ArrayList<>();
        int[] values = {10,5,2,1};
        for(int i : values){
            while(amount>=i){
                sb.add(i+"");
                amount-=i;
            }
        }
        return sb;
    }
    public static void main(String[] args) throws Exception{
        Registry rg = LocateRegistry.getRegistry("203.162.10.109",1099);
        DataService ds = (DataService)rg.lookup("RMIDataService");
        String ma="B22DCCN567";
        String code = "fkAUobo5";
        int amount = (int) ds.requestData(ma, code);
        System.out.println(amount);
        List<String> s = solve(amount);
        String rs=s.size()+"; "+s.getFirst();
        for(int i=1;i<s.size();i++)
            rs+=","+s.get(i);
        System.out.println(rs.trim());
        ds.submitData(ma, code, rs);
    }
    
}
