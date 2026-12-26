package Day21Dec2026;

public class FreightCargo {

    public void calculate(char Zone, double Weight, boolean Hazardous, boolean Priority){

        double ZoneBaseCharge=0;
        double HeavyFee=0;
        double HazardousFee=0;
        double PriorityFee=0;


        if(Zone=='N'){
            ZoneBaseCharge=Weight*12;
        }else if(Zone=='S'){
            ZoneBaseCharge=Weight*15;
        }else if(Zone=='E'){
            ZoneBaseCharge=Weight*18;
        }else if(Zone=='W'){
            ZoneBaseCharge=Weight*14;
        }else{
            System.out.println("Wrong Input");
        }

        System.out.println("ZoneBaseCharge:"+ZoneBaseCharge);


        if(Weight>50){
            HeavyFee=(10*ZoneBaseCharge)/100;
        }
        System.out.println("HeavyFee:"+HeavyFee);

        if(Hazardous){
            HazardousFee=500;
        }
        System.out.println("HazardousFeee:"+HazardousFee);

        double Total=(ZoneBaseCharge + HeavyFee + HazardousFee);
        System.out.println("Total:"+Total);

        if(Priority){
            PriorityFee=1.25*Total;
        }
        System.out.println("PriorityFee:"+PriorityFee);


    }

    public static void main(String args[]){

        FreightCargo obj=new FreightCargo();
        obj.calculate('E',60,true,true);

    };
    
}
