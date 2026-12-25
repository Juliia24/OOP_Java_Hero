//задача-ловушка
/*abstract class Base {
    public Base() {
        printValue();
    }

    public abstract void printValue();
}

class Child extends Base {
    private int number = 42;

    @Override
    public void printValue() {
        System.out.println("Число: " + number);
    }
}

public class Main {
    public static void main(String[] args) {
        Base obj = new Child();
    }
}*/

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        //Hero hero = new CollectorHero();
        Hero hero = new AlchemistHero();
        //hero.showItem();
        Scanner sc = new Scanner(System.in);
        while (true) {//цикл бесконечный
            System.out.println("мазь:  |  зелье:  ");
            System.out.println("Что нашел герой?");
            String noun = sc.nextLine();
            if ("мазь".equals(noun) || "зелье".equals(noun)) {
                hero.addItem(noun);
                System.out.println("Герой забрал: " + noun);
                //break;
            } else {
                System.out.println("Такого нет");
            }
            //hero.showItem();
            //hero.useSpecialSkill();
            hero.useSpecialSkill();
        }

    }
}
