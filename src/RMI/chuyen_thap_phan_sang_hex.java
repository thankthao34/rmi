package RMI;
import java.rmi.*;
import java.util.*;
import java.rmi.registry.*;
public class chuyen_thap_phan_sang_hex{
    public static String solve(byte[]s){
        String rs="";
        for(byte i: s){
            rs=rs+ Integer.toHexString(i);
        }
        return rs;
    }
    public static void main(String[] args) throws Exception{
        Registry rg = LocateRegistry.getRegistry("203.162.10.109", 1099);
        ByteService  bs = (ByteService)rg.lookup("RMIByteService");
        String ma ="B22DCCN804";
        String code="N53vqKd6";
        byte[] s= bs.requestData(ma, code);
        String rs = solve(s);
        bs.submitData(ma, code, rs.getBytes());
        System.out.println(rs);
    }
}