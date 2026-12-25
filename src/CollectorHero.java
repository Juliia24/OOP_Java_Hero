import java.util.HashSet;
import java.util.Set;

public class CollectorHero extends Hero{
    //private Set<String> uniqueTrophies = new HashSet<>(backpack);

    @Override
    void useSpecialSkill(){
        Set<String> uniqueTrophies = new HashSet<>(backpack);
        System.out.println("Уникальные предметы: "+ uniqueTrophies);
    }
}
