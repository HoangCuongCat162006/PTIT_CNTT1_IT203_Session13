package Session13;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Bai2 {
    public static List<String> uniqueAndSort(List<String> input) {
        ArrayList<String> unique = new ArrayList<String>();

        //Loc trung
        for(int i=0;i<input.size();i++){
            String name=input.get(i);
            if(!unique.contains(name)){
                unique.add(name);
            }
        }
        //Sap xep A-Z
        Collections.sort(unique);
        return unique;
    }
    public static void main(String[] args){
        ArrayList<String> drugs= new ArrayList<String>();
        drugs.add("Paracetamol");
        drugs.add("Ibuprofen");
        drugs.add("Panadol");
        drugs.add("Paracetamol");
        drugs.add("Aspirin");
        drugs.add("Aspirin");

        System.out.println("Input: "+drugs);
        List<String> result = uniqueAndSort(drugs);
        System.out.println("Output: "+result);
    }
}
