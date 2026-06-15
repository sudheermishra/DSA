import java.util.ArrayList;

public class ArrayProblem {





//                            1. find the average of the element 


    static double getAverage(int[] arr){
            double sum = 0;
           for(int i=0; i<arr.length; i++){
               sum += arr[i];          
        }
        int size = arr.length;
        double avg = sum/size;
        return avg;
}







//                     2. multiply each element of array by 10


   static int [] multiplyby10new(int[] arr){
    
    int size = arr.length;
    int newarr[] = new int[size];

    for(int i=0; i<arr.length; i++){
         newarr[i] = arr[i]*10;
    }
        return newarr;
   }


//                               multiply each element of array by 10
//                                    in same array   


   static void multiplyby10(int[] arr){
    for(int i=0; i<arr.length; i++){
        arr[i] = arr[i]*10;
    }
   }







//                               3.  linear search 

    static int linearSearch(int[] arr, int target){

        for (int i=0; i < arr.length; i++) {
              if (arr[i]==target){
                return i;  
            }
        }
        return -1;     
}






//                             4. maximum number in array 


static int maximumNumberInArray(int[] arr){
    int max = arr[0];

    for (int i=0; i<arr.length; i++){
        if (arr[i] > max){
            max = arr[i];
        }
    }
    return max;
}







//                                5.  return sum of positive and negative  numbers


static int[] positiveAndNegativeSum(int[] arr){
     int positive = 0;
     int negative = 0;

     for (int i=0; i<arr.length; i++){
           if(arr[i] < 0){
            negative += arr[i];
           } else {
            positive += arr[i];
           }
     }
     int [] ans = {positive , negative};
     return ans ;
}





//                                   6. count  the number of zeros and 1's 


static int[] getZeroOneCount(int[] arr){
    int zeros= 0;
    int ones = 0;

    for(int i = 0; i<arr.length; i++){
        if(arr[i] == 0){
            zeros++;
        }
        else{
            ones++;
        }
    }
    int[] ans = {zeros,ones};
    return ans; 
}







//                                 7. find first unSorted element in array 


static int unSortedArray (int[] arr){
    for (int i=0; i<arr.length; i++) {
        if (arr[i+1] <= arr[i]){
         return arr[i+1];
        }
    }
    return -1;
} 





//
//                                              HomeWork
//





//                                8. swap alternate element in an array   return with array

 static int[] swap(int[] arr){
    int temp;
    for(int i=0; i<arr.length-1; i = i + 2){
        temp = arr[i];
        arr[i] = arr[i+1];
        arr[i+1] = temp;
    }
    return arr;
 }



//                                   swap alternate with same array 
 static void swapAlternateWithSameAray(int[] arr){
    int temp;
    for(int i=0; i<arr.length-1; i = i + 2){
        temp = arr[i];
        arr[i] = arr[i+1];
        arr[i+1] = temp;
    }
 } 









//                                    9. print array intersection element


 static ArrayList<Integer> intersection(int[] arr1, int[] arr2){
   ArrayList<Integer> newarr = new ArrayList<>();

       for(int i = 0; i < arr1.length; i++){
           for (int j = 0; j< arr2.length; j++) {
               if (arr1[i] == arr2[j] ) {
                    newarr.add(arr2[j]);
                    break;
               }
           }
       }
       return newarr;
 }








//                                   10. print AlternateExtremeArray



static void alternateExtremeArray(int[] arr){

    int end = arr.length-1;
    for (int i=0; i<arr.length/2; i++) {
        System.out.println(i);
        System.out.println(end);
        end--;
     }
     if (arr.length%2 !=0) {
         System.out.println(arr[arr.length/2]);
     }
    
}








    public static void main(String[] args){

           int[] arr1 = {1,2,3,4,5};
           alternateExtremeArray(arr1);

       }
}