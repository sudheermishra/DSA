import java.util.*;

public class ArrayManupulation {






//                  1.    Reverse an array using 2 pointer appoach

   static void reverse(int[] arr){
    int end = arr.length-1;
    int temp;
    
    for(int i = 0; i<=end; i++){
       temp = arr[i];
       arr[i] = arr[end];
       arr[end] = temp;
       end--;
    }
     for (int i : arr) {
          System.out.println(arr);
     }
   }






//                             2.  shift array element by 1 position


static void shift1(int[] arr){
        int temp = arr [arr.length-1];
        for(int i = arr.length-1; i > 0; i--){
              arr[i] = arr[i-1];
        }
        arr[0] = temp;
        for (int i: arr) {
              System.out.println(i);            
        }
}







//                            3.  alternateExtremeArray  using two pointer apporach


static void  alternateExtremeArray(int[] arr){
       
    int i = 0;
    int j = arr.length-1;

    while (i<=j) { 
         if (i==j){
             System.out.print(arr[i]);
             return;
         }
         else{
             System.out.println(arr[i]);
             i++;
             System.out.println(arr[j]);
             j--;
         }
    }
}







//                              4.  mode of the array


static void modefre(int[] arr){

    HashMap<Integer,Integer> freq = new HashMap<>();

    for(int i = 0; i<arr.length; i++){
        freq.put(arr[i], freq.getOrDefault(arr[i], 0)+1);
    }

        int maxFreq = 0;
        int element = 0;

        // Find highest frequency
        for(int i : freq.keySet()){
            if(freq.get(i) > maxFreq){
                maxFreq = freq.get(i);
                element = i;
            }
        }

        System.out.println("Element = " + element);
        System.out.println("Frequency = " + maxFreq);
    }
     








//                         5. highest and lowest frequency 


static void highestAndLowest(int[] arr){
    HashMap<Integer,Integer> freq = new HashMap<>();
    for(int i=0; i<arr.length; i++){
        freq.put(arr[i], freq.getOrDefault(arr[i], 0)+1);
    }

    int highestFreq =Integer.MIN_VALUE;
    int highestElement =0;
    int lowestFreq =Integer.MAX_VALUE;
    int lowestElement =0;

    for(int i: freq.keySet()){
        // System.out.println(i + " ------" + freq.get(i));
        if (freq.get(i)>highestFreq) {
            highestFreq = freq.get(i);
            highestElement = i;
        }if (freq.get(i)<lowestFreq) {
            lowestFreq =freq.get(i);
            lowestElement =i;  
        }
            
            }

   System.out.println(highestElement +  " " +  highestFreq);
   System.out.println(lowestElement +   " "  + lowestFreq);
   
}








//                       6.  shift array element by k position 

static void shiftK(int[] arr, int k){
        int n = arr.length;
        k = k % n;
        for(int i = 0; i < k; i++){
          int temp = arr[n-1];
            for(int j = n-1; j >0; j--){
                  arr[j] = arr[j-1];
            }
            arr[0] = temp;
        }
        for (int i: arr) {
              System.out.println(i);            
        }
}



//             union




static ArrayList<Integer> union(int[] arr, int[] arr2){
    ArrayList<Integer> uni = new ArrayList<>();

    for(int i=0; i<arr.length; i++){
        if(!uni.contains(arr[i])){
        uni.add(arr[i]);
        }
    }


       for(int j=0; j<arr2.length; j++){
        if(!uni.contains(arr2[j])){
        uni.add(arr2[j]);
        }
    }
      
    return uni;
}




   public  static void main(String[] args) {
          int [] arr = {1,2,3,4,5};
          int [] arr2 = {2,5,6,7};
          ArrayList<Integer> result = union(arr, arr2);
          System.out.println(result);
        //   shiftK(arr, 2);
    }
}
 