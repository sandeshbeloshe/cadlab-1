import java.util.*;
class Neon
  {
    public static void main(String args[])
    {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter neon number :");
    int n = sc.nextInt();
    int temp=n, sum=0, r;
    int sqr = n*n;
    System.out.println("The square of number is :"+ sqr);
    while(sqr > 0)
    {
      r = sqr % 10;
      sum = sum + r;
      sqr = sqr / 10; 
    } 
    System.out.println("The sum of number is : " + sum);
    if (temp == sum)
    {
     System.out.println("The number "+ temp +" is neon number");
    }
    else
    {
     System.out.println("The number "+ temp +" is not a neon number");
    }
    }

  }
