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
            System.out.println(getName()+ "Is vaccinated ");
        }
    }

   @Override
   public String toString() {
        return getName() +" has " +" "+ "Vaccinat status"+ " " +getIsVaccinated();
   }
}
