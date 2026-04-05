
//q1.Write a java program to find required number given 3 numbers using logical operator

//package javalab;

import java.util.Scanner;

public class q1{
  public static void main(String[] args) 
  {
      Scanner sc=new Scanner(System.in);
      System.out.println("ER BY mudit sharma  24EARCS096");

      int a,b,c;
      System.out.println("enter the first number: ");
      a=sc.nextInt();
      System.out.println("enter the second number: ");
      b=sc.nextInt();
      System.out.println("enter the third number: ");
      c=sc.nextInt();

      if(a>b && a>c)
      {
          System.out.println("required number is: " +a );
      }
      else if(b>a && b>c)
      {
          System.out.println("required number is: " +b );
      }
      else
      {
          System.out.println("required number is: " +c );
      }
      sc.close();
  }
}