class Animal {
    private String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }

    public void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }
    public String getBreed() {
        return breed;
    }
    public void makeSound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    private String isIndoor;

    public Cat(String name, int age, String isIndoor) {
        super(name, age);
        this.isIndoor = isIndoor;
    }
    public String getIsIndoor() {
        return isIndoor;
    }
    public void makeSound() {
        System.out.println("Cat meows");
    }
}

public class ani {
    public static void main(String[] args) {
        Dog d = new Dog("Buddy", 3, "Labrador");
        Cat c = new Cat("Kitty", 2, "True");
        System.out.println("Dog Name: " + d.getName() + ", Age: " + d.getAge() + ", Breed: " + d.getBreed());
        d.makeSound();
        System.out.println("Cat Name: " + c.getName() + ", Age: " + c.getAge() + ", Is Indoor: " + c.getIsIndoor());
        c.makeSound();
    }
}