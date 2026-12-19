package il.ac.tau.cs.software1.collections;
import java.util.*;


public class WeirdComparator<T extends Integer> implements Comparator<T> {
    
    private int p;
    
    public WeirdComparator(int p) {this.p = p;}
    
    
    // a before b <-> cos(a%p) < cos(b%p)
    public int compare(T a, T b){
        if (a % p == b % p) return 0;
        else if (Math.cos(a % p) < Math.cos(b % p)) return -1;

        return 1;

    }
}
