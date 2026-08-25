import java.util.*;
public class LenearSearch 
{
    public static void main(String[] args)
    {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the length of an array : ");
    int n = sc.nextInt();
    int[] arr = new int[n];
    System.out.println("Enter " + n + " elements");
    for(int i=0; i<n; i++)
        {
            arr[i] = sc.nextInt();
        }  
    System.out.println("Enter Target elemennt : " );
    int Target = sc.nextInt();
    int index = -1;
    for (int i=0; i < arr.length; i++)
        {
            if (arr[i] == Target)
            {
             index = i;
             break;
            }
        } 
    System.out.println("Index = " +index );    
    sc.close();   
    }
}
