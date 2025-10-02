import java.util.Arrays;

public class Zoo {
    String name;
    String city;
    static final int nbrCages = 25;
    static int nbAnimals = 0;
    Animal[] animals = new Animal[nbrCages];


    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
    }

    public void displayZoo() {
        System.out.println("Zoo{ " +
                " name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", nbrCages=" + nbrCages +
                ", nbAnimals=" + nbAnimals +
                '}');
    }

    @Override
    public String toString() {
        return "Zoo{" +
                "animals=" + Arrays.toString(animals) +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", nbrCages=" + nbrCages +
                '}';
    }

    boolean addAnimal(Animal animal) {
        if (nbAnimals >= nbrCages) {
            System.out.println("Le zoo est plein !");
            return false;
        }

        if (searchAnimal(animal) != -1) {
            System.out.println("Animal déjà présent !");
            return false;
        }

        animals[nbAnimals] = animal;
        nbAnimals++;
        return true;
    }

    public void afficheAnimals() {
        System.out.println("Animals de la zoo:{  ");
        for (int i = 0; i < nbAnimals; i++) {
            System.out.println(animals[i]);
        }
        System.out.println("   }  ");

    }

    int searchAnimal(Animal animal) {
        for (int i = 0; i < nbAnimals; i++) {
            if (animals[i] != null && animal.name.equals(animals[i].name)) {
                return i;
            }
        }
        return -1;
    }

    boolean removeAnimal(Animal animal) {
        if (searchAnimal(animal) != -1) {
            animals[searchAnimal(animal)] = null;
            nbAnimals--;
            for (int i = 0; i < nbAnimals; i++) {
                if (animals[i] == null ) {
                    animals[i]= animals[i+1];
                }
            }
            return true;
        }
        return false;
    }


    boolean isZooFull(){
        if (nbAnimals >= nbrCages) {
            return true;
        }
        return false;
    }
    Zoo comparerZoo(Zoo z1, Zoo z2) {
        if(z1.animals.length >= z2.animals.length){
            return z1;

        }else if(z2.animals.length >= z1.animals.length){
            return z2;
        }
        return null;
    }
}
