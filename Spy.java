import java.util.*;
public class Spy
  {
    public static void main(String args[])
    {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter spy number :");
    int n = sc.nextInt();
    int mul=1, temp=n, sum=0, r;
    while(temp > 0)
    {
      r = temp % 10;
      sum = sum + r;
      mul = mul * r ;
      temp = temp / 10;   
    } 
    if (mul == sum)
    {
     System.out.println("The number is spy number");
    }
    else
    {
     System.out.println("The number is not a spy number");
    }
    } 

  }
