
package RMI;
import java.util.*;
import java.rmi.*;
import java.rmi.registry.*;

public class Byte_ma_hoa_bang_XOR {
    public static byte[] solve(byte[] s){
        byte [] key = "PTIT".getBytes();
        byte [ ] rs = new byte[s.length];
        for(int i =0;i<s.length;i++){
            rs[i]=(byte) (key[i%key.length]^s[i]);
        }
        return rs;
    }
    public static void main(String[] args) throws Exception{
        Registry rg = LocateRegistry.getRegistry("203.162.10.109",1099);
        ByteService bs = (ByteService)rg.lookup("RMIByteService");
        String ma ="B22DCCN851";
        String code="eQvYDAaV";
        byte[] s=bs.requestData(ma, code);
        String ss= Arrays.toString(s);
        System.out.println(ss);
        byte[] rs = solve(s);
        bs.submitData(ma, code, rs);
    }
}
