public class Dog extends Animal {
    private String ownerName;


    public Dog(String name, int age) {
        super(name, age);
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
    public void run(){
        System.out.println("Dog say I can run");
    }


@Override
public String toString(){
        return "My name is: "+getName() +" and has" +" " +getAge()+ " years old";
}



}



