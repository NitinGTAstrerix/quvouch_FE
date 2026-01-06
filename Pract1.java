import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

class Pract1 {

    public static void main(String[] args) {
        int [] array = {23,434,54,64,654,76,34,23,12,45,67,89,90,21,43,65,87,32,10,11};
        for(int i=0;i<array.length;i++)
        {
            for(int j=i+1;j<array.length;j++)
            {
                if(array[i]>array[j])
                {
                    int temp=array[i];
                    array[i]=array[j];
                    array[j]=temp;
                }
            }
        
        }
        System.out.println(Arrays.toString(array));
    
    }
}