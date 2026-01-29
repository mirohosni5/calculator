/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculator;
import java.lang.*;
/**
 *
 * @author MAYAR
 */
public class logic {
    
    public double add(double a,double b){
    
   double result=a+b;
   return result;
    
    }
     public double sub(double a,double b){
    
   double result=a-b;
   return result;
    
    }
      public double multiply(double a,double b){
    
   double result=a*b;
   return result;
    
    }
 public double divide(double a,double b){
    if (b==0){
         throw new ArithmeticException("division by zero");
    }
   double result=a/b;
   return result;
    
    }

public double log(double a){
    return Math.log10(a);
}
public double ln(double a){
      return Math.log(a);
}
public double exp(double a){

      return Math.exp(a);
}
public double power(double a, double b){
 return Math.pow(a, b);

}
public double square(double a){
      return Math.sqrt(a);

}
public double sin(double degrees){
return Math.sin(Math.toRadians(degrees));}

public double cos(double degrees){
    return Math.cos(Math.toRadians(degrees));
}
public double tan(double degrees){
return Math.tan(Math.toRadians(degrees));
}

   }
