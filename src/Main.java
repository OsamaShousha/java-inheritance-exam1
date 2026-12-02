import java.util.Scanner;
public class Main {
    public static void main(String[]args){
      Scanner scan = new Scanner(System.in);

      System.out.println("Enter type of animal (Dog or Cat or Rabbit): ");
      String animalType = scan.nextLine().trim();
        if("dog".equalsIgnoreCase(animalType) || "Cat".equalsIgnoreCase(animalType) || "Rabbit".equalsIgnoreCase(animalType)){
            System.out.println("Enter details (name, age , extra...");
        }else{
            System.out.println("Invalid Animal name: ");
        }
//      System.out.println("Enter details (name, age or extra...");//comma separate

      String description = scan.nextLine();//store detalis
        if(!description.contains(",")){
            System.out.println("Invalid format start program agin");
        }
      String[]splitDescription = description.split(",");//put them in array
      if(splitDescription.length != 3 ){
          //System.out.println("Enter details (name, age or extra...");
          return;
      }
      String name = splitDescription[0].trim();
      int age = Integer.parseInt(splitDescription[1].trim());//explicit casting
      //String extra = splitDescription[2].trim();

      if( animalType.equalsIgnoreCase("Dog")){

          String extra = splitDescription[2].trim();//owner name
          Dog dog = new Dog(name, age, extra);//

          System.out.println("I am new Dog"+" "+dog);//call toString()

      }else if(animalType.equalsIgnoreCase("Rabbit")){
          String extra = splitDescription[2].trim();
    Rabbit rabbit = new Rabbit(name, age, extra);//extra is color
          System.out.println(rabbit);
        }else if(animalType.equalsIgnoreCase("Cat")){
          String extra = splitDescription[2].trim();
          boolean isVaccinated = Boolean.parseBoolean(extra); //extra is vaccinatied
        Cat cat = new Cat(name, age, isVaccinated);
        System.out.println(cat);
      }else{
          System.out.println("Unknown animal type: " + animalType);
      }

//Animal o  = new Animal()
//polymorfism

//
String nameAnimal = "New Animal";
      int ageAnimal = 12;
Animal[] animals = {

         new Dog(nameAnimal, ageAnimal),
         new Cat(name, age),
         new Rabbit(),

      };

      for(int i = 0; i< animals.length; i++){
          Animal animal = animals[i];
          System.out.println("I'am in for loop and my name is "+" "+animal.getName()+ " My age is: "+ animal.getAge()+" Years Old");//[1] iteratiion will inhirit name from animal[0]
          animal.run();
                }




    }
}
