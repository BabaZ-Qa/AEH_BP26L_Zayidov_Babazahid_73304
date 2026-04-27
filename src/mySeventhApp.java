public class mySeventhApp {

    private String name;
    private int age;
    private String address;
    private int yearOfBirth;

    // Constructor
    public mySeventhApp(String name, int age, String address, int yearOfBirth) {
        this.name = name;
        this.age = age;
        this.address = address;
        this.yearOfBirth = yearOfBirth;
    }

    public void growOld() {
        age++;
    }

    //(overloading)
    public void growOld(int value) {
        age += value;
    }


    public void beYounger() {
        age--;
    }

    public void printInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);
        System.out.println("Year of Birth: " + yearOfBirth);
    }

    // Main method
    public static void main(String[] args) {

        mySeventhApp person = new mySeventhApp("Ahmet", 20, "Istanbul", 2005);

        person.printInfo();

        System.out.println("\n--- growOld() ---");
        person.growOld();
        person.printInfo();

        System.out.println("\n--- growOld(10) ---");
        person.growOld(10);
        person.printInfo();

        System.out.println("\n--- beYounger() ---");
        person.beYounger();
        person.printInfo();
    }
}