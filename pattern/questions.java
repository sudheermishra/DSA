public class questions{
    public static void main (String[] args){
     

    // square pattern 
     for (int i=1; i <= 4; i++){
        for (int j =1; j<=4; j++){
            System.out.print("*");
        }
         System.out.println();
     }


     // rohumbus 

    //  int n = 5;

    //  for(int i= 1; i<=n; i++){
    //     //space
    //    for(int j = 1; j<=n-i; j++){
    //    System.out.print(" ");
    //    }

    //    for (int k= 1; k<=n; k++){
    //     System.out.print("*");
    //    }
    //    System.out.println();
    //  }

     int n = 5;
     for (int row = 1; row <=n; row++) {
         for (int colm = 1; colm <=n-row+1; colm++) {
            System.out.print("*");
         }        
          System.out.println();
     }
      

       for (int row =1; row<=n; row++){
            // space
              for (int colm=1; colm <= n-row; colm++) {
                   System.out.print(" "); 
              }

             // star 
              for (int colm=1; colm <= 2*row-1; colm++) {
                   System.out.print("*"); 
              }

             System.out.println(); 
       }


     int []arr2 = {10,24,17,24,10,13,17,14};
     int xor = arr2[0];
     for (int i = 1 ; i < arr2.length ; i++){
   
        xor = xor ^ arr2[i];
     
   }
   System.out.println(xor);
    }
}