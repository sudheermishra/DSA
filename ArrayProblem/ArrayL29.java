public class ArrayL29{




//       1. sorting 0 and 1 of an array


static int[] sortArray(int[] arr){
    int ones = 0;
    int zeros = 0;
    for(int i=0; i<arr.length; i++){
       if(arr[i] == 0){
        zeros++;
       }else{
        ones++;
       }  
    }
    for(int i = 0; i < zeros; i++ ){
        arr[i]=0;
    }
    
    for(int i = zeros; i < arr.length; i++){
        arr[i]=1;
    }
   
     return arr;
   }






   
//                    two pointer approach for sorting 0 and 1 of an array


static int[] sortArrayTwoPointer(int[] arr){
    int i = 0; 
    int j = arr.length - 1;
    int temp;
    while(i < j){
        if(arr[i] == 1 && arr[j] == 0){
           temp = arr[i];
           arr[i] = arr[j];
           arr[j] = temp;
        }
        if(arr[i] == 0){
         i++;
        }if(
            arr[j]==1
        ){
            j--;
        }  
    }
    return arr;
}






 
//          missing element of an array using bruteforce 


static int MissingElement(int[] arr){
    
    int arrayOfSum = 0;
    int rangeSum = 0;

    for(int i = 0; i <= arr.length; i++){
        rangeSum+=i;
    }

    for(int i = 0; i < arr.length; i++){
        arrayOfSum+=arr[i];
    }
     int missedElement = rangeSum - arrayOfSum;
     return missedElement;
}


//          missing element of an array using XOR sum

static int MissingElementXOR(int[] arr){
    
    int xorsum= 0;

    for(int i = 0; i <= arr.length; i++){
        xorsum = xorsum^i;
    }

    for(int i = 0; i < arr.length; i++){
        xorsum = xorsum^arr[i];
         System.out.println(xorsum);
    }

     return xorsum;
}





//          find unique element of an array by using xor 

static int uniqueElement(int[] arr){
    int ansxor = 0;
    for(int i = 0; i < arr.length; i++){
     ansxor = ansxor^arr[i];
    }
  return ansxor;
}




//                           sort 0s 1s and 2s

static int[] sortingZOT(int[] arr){
   int zeros = 0;
   int ones = 0;
   int twos = 0 ;

   for(int i =0; i<arr.length; i++){
    if(arr[i] ==0){
        zeros++;
    }if(arr[i] == 1){
        ones++;
    }if (arr[i] == 2) {
        twos++;
    }
   }

   for(int i = 0; i<zeros; i++ ){
    arr[i] = 0;
   }   
   for(int i = zeros; i< zeros + ones; i++ ){
    arr[i] = 1;
   }   
   for(int i = zeros + ones ; i<arr.length; i++ ){
    arr[i] = 2;
   }
   
  return arr;
}





    public static void main(String[] args){
      int[] arr = {2,2,0,0,1,0,1};
      int [] arr2 = sortingZOT(arr);
      for(int i : arr2){
        System.out.println(i);
      }
    //   System.out.println(uniqueElement(arr));
    }
}