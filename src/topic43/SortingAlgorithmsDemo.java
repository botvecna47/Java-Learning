import java.util.*;

public class SortingAlgorithmsDemo {
    static void mergeSort(int[] a){ mergeSort(a, 0, a.length-1, new int[a.length]); }
    static void mergeSort(int[] a, int l, int r, int[] tmp){
        if(l>=r) return; int m=(l+r)>>>1; mergeSort(a,l,m,tmp); mergeSort(a,m+1,r,tmp);
        int i=l,j=m+1,k=l; while(i<=m||j<=r){ if(j>r || (i<=m && a[i]<=a[j])) tmp[k++]=a[i++]; else tmp[k++]=a[j++]; }
        for(int t=l;t<=r;t++) a[t]=tmp[t];
    }
    public static void main(String[] args){
        int[] a = {5,2,9,1,5,6};
        mergeSort(a);
        System.out.println("mergeSorted=" + Arrays.toString(a));
        List<String> s = new ArrayList<>(List.of("aa","b","ccc"));
        s.sort(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        System.out.println("sorted by len,name=" + s);
    }
}
