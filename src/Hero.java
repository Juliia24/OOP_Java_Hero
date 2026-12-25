import java.util.ArrayList;
import java.util.List;

public abstract class Hero{
    protected List<String> backpack = new ArrayList<>();
    //String noun;
    void addItem(String item){
        backpack.add(item);
    }
    abstract void useSpecialSkill();

    void showItem(){
        for (String s: backpack){
            System.out.println(s);
        }
    }

}
