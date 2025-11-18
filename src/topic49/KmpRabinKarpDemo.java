import java.util.*;

public class KmpRabinKarpDemo {
    // KMP: compute LPS array
    static int[] lps(String p){
        int n=p.length(); int[] lps=new int[n]; int len=0; for(int i=1;i<n;){
            if(p.charAt(i)==p.charAt(len)) lps[i++]=++len; else if(len!=0) len=lps[len-1]; else lps[i++]=0;
        } return lps;
    }
    static List<Integer> kmpSearch(String text, String pat){
        List<Integer> res=new ArrayList<>();
        int[] L=lps(pat); int i=0,j=0; while(i<text.length()){
            if(text.charAt(i)==pat.charAt(j)){ i++; j++; if(j==pat.length()){ res.add(i-j); j=L[j-1]; } }
            else if(j!=0) j=L[j-1]; else i++;
        } return res;
    }
    // Rabin-Karp (simple rolling hash, base/mod)
    static List<Integer> rabinKarp(String s, String p){
        int n=s.length(), m=p.length(); List<Integer> res=new ArrayList<>(); if(m==0||m>n) return res;
        long mod=1_000_000_007L, base=911382323L; // large base to reduce collisions
        long pow=1; for(int i=1;i<m;i++) pow = (pow*base)%mod;
        long hp=0, hs=0; for(int i=0;i<m;i++){ hp=(hp*base+p.charAt(i))%mod; hs=(hs*base+s.charAt(i))%mod; }
        for(int i=0;i<=n-m;i++){
            if(hp==hs){ if(s.regionMatches(i, p, 0, m)) res.add(i); }
            if(i<n-m){ hs = ( (hs - s.charAt(i)*pow)%mod + mod )%mod; hs = (hs*base + s.charAt(i+m))%mod; }
        } return res;
    }
    public static void main(String[] args){
        String text = "ababcabcabababd"; String pat = "ababd";
        System.out.println("KMP=" + kmpSearch(text, pat));
        System.out.println("RK =" + rabinKarp(text, pat));
    }
}
