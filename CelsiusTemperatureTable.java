 /*
  Ashley Palmer
June 2025
Chapter 5
*/
public class CelsiusTemperatureTable{
   public static double celsius(int fTemp){
   //convert from fahrenheit to celsius
      double cTemp = ((5.0/9.0)*(((double)fTemp)-32));
      return cTemp;
   }
   public static void main(String[] args){
   //declare variables
      double cTemp;
      System.out.printf("%-15s","Fahrenheit");
      System.out.println("Celsius");
      //print out the celsius and farenheit temps up to 20
      for(int i = 0; i < 21; i++){
         cTemp = celsius(i);
         System.out.printf("%-15d", i);
         System.out.println(cTemp);
      }
   }
}