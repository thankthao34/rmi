
package RMI;
import java.util.*;
import java.rmi.*;
import java.rmi.registry.*;
public class phan_chia_chan_le {
    public static byte[] solve(byte[]s){
        byte [] rs = new byte[s.length];
        int idx =0;
        for (byte a: s)
            if(a%2==0) rs[idx++]=a;
         for (byte a: s)
            if(a%2==1) rs[idx++]=a;
        return rs;
    }
    public static void main(String[] args) throws Exception{
        Registry rg = LocateRegistry.getRegistry("203.162.10.109",1099);
        ByteService bs = (ByteService)rg.lookup("RMIByteService");
        String ma ="B22DCCN567";
        String code = "w8fdB4Ve";
        byte[]s= bs.requestData(ma, code);
        System.out.println(Arrays.toString(s));
        byte[] rs = solve(s);
        System.out.println(Arrays.toString(rs));
        bs.submitData(ma, code, rs);
    }
}
