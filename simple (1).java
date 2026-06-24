class circle{
    private double radius;
    
    public circle(double radius){
        this.radius = radius;
    }
    
    public double getradius(){
        return radius;
    }
    
    public double area(){
        return Math.PI * radius * radius;
        
    }
    
    public double circumference(){
        return 2 *Math.PI * radius;
        
        
    }
}

public class simple{
    public static void main(String[] args){
        
        circle obj = new circle(5.0);
        
        System.out.println("radius : " + obj.getradius());
        System.out.println("area : " + obj.area());
        System.out.println("circumference : " + obj.circumference());


    }
}