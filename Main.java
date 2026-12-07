public class Main {
    public static void main(String[] args) {
        Animal[] pets = new Animal[3];

        Dog d1 = new Dog("Fido", 4, "Terrier");
        Dog d2 = new Dog("Harley", 7, "Husky");
        Cat c1 = new Cat("Fluffy", 15, 3);

        // storing animals in an array
        // POLYMORPHISM!!!!!
        pets[0] = d1;
        pets[1] = c1;
        pets[2] = d2;

        for(int i = 0; i < pets.length; i++){
            // take an animal from the array
            Animal temp = pets[i];

            // print the animal
            System.out.println(temp);
            // ask animal to speak
            temp.speak();
            temp.move();
            
            // check specifically for the cat
            if(temp instanceof Cat){
                // change back into a Cat
                Cat c = (Cat)temp;
                c.scratch();
            }

            System.out.println();
        }

    }
}
