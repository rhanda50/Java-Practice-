public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
    public int  expectedMinutesInOven(){
    
    
        return 40;
    }

    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int mins){
        
        return expectedMinutesInOven() - mins;
    }

    // TODO: define the 'preparationTimeInMinutes()' method
    public static  int  preparationTimeInMinutes(int layers){
        int time = 2;
        return layers *time;
    }

    // TODO: define the 'totalTimeInMinutes()' method
    public  static int  totalTimeInMinutes(int layers, int mins){
        
        return  preparationTimeInMinutes(layers) +mins;

        
    }
}
