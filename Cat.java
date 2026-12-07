public class Cat extends Animal{
    private int lives;

    public Cat(String name, int age, int lives){
        super(name, age);
        this.lives = lives;
    }

    // overloaded constructor
    // a second constructor with different parameters
    public Cat(String name, int age){
        super(name, age);
        this.lives = 9;
    }

    public void speak(){
        System.out.println("MEOWWWWW");
    }

    public void move(){
        System.out.println("sneak sneak");
    }

    public void scratch(){
        System.out.println("HISSSSS");
    }

    public String toString(){
        // call the toString from Animal
        String animal = super.toString();
        return "CAT: " + animal;
    }
}
