package Day19Dec2026;

import java.util.HashMap;

public class Problem4 {

    public static void main(String args[]){
        int JerseyTags[]={3,1,3,2,1,3,4};
        int k=JerseyTags.length;

        HashMap<Integer,Integer> map=new HashMap<>();

        //git

        for(int i=0; i<k; i++){
            if(map.containsKey(JerseyTags[i])){
                map.put(JerseyTags[i],map.get(JerseyTags[i])+1);
            }else{
                map.put(JerseyTags[i],1);
            }
        }

        System.out.println(map);
    }
    
}
