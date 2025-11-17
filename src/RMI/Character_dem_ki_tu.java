
package RMI;
import java.util.*;
import java.rmi.*;
import java.rmi.registry.*;

public class Character_dem_ki_tu {
    public static String solve(String s){
        int [] l = new int[256] ;
        for(int i=0;i<s.length();i++){
            l[s.charAt(i)]++;
        }
        String rs="{"+"\""+s.charAt(0)+"\""+": "+l[s.charAt(0)];
        l[s.charAt(0)]=0;
        for(int i=1;i<s.length();i++){
            if(l[s.charAt(i)]>0){
                rs=rs+ ", "+"\""+s.charAt(i)+"\""+": "+l[s.charAt(i)];
                l[s.charAt(i)]=0;
            }
        }
        return rs+"}";
    }
    public static void main(String[] args) throws Exception{
        Registry rg = LocateRegistry.getRegistry("203.162.10.109", 1099);
        CharacterService cs = (CharacterService)rg.lookup("RMICharacterService");
        String ma ="B22DCCN567";
        String code="vlJT0a1L";
        String s= cs.requestCharacter(ma, code);
        System.out.println(s);
        String rs = solve(s);
        System.out.println(rs);
        cs.submitCharacter(ma, code, rs);
    }
}
