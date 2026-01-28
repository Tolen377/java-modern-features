package poo.records;

record Person(String name, int age) {

    //Constructor canonico
    /*Person(String name, int age) {
        if (age < 18) {
            throw new IllegalArgumentException("El usuario es menor de edad");
        }

        this.name = name;
        this.age = age;
    }*/

    // Constructor compacto
    Person {
        if (age < 18) {
            throw new IllegalArgumentException("El usuario es menor de edad");
        }
        //Java realiza la asignacion al finalizar el constructor
    }
}

public class Examples {

    public static void main(String[] args) {
        Person p = new Person("Arturo T", 18);
        System.out.println("Name: " + p.name() + ", Age: " + p.age());
    }
}
