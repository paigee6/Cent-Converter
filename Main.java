import java.util.Scanner;

class Main {
  public static void main(String[] args) 
  {  
    Scanner input= new Scanner(System.in);
    
    double money;
    
    
    System.out.println("Please enter the amount of money in the form dd.cc");
    money = input.nextDouble();
    
    System.out.println("$" + money + " is " + (money*100) + " cents.");
  }
}