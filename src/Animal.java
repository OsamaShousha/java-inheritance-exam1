public abstract class Animal {
    private String name;
    private int age;

    public Animal(String name, int age){
        setName(name);
        setAge(age);
    }

    public void setName(String name){
        if(name != null && !name.trim().isEmpty()){
            this.name = name;
        }else{
            System.out.println("Invalid name: Name cannot be null or empty.");
        }
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid age: " + age + " years. Age is still " + this.age + " years");
        }
    }

    public String getName(){
        return this.name;
    }

    public int getAge(){
        return this.age;
    }

@Override
    public abstract String toString();






}
