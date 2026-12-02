public class Cat extends Animal {
    private boolean isVaccinated;


    public Cat() {

    }

    public Cat(String name, int age) {
        super(name, age);
    }

    public Cat(String name, int age, boolean isVaccinated){
        super(name, age);
       setIsVaccinated(isVaccinated);
    }

    public boolean getIsVaccinated(){
        return isVaccinated;
    }

    public void setIsVaccinated(boolean isVaccinated){
        this.isVaccinated = isVaccinated;
        if(isVaccinated) {
            System.out.println(getName()+ " Is vaccinated ");
        }
    }


    @Override
    public void run(){
        System.out.println("Cat say I can run");
    }




   @Override
   public String toString() {
        return "Cat has name: "+getName() +" and " +" "+ "Vaccinat status: "+ " " +getIsVaccinated() ;
   }
}
