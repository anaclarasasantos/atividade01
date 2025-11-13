import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
     double  nota1b1=6; 
     double  nota2b1=6;
        
     double  nota1b2=7; 
     double  nota2b2=6;
        
     double  nota1b3=7; 
     double  nota2b3=6;
        
     double  nota1b4=7; 
     double  nota2b4=6;

      double mediab1=(nota1b1+nota2b1)/2;
      double mediab2=(nota1b2+nota2b2)/2;
        
      double medias1 = (mediab1+mediab2)/2;
        
      double mediab3=(nota1b3+nota2b3)/2;
      double mediab4=(nota1b4+nota2b4)/2;

    
      double medias2 = (mediab3+mediab4)/2;

      double mediafinal =(medias1+medias2)/2;  
        
        System.out.println("1º bimestre: " +mediab1);
        System.out.println("2º bimestre: " +mediab2);

        System.out.println("1º semestre: " +medias1);
        System.out.println ("-----------------");
        
       System.out.println("3º bimestre: " +mediab3);
        System.out.println("4º bimestre: " +mediab4); 

        
       System.out.println("3º semestre: " +medias2);
        System.out.println("----------------- " ); 
        
        System.out.println("media final:"+ mediafinal);   

        
    }
}