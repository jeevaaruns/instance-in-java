import java.util.Arrays;

class Dataset{
    private double[] data;
    private int datasize;
    private double sum;
    
    public Dataset(){
        data = new double[100];
        datasize = 0;
        sum = 0;
    }
    
    public void add(double value){
        if(datasize == data.length){
            System.out.println("Dataset is full");
            return;
        }
        
        data[datasize] = value;
        datasize++;
        sum+=value;
    }
    
    public double getaverage(){
        return(datasize == 0 ? 0 : sum/datasize);
    }
    
    public double getStandardDeviation(){
        if (datasize == 0){
            return 0 ;
        }
        
        double mean = getaverage();
        double sumOfSquare = 0.0;
        
        for (int i = 0; i<datasize ; i++){
            double diff = data[i] - mean;
            sumOfSquare += diff*diff;
            
            
        }
        return Math.sqrt(sumOfSquare/datasize);
    }
    
    public static double CalculateAverage(Dataset[] datasets){
        double total = 0.0;
        
        for (Dataset ds : datasets){
            total+= ds.getaverage();
            
        } 
        
        return total/datasets.length;
    }
    
    @Override
    
    public String toString(){
        return "Dataset{"+ 
                "data = " + Arrays.toString(data) + 
                " datasize = " + datasize + 
                " sum = " + sum + '}';
            
        
            
        
    }


    
    
    
}

public class instance{
    public static void main(String[] args){
        
        Dataset dst = new Dataset();
        
        dst.add(10.7);
        dst.add(3.8);
        dst.add(27.13);
        
        System.out.print("Standard deviation : " + dst.getStandardDeviation());
        
    }
}