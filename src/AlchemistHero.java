import java.util.HashMap;
import java.util.Map;

public class AlchemistHero extends Hero{
    //private Map<String, Integer> ingredients = new HashMap<>();

    @Override
    void useSpecialSkill(){
        Map<String, Integer> ingredients = new HashMap<>();
        for (String item: backpack){
            if (ingredients.containsKey(item)){
                int oldCount = ingredients.get(item);
                ingredients.put(item, oldCount+1);
            }else {
                ingredients.put(item, 1);
            }
        }
        System.out.println("Ингридиенты алхимика: "+ingredients);
    }
}
