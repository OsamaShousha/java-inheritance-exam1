public abstract class Animal {
    public static final int MIN_AGE = 0;
    public static final int MAX_AGE = 50;
    public static final String DEFAULT_NAME = "Unknown";
    public int s;




    private String name;
    private int age;
//zero parameter constractor;
    public Animal() {
    }

//parameter constractor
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
        if (age > MIN_AGE && age <= MAX_AGE){
            this.age = age;
        } else {
            System.out.println("Invalid age: " + age + ". Must be between " + MIN_AGE + " and " + MAX_AGE);
        }
    }

    public String getName(){
        return this.name;
    }

    public int getAge(){
        return this.age;
    }



    public abstract void run();

@Override
    public abstract String toString();//inheritance from Object parent






}
