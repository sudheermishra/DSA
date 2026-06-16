public class Lecture37{

//                            lower bound


static int getLowerBound(int[] arr , int target){
      int n = arr.length;
      int s = 0;
      int e = n-1;

      int ans = n;

      while(s<=e){
        int mid = (s+e) / 2;
        if(arr[mid] >= target){
            // answer to store
            ans = mid;
            // move to left
            e = mid - 1;
        }else{
            // move to right if target is greater then arr[mid]
            s = mid +1;
        }
      }
      return ans;
}




static int getUpperBound(int[] arr, int target){
    int n = arr.length;
    int s = 0;
    int e = n-1;

    int ans = n;

    while(s<=e){
        int mid = (s+e) / 2;

        if (arr[mid]<=target){
            s = mid+1;
        }else{
            ans = mid;
            e = mid - 1;
        }
    }
    return ans;
}
    public static void main(String[] args) {
     int[] arr = {10,20,30,30,40,45,60,70};
     int target = 30;

     int ans1  =  getLowerBound(arr, target);
     int ans2 = getUpperBound(arr, target);

     int result = ans2 - ans1;


     System.out.println(result);
     

}
}