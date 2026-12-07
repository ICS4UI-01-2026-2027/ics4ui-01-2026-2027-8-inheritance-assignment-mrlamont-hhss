public class Animal {
    private String name;
    private int age;

    public Animal(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void speak(){
        System.out.println("HELLO");
    }

    public void move(){
        System.out.println("I'm walking here");
    }

    public String toString(){
        return ("" + this.name + "(" + this.age + ")");
    }
}
