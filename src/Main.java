//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main (String[] args){
        System.out.println("Задача 1");
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
        System.out.println();

        System.out.println("Задача 2");
        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
        System.out.println();

        System.out.println("Задача 3");
        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7639;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
        System.out.println();

        System.out.println("Задача 4");
        var friend = 19;
        System.out.println(friend);
        friend = friend * 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);
        System.out.println();

        System.out.println("Задача 5");
        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);
        System.out.println();

        System.out.println("Задача 6");
        var weithBokserOne = 78.2;
        var weithBoxerTow = 82.7;
        var sumWeith = weithBokserOne + weithBoxerTow;
        System.out.println(sumWeith);
        var raznica = weithBoxerTow - weithBokserOne;
        System.out.println(raznica);
        System.out.println();

        System.out.println("Задача 7");
        var delenie = weithBoxerTow % weithBokserOne;
        System.out.println(delenie);
        System.out.println();

        System.out.println("Задача 8");
        var workTime = 640;
        var personal = workTime / 8;
        System.out.println("Всего работников в компании — " +personal +" человек");
        personal = personal + 94;
        var workTimeMore = personal * 8;
        System.out.println("Если в компании работает " +personal +" человек(а), то всего " +workTimeMore
                +" часа(ов) работы может быть поделено между сотрудниками");
        System.out.println();
        System.out.println("Вот теперь всё!!!");
    }
}