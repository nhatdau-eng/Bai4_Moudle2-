package QuadraticEquation;
public class QuadraticEquation{
    private double a ;
    private double b ; 
    private double c ;

    public QuadraticEquation( double a , double b , double c){
         this.a = a ; 
         this.b = b ; 
         this.c = c ; 
    }
    public double getA(){
        return a ; 
    }
    public double getB(){
        return b ; 
    }
    public double getC(){
        return c ; 
    }
    public double getDiscriminant(){
        return ( this.b * this.b) - ( 4 *this.a * this.c); 
    }
    public double getRoot1(){
        double delta = getDiscriminant(); 
        if(delta >= 0 ){
           return (-this.b + Math.pow(delta, 0.5)) / (2 * this.a);
        }
        return 0 ; 
    }
    public double getRoot2 (){
         double delta = getDiscriminant(); 
         if(delta >= 0){
             return (-this.b - Math.pow(delta, 0.5)) / (2 * this.a);
         }
         return 0 ; 
    }
}