import java.sql.SQLOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


//        Animal lion = new Animal();
//        Zoo zoo = new Zoo();
//        lion.name = "un lion";
//        lion.age = 10;
//        lion.isMammal = true;
//        lion.family = "lion";
//
//        zoo.name = "myZoo";
//        zoo.city = "myCity";
//        zoo.nbrCages = 30;
//        zoo.animals[0] = lion;

        Animal lion = new Animal("lion","my lion",10,true);
        Animal chat = new Animal("chat","my chat",2,true);
        Animal lion2 = new Animal("lion2","my lion",10,true);
        Animal lion3 = new Animal("lion3","my lion",10,true);
        Animal lion21 = new Animal("lion","my lion",10,true);

        Zoo zoo = new Zoo("myZoo","myCity");
        zoo.addAnimal(lion);
        zoo.addAnimal(lion2);
        zoo.addAnimal(lion3);
        zoo.addAnimal(chat);
        zoo.addAnimal(lion21);
       // zoo.addAnimal(chat3);


        zoo.displayZoo();

        //System.out.println(zoo) ;
        //System.out.println(zoo.toString()) ;


        zoo.afficheAnimals();
        zoo.removeAnimal(lion2);
        zoo.afficheAnimals();
        //System.out.println( zoo.searchAnimal(lion2));


        Zoo zoo2 = new Zoo("ZOO","City");
        Animal chat2 = new Animal("minuch","my chat",2,true);
        Animal chat3 = new Animal("chat","my chat",2,true);
        zoo2.addAnimal(chat2);
        zoo2.addAnimal(chat3);
        System.out.println("zoo est plein ? : "+ zoo.isZooFull());
        System.out.println("zoo2 est plein ? : "+zoo2.isZooFull());

        Zoo zoo3 = zoo.comparerZoo(zoo,zoo2);
        zoo3.displayZoo();
    }


}