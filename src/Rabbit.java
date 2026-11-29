public class Rabbit extends Animal{
    private  String color;


    public Rabbit() {

    }

    public Rabbit(String name, int age, String color){
        super(name, age);
        setColor(color);
    }

    public void setColor(String color){
        if(color != null && !color.isEmpty()){
            this.color = color;
        }
    }

    public String getColor(){
        return this.color;
    }

    @Override
    public String toString(){
        return getName() +" has"+ " "+getAge()+" "+"years old and has color"+" "+ getColor();
    }
}
