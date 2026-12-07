public class Dog extends Animal{
    
    private String breed;

    public Dog(String name, int age, String breed){
        // calls the Constructor of the super class
        // you ALWAYS need to do this first
        super(name, age);
        
        // super class handling name and age
        // dog will handle breed
        this.breed = breed;
    }

    @Override
    /**    (non-Javadoc)
     * Overriden method so dog woofs to speak
     * @see Animal#speak()
     */
    public void speak(){
        System.out.println("WOOF WOOF");
    }

    public String toString(){
        // call the toString from Animal
        String animal = super.toString();
        return "DOG: " + animal;
    }
}
