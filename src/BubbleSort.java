
import java.util.Arrays;
import java.util.Scanner;

public class BubbleSort {

    static void bubbleSort(int[] arr) {  
        int num = arr.length;  
        int tempo = 0;  
         for(int i=0; i < num; i++){  
                 for(int j=1; j < (num-i); j++){  
                          if(arr[j-1] > arr[j]){  
                                 //swapping elements  
                                 tempo = arr[j-1];  
                                 arr[j-1] = arr[j];  
                                 arr[j] = tempo;  
                         }  
                          
                 }  
         }  
  
    }  
    public static void main(String[] args) {  
                int arr[] ={3,60,35,2,45,320,5};  
                 
                System.out.println("The array before Bubble Sort:");  
                for(int i=0; i < arr.length; i++){  
                        System.out.println(arr[i] + " ");  
                }  
                System.out.println();  
                  
                bubbleSort(arr); //sorting the array elements using bubble sort method we wrote earlier 
                 
                System.out.println("The array after Bubble Sort:");  
                for(int i=0; i < arr.length; i++){  
                        System.out.println(arr[i] + " ");  
                }  
   
        }  
}  