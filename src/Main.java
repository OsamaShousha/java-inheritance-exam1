import java.util.Scanner;
public class Main {
    public static void main(String[]args){
      Scanner scan = new Scanner(System.in);

      System.out.println("Enter type of animal (Dog, Cat, Rabbit): ");
      String animalType = scan.nextLine().trim();

      System.out.println("Enter details (name, age color...");

      String description = scan.nextLine();
      String[]splitDescription = description.split(",");

      String name = splitDescription[0].trim();
      int age = Integer.parseInt(splitDescription[1].trim());
      String extra = splitDescription[2].trim();

      if( animalType.equalsIgnoreCase("Dog")){
          Dog dog = new Dog(name, age, extra);// extra is ownerName
          System.out.println(dog);
      }else if(animalType.equalsIgnoreCase("Rabbit")){
    Rabbit rabbit = new Rabbit(name, age, extra);//extra is color
          System.out.println(rabbit);
        }else if(animalType.equalsIgnoreCase("Cat")){
          boolean isVaccinated = Boolean.parseBoolean(extra);
        Cat cat = new Cat(name, age, isVaccinated);
        System.out.println(cat);
      }else{
          System.out.println("Unknown animal type: " + animalType);
      }



Animal[] animals = {
         new Dog(name, age,extra ),
         new Cat(name, age),
         new Rabbit()
      };

      for(int i = 0; i< animals.length; i++){
          Animal animal = animals[i];
          System.out.println(animal);
      }




    }
}
