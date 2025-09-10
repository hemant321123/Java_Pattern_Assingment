// LEFT HALF PYRAMID
//import java.util.*;
public class Left_Half_Pyramid {
    public static void PrintStar(int n){

        int i,j;
        
        
        for(i=n;i>=1;i--){
            for(j=1;j<i;j++){
                System.out.print(" ");
            }
            for(j=0;j<n-i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int n= 6;
        PrintStar(n);
        
    }
}   
        
    
    

