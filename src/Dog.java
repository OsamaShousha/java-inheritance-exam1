public class Dog extends Animal {
    private String ownerName;


    public Dog() {

    }

    public Dog(String name, int age, String ownerName){
        super(name, age);
        setOwnerName(ownerName);
}

public void setOwnerName(String ownerName){
        if(ownerName != null && !ownerName.isEmpty()){
            this.ownerName = ownerName;
        }
}

public String getOwnerName(){
        return ownerName;
}

@Override
public String toString(){
        return getName() +" has" +" " +getAge()+ " years old";
}


}
