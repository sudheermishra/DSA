
import java.util.ArrayList;
import java.util.List;

public class ArrayL33 {

 //    row sum 
 
 
     static List<Integer> rowSum (int[][] arr){
       List<Integer> ls = new ArrayList<>();
       int sum =0;
       int n = arr.length;
       for(int i =0; i < n;i++){
          for(int j = 0; j < arr[i].length; j++){
            sum += arr[i][j];
          }
          ls.add(sum);
          sum = 0;
       }
         
       return ls;
     }



//  colomnsum  

//  {{1,2,3},{4,5,6},{7,8,9}};
    static List<Integer> colomSum (int[][] arr){
       List<Integer> ls = new ArrayList<>();
       int n = arr.length;
       int m = arr[0].length;
       for(int colom =0 ; colom < m ;colom++){
           int sum = 0;
          for(int row = 0; row < n ; row++){
            sum += arr[row][colom];
          }
          ls.add(sum);
       }     
       return ls;
    }



//                                wave pattern


// {{1,2,3},{4,5,6},{7,8,9}};
static List<Integer> wave(int[][] arr){
   List<Integer> result = new ArrayList<>();
   int n = arr.length;
   int m = arr[0].length;
   for (int colm = 0; colm < m; colm++ ) {
      if (colm % 2 ==0){
                  for (int row = 0 ; row < n; row++) {
                        int value = arr[row][colm];
                        result.add(value);
                  }
        }else{
           for(int row = n-1; row>=0; row--){
           int value = arr[row][colm];
          result.add(value);
}        }
   }
   return result;
}




static List<Integer>  wave2(int[][] arr){
   List<Integer> result = new ArrayList<>();
    
   int n = arr.length;
   int m = arr[0].length;

   for(int i = 0; i<m; i++){
      if(i % 2==0){
      for(int j = 0;  j <n; j++){
         result.add(arr[j][i]);
      }
      }else{
         for(int k = n-1; k>0; k--){
            result.add(arr[k][i]);
         }
      }
  }
   
   return result;
}


      public static void main(String[] args){
              int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
              System.out.println(wave2(arr));
      }
    
}