
import java.util.HashMap;

public class ArrayL30 {






//        

static  int firstRepeatingElement(int[] arr){
    HashMap<Integer,Integer> freq = new HashMap<>();
    for (int i = 0; i < arr.length; i++) {
      freq.put(arr[i], freq.getOrDefault(arr[i], 0)+1);
    }

    for(int i : freq.keySet()){
        if(freq.get(i) > 1){
           return i;
        }
    }
    return  -1;
}
public static void main(String[] args) {
     int arr[] = {10,5,3,4,3,5,6};
     
    System.out.println( firstRepeatingElement(arr));

}
    
}
