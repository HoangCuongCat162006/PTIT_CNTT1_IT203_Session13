package Session13;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;

public class Bai1 {
    public static void main(String[] args){
        ArrayList<Double> temps = new ArrayList<Double>();

        temps.add(36.5);
        temps.add(40.2);
        temps.add(37.0);
        temps.add(12.5);
        temps.add(12.5);
        temps.add(99.9);
        temps.add(36.8);


        System.out.println("Danh sach ban dau: "+temps);
        //Loc bang Iterator
        Iterator<Double> it = temps.iterator();
        while (it.hasNext()){
            double t= it.next();
            if(t<34.0 ||t>42.0 ){
                it.remove();
            }
        }
        System.out.println("Danh sach sau khi loc: "+temps);

        //Tinh trung binh
        double sum = 0.0;
        for(int i=0;i<temps.size();i++){
            sum += temps.get(i);
        }
        double avg=0.0;
        if(temps.size()>0){
            avg=sum/ temps.size();
        }

        System.out.println("Nhiet do trung binh la : %.2f\n "+avg);

    }
}
